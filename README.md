# PIEX Exchange Platform

PIEX is a web-based exchange platform for managing currency transactions, user wallets, KYC, notifications, and reporting. The project consists of a frontend (HTML/CSS/JS) and a backend (Spring Boot, Hibernate, MySQL).

## Project Structure

```
PIEX/
  ├── *.html                # Frontend pages (Dashboard, Wallet, KYC, Transactions, etc.)
  ├── assets/               # CSS, images, JS, vendor libraries
  ├── bb/                   # Additional dashboard templates
  ├── gulpfile.js           # Frontend build tasks
  ├── package.json          # Frontend dependencies
PIEX-Backend/
  ├── src/                  # Java backend source code
  ├── DB/                   # Database scripts
  ├── pom.xml               # Maven configuration
  ├── README.md             # Backend setup instructions
SpringPiEx/
  ├── ...                   # Additional resources
```

## Features

- Currency exchange orders and transaction management
- User wallet and credit system
- KYC (Know Your Customer) form and status tracking
- Notifications and system messages
- Admin and user dashboards
- Reports and analytics

## Getting Started

### Prerequisites

- JDK 1.9+
- Maven
- MySQL

### Backend Setup

1. **Clone the repository:**
   ```sh
   git clone https://github.com/rezafarazi/SpringCms.git
   ```
2. **Install MySQL and create a database.**
3. **Import the database schema:**
   - Use `DB/jowncms_db.sql` to initialize the database.
4. **Configure Hibernate:**
   - Edit `hibernate.cfg.xml` with your DB credentials.
5. **Build and run the backend:**
   ```sh
   mvn spring-boot:run
   ```

See [PIEX-Backend/README.md](PIEX-Backend/README.md) for detailed backend instructions.

### Frontend Setup

1. **Install Node.js dependencies:**
   ```sh
   npm install
   ```
2. **Build frontend assets:**
   ```sh
   npm run build
   ```
3. **Open `index.html` or other HTML files in your browser.**

## Usage

- Access the dashboard via `index.html`.
- Manage transactions, wallet, KYC, and notifications from the sidebar menu.
- Admin features are available in the backend and via dedicated dashboard pages.

## Technologies

- **Frontend:** HTML, CSS, JavaScript, Bootstrap, Material Design Icons
- **Backend:** Java, Spring Boot, Hibernate, MySQL
- **Build Tools:** Maven, Gulp, npm

## License

© PIEX Exchange. All rights reserved.

---

Powered