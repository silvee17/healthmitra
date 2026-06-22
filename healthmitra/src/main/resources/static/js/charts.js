const userId = localStorage.getItem('healthMitraId') || 'guest';
let chartInstance = null;

async function fetchAndDrawChart() {
    const res = await fetch(`/api/vitals/${userId}`);
    const data = await res.json();
    
    // Reverse to show oldest to newest on graph left-to-right
    const dates = data.map(d => new Date(d.recordedAt).toLocaleTimeString()).reverse();
    const heartRates = data.map(d => d.heartRate).reverse();

    const ctx = document.getElementById('vitalsChart').getContext('2d');
    if(chartInstance) chartInstance.destroy();
    
    chartInstance = new Chart(ctx, {
        type: 'line',
        data: {
            labels: dates,
            datasets: [{ label: 'Heart Rate (bpm)', data: heartRates, borderColor: '#00b894', tension: 0.3 }]
        }
    });
}

async function saveVitals() {
    const hr = document.getElementById('hr').value;
    const bs = document.getElementById('bs').value;
    const bp = document.getElementById('bp').value;
    if(!hr || !bs || !bp) return alert("Fill all fields");

    await fetch('/api/vitals/add', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({ userId, heartRate: hr, bloodSugar: bs, bloodPressure: bp })
    });
    fetchAndDrawChart();
}

fetchAndDrawChart();