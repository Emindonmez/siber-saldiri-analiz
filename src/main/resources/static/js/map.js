// --- ÜLKE KOORDİNATLARI ---
const koordinatlar = {
    "Türkiye": { lat: 39.0, lng: 35.0 },
    "ABD": { lat: 37.0, lng: -95.0 },
    "Çin": { lat: 35.0, lng: 104.0 },
    "Rusya": { lat: 61.0, lng: 105.0 },
    "Almanya": { lat: 51.0, lng: 10.0 },
    "Brezilya": { lat: -14.0, lng: -51.0 },
    "Fransa": { lat: 46.0, lng: 2.0 },
    "İran": { lat: 32.0, lng: 53.0 },
    "Kuzey Kore": { lat: 40.0, lng: 127.0 }
};

let saldiriVerileri = [];
let istatistikTur = { "DDoS": 0, "Phishing": 0, "SQL": 0 };
let istatistikUlke = {};
for(let ulke in koordinatlar) { istatistikUlke[ulke] = 0; }

// --- 3D HARİTA ---
const world = Globe()
    .globeImageUrl('https://unpkg.com/three-globe/example/img/earth-night.jpg')
    .backgroundImageUrl('https://unpkg.com/three-globe/example/img/night-sky.png')
    .arcsData(saldiriVerileri)
    .arcColor(d => {
        if (d.tur === 'DDoS') return ['red', 'darkred'];
        if (d.tur === 'SQL') return ['magenta', 'purple'];
        return ['yellow', 'orange'];
    })
    .arcDashLength(0.4)
    .arcDashGap(2)
    .arcDashAnimateTime(4000)
    .arcStroke(0.6)
    (document.getElementById('globeViz'));

world.controls().autoRotate = true;
world.controls().autoRotateSpeed = 0.6;

// --- VERİ ÇEKME ---
function veriCek() {
    fetch('/api/saldiri-yap')
        .then(res => res.json())
        .then(veri => {
            const src = koordinatlar[veri.kaynakUlke];
            const dst = koordinatlar[veri.hedefUlke];

            if (src && dst) {
                    let tur = 'Phishing';
                if (veri.paketBoyutu) tur = 'DDoS';
                if (veri.sqlSorgusu) tur = 'SQL';

                istatistikTur[tur]++;
                istatistikUlke[veri.hedefUlke]++;

                const yeniSaldiri = {
                    startLat: src.lat, startLng: src.lng,
                    endLat: dst.lat, endLng: dst.lng,
                    tur: tur
                };

                saldiriVerileri.push(yeniSaldiri);
                if (saldiriVerileri.length > 30) saldiriVerileri.shift();
                world.arcsData([...saldiriVerileri]);

                paneleEkle(veri, tur);
                grafikleriGuncelle();
            }
        });
}

// --- SAĞ PANELİ GÜNCELLEME ---
function paneleEkle(veri, tur) {
    const liste = document.getElementById('log-listesi');
    const zaman = new Date().toLocaleTimeString();

    const kutu = document.createElement('div');
    kutu.className = 'log-kutu';
    if(tur === 'SQL') kutu.style.borderColor = '#d000ff';

    kutu.onclick = function() { detayAc(veri, tur, zaman); };

    // BURAYA DİKKAT: veri.detayliKonum EKLENDİ!
    kutu.innerHTML = `
        <div class="baslik-satir">[${zaman}] ${veri.kaynakUlke} ➔ ${veri.hedefUlke}</div>
        <div class="detay-satir" style="font-size:11px; color:#00f0ff;">
            📍 ${veri.detayliKonum}
        </div>
        <div class="detay-satir">
            Tip: <span style="color:${tur==='DDoS'?'red':(tur==='SQL'?'#d000ff':'yellow')}">${tur}</span> | Detay...
        </div>
    `;

    liste.prepend(kutu);
    if (liste.children.length > 10) liste.removeChild(liste.lastChild);
}

// --- MODAL (DETAY) ---
function detayAc(veri, tip, zaman) {
    const modal = document.getElementById('detay-modal');
    const kKoord = koordinatlar[veri.kaynakUlke];
    const hKoord = koordinatlar[veri.hedefUlke];

    document.getElementById('detay-zaman').innerText = zaman;

    //  Kaynak kısmına Şehri de ekledik
    document.getElementById('detay-kaynak').innerHTML = `${veri.kaynakUlke} <br> <small style="color:#ccc">(${veri.detayliKonum})</small>`;

    document.getElementById('detay-k-koordinat').innerText = `${kKoord.lat}, ${kKoord.lng}`;
    document.getElementById('detay-hedef').innerText = veri.hedefUlke;
    document.getElementById('detay-h-koordinat').innerText = `${hKoord.lat}, ${hKoord.lng}`;

    const turEl = document.getElementById('detay-tur');
    turEl.innerText = tip;
    turEl.style.color = tip==='SQL'?'#d000ff':(tip==='DDoS'?'red':'yellow');

    const teknikEl = document.getElementById('detay-teknik');
    if (tip === "DDoS") teknikEl.innerHTML = `Boyut: ${veri.paketBoyutu} kbps <br> Protokol: UDP Flood`;
    else if (tip === "SQL") teknikEl.innerHTML = `DB: ${veri.veritabaniTuru} <br> Payload: ${veri.sqlSorgusu}`;
    else teknikEl.innerHTML = `İçerik: ${veri.phishingTuru}`;

    modal.style.display = "block";
}

// --- GRAFİK ANALİZİ ---
let pastaChart = null;
let cubukChart = null;

function analizAc() {
    document.getElementById('analiz-modal').style.display = "block";

    if (!pastaChart) {
        const ctx1 = document.getElementById('pastaGrafigi').getContext('2d');
        pastaChart = new Chart(ctx1, {
            type: 'doughnut',
            data: {
                labels: ['DDoS', 'Phishing', 'SQL'],
                datasets: [{
                    data: [0, 0, 0],
                    backgroundColor: ['#ff3333', '#ffff33', '#d000ff'],
                    borderColor: '#000', borderWidth: 2
                }]
            },
            options: { plugins: { legend: { labels: { color: '#fff' } } } }
        });

        const ctx2 = document.getElementById('cubukGrafigi').getContext('2d');
        cubukChart = new Chart(ctx2, {
            type: 'bar',
            data: {
                labels: Object.keys(koordinatlar),
                datasets: [{
                    label: 'Saldırı Sayısı',
                    data: new Array(Object.keys(koordinatlar).length).fill(0),
                    backgroundColor: '#00f0ff'
                }]
            },
            options: {
                scales: {
                    y: { ticks: { color: '#fff' }, grid: { color: '#333' } },
                    x: { ticks: { color: '#fff' }, grid: { color: '#333' } }
                },
                plugins: { legend: { labels: { color: '#fff' } } }
            }
        });
    }
    grafikleriGuncelle();
}

function grafikleriGuncelle() {
    if (pastaChart) {
        pastaChart.data.datasets[0].data = [istatistikTur['DDoS'], istatistikTur['Phishing'], istatistikTur['SQL']];
        pastaChart.update();
        cubukChart.data.datasets[0].data = Object.values(istatistikUlke);
        cubukChart.update();
    }
}

function modalKapat(id) { document.getElementById(id).style.display = "none"; }

setInterval(veriCek, 15000);