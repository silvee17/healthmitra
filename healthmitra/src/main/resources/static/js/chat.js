async function sendMessage() {
    const input = document.getElementById('chatInput');
    const box = document.getElementById('chatBox');
    if(!input.value) return;

    box.innerHTML += `<div class="msg user">${input.value}</div>`;
    const userText = input.value;
    input.value = '';
    box.scrollTop = box.scrollHeight;

    try {
        const response = await fetch('/api/chat', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({message: userText})
        });
       const data = await response.json();
    const cleanMessage = data.candidates[0].content.parts[0].text.replace(/\n/g, '<br>');
    box.innerHTML += `<div class="msg bot">${cleanMessage}</div>`;
        box.scrollTop = box.scrollHeight;
    } catch(e) {
        box.innerHTML += `<div class="msg bot" style="color:red;">Error connecting to AI.</div>`;
    }
}