# PIEX Exchange — piexchange.ca

**PIEX Exchange** is a secure, web-based currency exchange platform for managing exchange orders, user wallets, KYC verification, notifications, and reporting. This repository contains the source code for the PIEX platform, including the web dashboard and backend services that power [piexchange.ca](https://piexchange.ca) and the PIEX web app at [app.piexchange.ca](https://app.piexchange.ca).

[![Website](https://img.shields.io/badge/Website-piexchange.ca-0A66C2?style=for-the-badge&logo=google-chrome&logoColor=white)](https://piexchange.ca)
[![Web App](https://img.shields.io/badge/Web%20App-app.piexchange.ca-1E8E3E?style=for-the-badge&logo=google-chrome&logoColor=white)](https://app.piexchange.ca)
[![Platform](https://img.shields.io/badge/Platform-PIEX%20Exchange-111827?style=for-the-badge)](https://piexchange.ca)

## Official Links

- **Website:** [https://piexchange.ca](https://piexchange.ca)
- **Web App:** [https://app.piexchange.ca](https://app.piexchange.ca)
- **Repository:** [https://github.com/rezafarazi/PIEX](https://github.com/rezafarazi/PIEX)

## About PIEX Exchange

**PIEX (PIEX Exchange)** is built to streamline digital currency exchange operations with a clear user experience and an admin-ready workflow. The platform available at **piexchange.ca** and **app.piexchange.ca** brings together exchange requests, wallet management, identity verification (KYC), and operational reporting in one place.

Whether you are looking for **PIEX Exchange**, **piexchange.ca**, or the **PIEX app at app.piexchange.ca**, this repository is the official codebase behind the PIEX platform.

## Key Features

- **Exchange Orders:** Create and manage currency exchange requests and order workflows.
- **Transaction Management:** Track transaction history and status in real time.
- **Wallet & Credits:** Manage user balances, wallet activity, and credit operations.
- **KYC Verification:** Collect and review Know Your Customer (KYC) information and documents.
- **Notifications:** Deliver system messages and user notifications.
- **Reports & Analytics:** View operational reports and exchange activity insights.
- **User & Admin Dashboards:** Dedicated interfaces for users and administrators.
- **Bank & Profile Management:** Manage banking details and user profile information.

## Tech Stack

| Layer | Technologies |
|---|---|
| **Frontend** | HTML5, CSS3, JavaScript, Bootstrap 5, jQuery, Chart.js |
| **Backend** | Java, Spring Boot, Hibernate |
| **Database** | MySQL |
| **Build & Tooling** | Maven, npm, Gulp |

## Project Structure

```text
PIEX/
├── PIEX/                    # Frontend web dashboard (PIEX app UI)
│   ├── index.html           # Main dashboard
│   ├── Exchange.html        # Exchange page
│   ├── Wallet.html          # Wallet management
│   ├── Transactions.html    # Transaction history
│   ├── KYC.html             # KYC verification
│   ├── Notifications.html   # Notifications
│   ├── Reports.html         # Reports and analytics
│   ├── Bank.html            # Bank details
│   ├── orders.html          # Orders
│   ├── assets/              # CSS, JS, images, vendor libraries
│   └── gulpfile.js          # Frontend build tasks
├── PIEX-Backend/            # Spring Boot backend service
│   ├── src/                 # Java source code
│   ├── DB/                  # Database scripts
│   └── pom.xml              # Maven configuration
├── DB/                      # Database resources
├── DevOps/                  # Deployment and operations resources
├── PIEX_splash/             # Splash/landing assets
└── README.md
```

## Getting Started

### Prerequisites

- **JDK 9+** (for the backend)
- **Maven**
- **MySQL**
- **Node.js & npm** (for frontend asset builds)

### 1. Clone the Repository

```bash
git clone https://github.com/rezafarazi/PIEX.git
cd PIEX
```

### 2. Backend Setup (Spring Boot)

1. Create a MySQL database for PIEX.
2. Import the database schema from `PIEX-Backend/DB/jowncms_db.sql`.
3. Configure your database connection in the backend Hibernate configuration (`hibernate.cfg.xml`).
4. Run the backend:

```bash
cd PIEX-Backend
mvn spring-boot:run
```

For more backend details, see [`PIEX-Backend/README.md`](PIEX-Backend/README.md).

### 3. Frontend Setup

1. Install frontend dependencies:

```bash
cd PIEX
npm install
```

2. Build frontend assets (optional, for development workflow):

```bash
npm run build
```

3. Open `PIEX/index.html` in a browser, or serve the `PIEX/` directory with a local web server.

## Usage

- Open the PIEX dashboard from `PIEX/index.html`.
- Use the sidebar to access **Exchange**, **Wallet**, **Transactions**, **KYC**, **Notifications**, **Reports**, and **Profile**.
- Admin and operational workflows are supported through the backend and dashboard pages.

## SEO & Brand Keywords

PIEX Exchange • piexchange.ca • app.piexchange.ca • PIEX currency exchange platform • PIEX web app • PIEX dashboard

## Contact & Official Website

For the official PIEX Exchange platform, visit:

- [https://piexchange.ca](https://piexchange.ca)
- [https://app.piexchange.ca](https://app.piexchange.ca)

## License

© PIEX Exchange. All rights reserved.

---

**PIEX Exchange** — [piexchange.ca](https://piexchange.ca) | [app.piexchange.ca](https://app.piexchange.ca)
