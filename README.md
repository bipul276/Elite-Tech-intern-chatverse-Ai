# ChatVerse AI - Java Internship Project

This project demonstrates four key Java programming tasks for the EliteTech Java Internship. It includes file handling, REST API client, multithreaded chat application, and an AI-based recommendation system.

## Project Overview

- **Language**: Java 11
- **Build Tool**: Maven
- **Structure**: Single Maven project with multiple packages
- **Frontend**: Simple HTML/CSS/JS for the recommendation system

## Internship Tasks Implemented

### Task 1: File Handling Utility
**Location**: `com.chatverse.filehandling.Main`
- Reads text files
- Writes to text files
- Modifies file content
- **Run**: `mvn exec:java -Dexec.mainClass="com.chatverse.filehandling.Main"`

### Task 2: REST API Client
**Location**: `com.chatverse.restclient.Main`
- Calls public REST API (JSONPlaceholder)
- Uses Java HttpClient
- Parses JSON with Jackson
- **Run**: `mvn exec:java -Dexec.mainClass="com.chatverse.restclient.Main"`

### Task 3: Multithreaded Chat Application
**Location**: `com.chatverse.chat.Main`
- Socket-based chat server and client
- Supports multiple clients
- Threaded for concurrent connections
- **Run**: `mvn exec:java -Dexec.mainClass="com.chatverse.chat.Main"` (choose server or client)

### Task 4: AI-Based Recommendation System
**Location**: `com.chatverse.recommendation.Main` (console) and Spring Boot web app
- Recommends characters based on user vibe preferences
- Uses Java collections and streams
- Web interface available via Spring Boot
- **Console Run**: `mvn exec:java -Dexec.mainClass="com.chatverse.recommendation.Main"`
- **Web Run**: `mvn spring-boot:run` (then open frontend/index.html)

## Project Structure
```
ChatVerse-AI/
├── src/main/java/com/chatverse/
│   ├── filehandling/Main.java
│   ├── restclient/Main.java
│   ├── chat/
│   │   ├── Main.java
│   │   ├── ChatServer.java
│   │   └── ChatClient.java
│   ├── recommendation/Main.java
│   ├── Main.java (Spring Boot)
│   ├── ChatController.java
│   ├── ChatService.java
│   └── Character.java
├── src/main/resources/data/characters.json
├── frontend/
│   ├── index.html
│   ├── style.css
│   ├── script.js
│   └── assets/icons/*.svg
├── pom.xml
└── README.md
```

## Prerequisites

- Java 11 or higher
- Maven 3.6+

## How to Run

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd ChatVerse-AI
   ```

2. **Compile the project**
   ```bash
   mvn clean compile
   ```

3. **Run individual tasks**
   - File Handling: `mvn exec:java -Dexec.mainClass="com.chatverse.filehandling.Main"`
   - REST Client: `mvn exec:java -Dexec.mainClass="com.chatverse.restclient.Main"`
   - Chat Application: `mvn exec:java -Dexec.mainClass="com.chatverse.chat.Main"`
   - Recommendation (console): `mvn exec:java -Dexec.mainClass="com.chatverse.recommendation.Main"`

4. **Run the web application (for recommendation system)**
   ```bash
   mvn spring-boot:run
   ```
   Then open `frontend/index.html` in your browser.

## Characters Available

- **Sakura**: Gentle, poetic, cherry blossom theme
- **Sparky**: Energetic, witty, thunder theme
- **Frost**: Cool, precise, winter theme
- **Sol**: Warm, encouraging, summer theme
- **Harvest**: Grounded, nostalgic, autumn theme
- **Luna**: Melancholic, reflective, moon theme
- **Blaze**: Fiery, passionate, fire theme

## Available Vibes

- chill
- energetic
- happy
- mellow
- sad
- angry

## Deployment to Cloud

### Prerequisites
- Git installed (download from https://git-scm.com/download/win)
- GitHub account
- Railway account (free tier available at railway.app)

### Steps

1. **Install Git** (if not already installed)
   ```bash
   # Download and install from https://git-scm.com/download/win
   ```

2. **Initialize Git Repository**
   ```bash
   cd ChatVerse-AI
   git init
   git add .
   git commit -m "Initial commit for Java internship project"
   ```

3. **Create GitHub Repository**
   - Go to https://github.com/new
   - Create a new repository named `ChatVerse-AI`
   - Do not initialize with README

4. **Push to GitHub**
   ```bash
   git remote add origin https://github.com/YOUR_USERNAME/ChatVerse-AI.git
   git push -u origin main
   ```

5. **Deploy to Railway**
   - Sign up at https://railway.app
   - Click "New Project" > "Deploy from GitHub repo"
   - Connect your GitHub account and select `ChatVerse-AI`
   - Set root directory to `/` (root)
   - Railway will detect Maven and deploy the Spring Boot app
   - Once deployed, get the public URL from Railway dashboard

6. **Update Frontend API URL**
   - In `frontend/script.js`, change `API_BASE` to your Railway URL
   - For example: `const API_BASE = 'https://your-app-name.up.railway.app/api';`
   - Commit and push the change

7. **Deploy Frontend**
   - For frontend, you can use Vercel or Netlify
   - Upload the `frontend` folder to Vercel (vercel.com)
   - Or use `vercel --prod` if Vercel CLI is installed

Your backend will be accessible at the Railway URL, and frontend at Vercel/Netlify URL.

## Internship Task Mapping

This project fulfills all four required internship tasks:
1. ✅ File Handling Utility
2. ✅ REST API Client
3. ✅ Multithreaded Chat Application
4. ✅ AI-Based Recommendation System

Each task is clearly separated in its own package and can be run independently.
5. Get the deployed URL (e.g., `https://your-app.railway.app`)

**Render (Free tier):**
1. Sign up at render.com
2. Create new Web Service from GitHub repo
3. Set build command: `mvn clean install`
4. Set start command: `java -jar target/chatverse-backend-1.0.0.jar`
5. Deploy

**Heroku:**
1. Install Heroku CLI
2. `heroku create your-app-name`
3. `git push heroku main`
4. Heroku detects Maven and deploys

### Frontend
**GitHub Pages:**
1. Push code to GitHub
2. Go to repo Settings > Pages
3. Source: Deploy from branch, select `main`, folder `/frontend`
4. Access at `https://yourusername.github.io/repo-name/`

**Vercel:**
1. Connect GitHub to Vercel
2. Set root directory to `frontend`
3. Deploy

### Full Online Setup
1. Deploy backend to Railway/Render/Heroku
2. Update `API_BASE` in `frontend/script.js` from `'http://localhost:8080/api'` to your deployed backend URL (e.g., `'https://your-app.railway.app/api'`)
3. Deploy frontend to GitHub Pages or Vercel
4. The app is now live and fully functional!

## Live Demo
Frontend: [Your GitHub Pages/Vercel URL]
Backend: [Your Railway/Render URL]