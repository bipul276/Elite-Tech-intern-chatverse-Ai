const themeSelect = document.getElementById("themeSelect");
const vibeSelect = document.getElementById("vibeSelect");
const characterSelect = document.getElementById("characterSelect");
const characterName = document.getElementById("characterName");
const characterPersonality = document.getElementById("characterPersonality");
const characterAvatar = document.getElementById("characterAvatar");
const chatBox = document.getElementById("chatBox");
const userInput = document.getElementById("userInput");
const sendBtn = document.getElementById("sendBtn");

const API_BASE = 'http://localhost:8081/api'; // Adjust if backend runs on different port

let currentCharacters = [];

const fallbackCharacters = [
  { id: 'sakura', name: 'Sakura', theme: 'pinky', icon: 'sakura.svg', personality: 'Gentle, poetic, speaks in soft, floral imagery.', vibe: 'chill' },
  { id: 'sparky', name: 'Sparky', theme: 'purple-black', icon: 'sparky.svg', personality: 'Energetic and witty; likes thunder metaphors and quick jokes.', vibe: 'energetic' },
  { id: 'frost', name: 'Frost', theme: 'blue-ice', icon: 'frost.svg', personality: 'Cool, calm, precise; answers concisely.', vibe: 'chill' },
  { id: 'sol', name: 'Sol', theme: 'gold-black', icon: 'solstice.svg', personality: 'Warm and encouraging, uses sunny metaphors.', vibe: 'happy' },
  { id: 'harvest', name: 'Harvest', theme: 'yellow-coffee', icon: 'harvest.svg', personality: 'Grounded, nostalgic, gives practical advice.', vibe: 'mellow' },
  { id: 'luna', name: 'Luna', theme: 'blue-sad', icon: 'luna.svg', personality: 'Melancholic, reflective, speaks in poetic sadness.', vibe: 'sad' },
  { id: 'blaze', name: 'Blaze', theme: 'red-angry', icon: 'blaze.svg', personality: 'Fiery, passionate, uses intense metaphors.', vibe: 'angry' }
];

const fallbackVibes = ['chill', 'energetic', 'happy', 'mellow', 'sad', 'angry'];

/* Load saved theme */
window.onload = () => {
  loadVibes();
  loadCharacters();
  const savedTheme = localStorage.getItem("theme");
  if (savedTheme) {
    document.body.className = savedTheme;
    themeSelect.value = savedTheme;
  }
};

/* Load characters from backend */
async function loadCharacters(vibe = '') {
  try {
    let url = `${API_BASE}/characters`;
    if (vibe) {
      url = `${API_BASE}/recommend?vibe=${vibe}`;
    }
    const response = await fetch(url);
    const characters = await response.json();
    currentCharacters = characters;
    populateCharacterSelect(characters);
  } catch (error) {
    console.error('Failed to load characters:', error);
    // Fallback to default characters if backend is not available
    let characters = fallbackCharacters;
    if (vibe) {
      characters = fallbackCharacters.filter(c => c.vibe === vibe);
    }
    currentCharacters = characters;
    populateCharacterSelect(currentCharacters);
  }
}

/* Load vibes from backend */
async function loadVibes() {
  try {
    const response = await fetch(`${API_BASE}/vibes`);
    const vibes = await response.json();
    populateVibeSelect(vibes);
  } catch (error) {
    console.error('Failed to load vibes:', error);
    populateVibeSelect(fallbackVibes);
  }
}

function populateVibeSelect(vibes) {
  vibeSelect.innerHTML = '<option value="">All</option>';
  vibes.forEach(vibe => {
    const option = document.createElement('option');
    option.value = vibe;
    option.textContent = vibe.charAt(0).toUpperCase() + vibe.slice(1);
    vibeSelect.appendChild(option);
  });
}

function populateCharacterSelect(characters) {
  characterSelect.innerHTML = '';
  characters.forEach(char => {
    const option = document.createElement('option');
    option.value = char.id;
    option.textContent = char.name;
    characterSelect.appendChild(option);
  });
  // Initialize character info without triggering a full change event
  if (characters.length > 0) {
    updateCharacterInfo(characters[0].id);
  }
}

/* Theme change */
themeSelect.addEventListener("change", () => {
  document.body.className = themeSelect.value;
  localStorage.setItem("theme", themeSelect.value);
});

/* Vibe change */
vibeSelect.addEventListener("change", () => {
  loadCharacters(vibeSelect.value);
});

/* Character change */
characterSelect.addEventListener("change", () => {
  const selectedId = characterSelect.value;
  // Find character data (assuming we have it from loadCharacters)
  // For simplicity, we'll fetch again or store globally
  updateCharacterInfo(selectedId);
});

async function updateCharacterInfo(characterId) {
  try {
    const char = currentCharacters.find(c => c.id === characterId);
    if (char) {
      characterName.textContent = char.name;
      characterPersonality.textContent = char.personality;
      characterAvatar.src = `assets/icons/${char.icon}`;
      const theme = "theme-" + char.theme;
      document.body.className = theme;
      themeSelect.value = theme;
      localStorage.setItem("theme", theme);
    }
  } catch (error) {
    console.error('Failed to update character info:', error);
  }
}

/* Send message */
const chatForm = document.getElementById("chatForm");
chatForm.addEventListener("submit", e => {
  e.preventDefault();
  sendMessage();
});

function sendMessage() {
  const text = userInput.value.trim();
  if (!text) return;

  addMessage(text, "user");
  userInput.value = "";

  // Get selected character
  const characterId = characterSelect.value;

  // Call backend API
  fetch(`${API_BASE}/chat`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({
      characterId: characterId,
      message: text
    })
  })
    .then(response => response.json())
    .then(data => {
      addMessage(data.reply, "ai");
    })
    .catch(error => {
      console.error('Error:', error);
      addMessage("Sorry, I couldn't get a response. Please try again.", "ai");
    });
}

function addMessage(text, type) {
  const msg = document.createElement("div");
  msg.className = `message ${type}`;
  msg.textContent = text;
  chatBox.appendChild(msg);
  chatBox.scrollTop = chatBox.scrollHeight;
}

/* Settings modal */
function openSettings() {
  document.getElementById("settingsModal").classList.remove("hidden");
}

function closeSettings() {
  document.getElementById("settingsModal").classList.add("hidden");
}
