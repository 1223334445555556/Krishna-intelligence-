# Krishi Intelligence

A Java 21 + Spring Boot + MySQL full-stack agricultural farm-record and decision-support prototype.

## Features in this starter release

- Farm record creation, listing and deletion through REST APIs
- MySQL persistence using Spring Data JPA
- Dashboard with farm count, land area, estimated revenue and estimated profit
- Cost-versus-revenue chart using Chart.js
- Responsive HTML5/CSS3 interface with jQuery interactions
- Maven build
- JGit dependency included for the next Git automation milestone

> This is a software prototype. Figures and summaries are based only on data entered by the user. It does not diagnose crop disease, measure soil, predict yields or prescribe irrigation/pesticide use.

## Requirements

- JDK 21
- Maven 3.9+
- MySQL 8+
- Git (optional, for version control)

## 1. Create the database

Open MySQL Workbench or a MySQL terminal and run:

```sql
CREATE DATABASE krishi_intelligence
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

## 2. Configure database credentials

The default connection is `localhost:3306`, username `root`, and blank password. Prefer environment variables rather than putting passwords in source code.

Linux/macOS:
```bash
export DB_URL='jdbc:mysql://localhost:3306/krishi_intelligence'
export DB_USERNAME='root'
export DB_PASSWORD='your_mysql_password'
```

Windows PowerShell:
```powershell
$env:DB_URL='jdbc:mysql://localhost:3306/krishi_intelligence'
$env:DB_USERNAME='root'
$env:DB_PASSWORD='your_mysql_password'
```

## 3. Run the application

From the project directory:

```bash
mvn clean spring-boot:run
```

Open http://localhost:8080

To build an executable JAR:
```bash
mvn clean package
java -jar target/krishi-intelligence-1.0.0.jar
```

## REST API

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/farms` | List all farm records |
| GET | `/api/farms/{id}` | Read one record |
| POST | `/api/farms` | Create a record |
| DELETE | `/api/farms/{id}` | Delete a record |
| GET | `/api/farms/summary` | Dashboard summary |

Example POST body:
```json
{
  "farmerName": "Asha Devi",
  "village": "Dugawar",
  "crop": "Wheat",
  "landAcres": 2.5,
  "estimatedCost": 18000,
  "estimatedRevenue": 29000,
  "sowingDate": "2026-11-15",
  "notes": "Example demonstration record"
}
```

## Git and GitHub

Initialize and commit locally:

```bash
git init
git add .
git commit -m "Initial Krishi Intelligence application"
```

Create an empty repository on GitHub, then connect it:

```bash
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/krishi-intelligence.git
git push -u origin main
```

Never put GitHub tokens, passwords, or MySQL credentials in the repository. Use GitHub's secure authentication flow.

## JGit milestone

JGit is included in `pom.xml`. A future milestone can use JGit to inspect repository status, create commits, clone repositories and push changes. Keep GitHub authentication outside source code and never accept arbitrary filesystem paths from public API requests.

## Suggested next milestones

1. Add farmer accounts, secure authentication and role-based access.
2. Add field-level soil observations with units, timestamps and source attribution.
3. Add crop calendar and farm activity records.
4. Add data import/export and PDF reports.
5. Integrate trusted weather and public market-price sources with clear timestamps.
6. Add automated tests, audit logs and deployment configuration.

## Project structure

```text
src/main/java/com/krishi/intelligence/
  controller/   REST and dashboard controllers
  model/        JPA entities
  repository/   Spring Data repositories
  service/      Business logic
src/main/resources/
  templates/    Thymeleaf HTML
  static/css/   CSS3
  static/js/    jQuery and Chart.js integration
```

## License

For educational and portfolio use. Add a license before public redistribution.
