# Quick Route – Your Way, Without Delay

## 📌 Overview
Quick Route is a secure Android-based navigation application that computes the quickest route between locations using real-world road networks. The app combines Firebase Authentication, GPS services, and OpenStreetMap (OSM) to deliver a reliable and transparent routing experience similar to Google Maps, while clearly demonstrating shortest-path algorithm concepts.

Only authenticated users can access routing features, making the application suitable for real-world deployment scenarios such as delivery services and logistics platforms.

## 🎯 Problem Statement
Finding the shortest and most practical route between multiple locations is a challenge for delivery personnel and daily commuters. Many existing routing systems either lack secure access control or do not clearly explain how routes are computed.
Quick Route addresses this by providing secure login functionality along with transparent, graph-based route computation.

## 🛠️ Features
🔐 Secure Login & Signup using Firebase Authentication

📍 GPS-based current location detection

✏️ Manual input of source, destination, and intermediate stops

🗺️ Route visualization using OpenStreetMap

🧮 Quickest route computation inspired by Dijkstra’s Algorithm

## 🧩 Modules Description

1. **Authentication Module**
    - User login and signup using Firebase Authentication
    - Stores user profile data in Firebase Realtime Database

2. **Home Module**
    - Accepts source, destination, and intermediate stops

3. **GPS Module**
    - Fetches current user location using Android Location Services

4. **Routing Module**
    - Computes the shortest route using real-world road network data

5. **Map Visualization Module**
    - Displays routes and markers using OpenStreetMap

## ⚙️ Algorithm Used

1. **Dijkstra’s Algorithm (Conceptual)**
    - Intersections are treated as nodes and roads as weighted edges

2. **Routing Engine (Implementation)**
    - Uses OpenStreetMap road data for realistic route computation
   
## 🔄 Application Flow
1. App launch

2. User login/signup

3. Home screen for route input

4. GPS or manual address processing

5. Shortest path computation

6. Route display on map

##  🖥️ User Interface Screens

## 🧰 Tools & Technologies
* Android Studio

* Java

* Firebase Authentication

* OpenStreetMap (OSM)

* Android GPS & Location Services

* XML (UI Design)

## 💻 Requirements

### Software
- Android 8.0 (Oreo) or higher
- Internet connection
- Google Play Services installed and updated
- Location & Internet permissions
### Hardware
- Minimum 3 GB RAM
- GPS-enabled Android device
- Quad-core processor or higher

## ✅ Advantages
-Secure user authentication

-Real-world route calculation

-Open-source map integration

-Educational and practical implementation

## ⚠️ Limitations
-Internet connectivity required

-GPS accuracy varies by environment

-No live traffic support

## 🚀 Future Enhancements
-Live traffic updates

-Route history tracking

-Offline maps support