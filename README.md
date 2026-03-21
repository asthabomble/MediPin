# MediPin – Your Nearest care, one pin away

Demo Video : https://drive.google.com/file/d/1T6J6tAvx-FAvbcOUlGgCd7W2YaCVKqgr/view?usp=sharing 

MediPin is a location-based **emergency assistance platform** that helps users quickly find the **nearest hospitals and clinics within a 5km radius**, get **real-time navigation routes**, and follow **step-by-step first-aid instructions** during critical medical situations.

The goal is simple:
When every second matters, **reduce panic and guide users to the fastest medical help**.

---

##  Features

| Feature | Description |
|--------|-------------|
| **Nearby Medical Facility Locator** | Automatically detects the user's current location and shows nearby hospitals & clinics on a live map. |
| **5 KM Radius Safe-Zone Scanning** | Shows only hospitals/clinics that are realistically reachable within emergencies (5 km surrounding area). |
| **Route Navigation & Turn-by-Turn Directions** | Uses Leaflet Routing to provide live **path guidance** to selected hospitals. |
| **Specialized Category Based Search** | Search by specialty (Dentist, ENT, Cardiologist, Pediatrician, etc.) for more accurate results. |
| **Emergency First-Aid Assistance** | Provides **clear step-by-step guidance** for medical emergencies such as heart attack, shock, burns, heatstroke, and more. |
| **User Reviews & Ratings** | Allows users to provide feedback based on their experience at local medical centers. |
| **Secure Authentication** | Login with traditional credentials or **Google OAuth** for seamless access. |

---

## 🛠Tech Stack

### Frontend
- HTML, CSS, JavaScript
- Leaflet.js (Map + Routing)


### Backend
- Java Spring Boot
- Spring Security + OAuth2
- Hibernate + JPA

### Database
- PostgreSQL with PostGIS 

---

## Future Enhancements

- Live ambulance tracking & ETA prediction
- SOS emergency broadcast to saved contacts
- Government-approved hospital quality scoring
- Voice-based navigation & voice-guided first aid

---

## Conclusion

MediPin bridges the gap between **panic and action** during medical emergencies.  
By providing **nearby medical help, navigation routes, and first-aid guidance**, MediPin improves the chances of timely medical response and **saves lives when seconds matter most.**

---
## ▶ How to Run Locally

### Requirements
- Java 17+
- Maven
- PostgreSQL

### 1. Clone the repository
```bash
git clone https://github.com/vimla01/MediPin.git
cd MediPin
```

### 2. Create config file
```bash
cp src/main/resources/application-example.properties src/main/resources/application.properties
```

### 3. Update configuration
Edit `application.properties` and add your:
- Database username & password
- Google OAuth credentials

### 4. Run the application
```bash
mvn spring-boot:run
```

### 5. Open in browser
http://localhost:8080