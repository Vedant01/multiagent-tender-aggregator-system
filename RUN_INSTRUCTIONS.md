# How to Run the Multi-agent Tender Aggregator System

## Prerequisites
- Java 17+ (You have Java 24 installed ✓)
- Node.js 16+ 
- Maven (or use your IDE's Maven integration)

## Option 1: Using IDE (Recommended)

### Backend
1. Open the project in your IDE (IntelliJ IDEA, Eclipse, VS Code with Java extensions)
2. Locate `src/main/java/com/tenderaggregator/TenderAggregatorApplication.java`
3. Right-click and select "Run" or "Debug"
4. The backend will start on `http://localhost:8080`

### Frontend
1. Open a terminal
2. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```
3. Start the development server:
   ```bash
   npm run dev
   ```
4. The frontend will start on `http://localhost:5173`
5. Open your browser and go to `http://localhost:5173`

## Option 2: Using Command Line

### Backend
If you have Maven installed:
```bash
mvn clean install
mvn spring-boot:run
```

If Maven is not installed, you can install it via Homebrew:
```bash
brew install maven
```

### Frontend
```bash
cd frontend
npm install  # Only needed first time
npm run dev
```

## What to Expect

### Backend (http://localhost:8080)
- REST API endpoints available at `/api/tenders`, `/api/companies`, `/api/matching`
- H2 Console available at `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:tenderdb`
  - Username: `sa`
  - Password: (leave empty)
- Sample data automatically loaded on startup

### Frontend (http://localhost:5173)
- **Dashboard**: Overview with statistics and recent tenders/companies
- **Tenders Page**: Browse all government tenders with filtering
- **Companies Page**: View all registered companies
- **Detail Pages**: Click on any tender or company to see full details and matches

## Features to Explore

1. **Dashboard**
   - View statistics (total tenders, open tenders, companies, total value)
   - See recent tenders and top companies
   - Click on any card to view details

2. **Tenders**
   - Filter by category (Healthcare, IT Services, Construction, Education, Transportation)
   - View tender details including deadline, value, location
   - See matching companies for each tender

3. **Companies**
   - Filter by category
   - View company profiles with certifications
   - See relevant tenders for each company

4. **Smart Matching**
   - System automatically matches tenders with companies based on categories
   - View matched companies when viewing a tender
   - View relevant tenders when viewing a company

## Troubleshooting

### Backend Issues
- **Port 8080 already in use**: Stop any other application using port 8080
- **Database errors**: The H2 database is in-memory and resets on each restart

### Frontend Issues
- **Port 5173 already in use**: Stop the existing Vite server or it will use port 5174
- **API connection errors**: Ensure the backend is running on port 8080
- **CORS errors**: CORS is configured to allow `http://localhost:5173`

### Dependencies
If you encounter dependency issues:
```bash
# Backend
mvn clean install -U

# Frontend
cd frontend
rm -rf node_modules package-lock.json
npm install
```

## Sample Data

The application includes:
- 6 Government Tenders
- 6 Companies
- Automatic category-based matching

All data is pre-loaded when the application starts.

## API Testing

You can test the API directly using curl or Postman:

```bash
# Get all tenders
curl http://localhost:8080/api/tenders

# Get all companies
curl http://localhost:8080/api/companies

# Get matching companies for tender ID 1
curl http://localhost:8080/api/matching/tender/1
```

## Notes for Assignment Submission

- The UI is modern, clean, and intuitive with Tailwind CSS
- All data is placeholder/sample data as requested
- The system demonstrates tender-company matching functionality
- Responsive design works on desktop and mobile
- Professional color scheme and icons using Lucide React
