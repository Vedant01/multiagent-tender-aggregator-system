# Multi-agent Tender Aggregator System

A modern web application for aggregating government tenders and intelligently matching them with suitable companies/labs.

## Features

- **Dashboard**: Overview of tenders and companies with statistics
- **Tender Management**: Browse, filter, and view detailed information about government tenders
- **Company Directory**: Explore registered companies and their capabilities
- **Smart Matching**: Automatically match tenders with suitable companies based on categories
- **Modern UI**: Clean, intuitive interface built with React and Tailwind CSS
- **RESTful API**: Spring Boot backend with JPA/Hibernate
- **Company Profiles**: View detailed company information and expertise areas
- **Smart Matching**: Automatically match tenders with relevant companies based on categories
- **Bid Submission**: Submit bids for tenders with comprehensive forms
- **Real-time Updates**: Track tender deadlines and status

### User Interface
- Modern, responsive design with gradient backgrounds
- Intuitive navigation and search functionality
- Interactive cards and animations
- Mobile-friendly layout
- Beautiful color schemes and typography

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.1.0
- **Language**: Java 17
- **Template Engine**: Thymeleaf
- **Build Tool**: Maven
- **Architecture**: MVC (Model-View-Controller)

### Frontend
- **CSS Framework**: Bootstrap 5.3.0
- **Icons**: Font Awesome 6.4.0
- **JavaScript**: Vanilla JS with modern ES6+ features
- **Custom Styling**: Advanced CSS with gradients, animations, and transitions

### Data Storage
- In-memory repositories (for demonstration purposes)
- Can be easily extended to use JPA/Hibernate with databases

## Project Structure

```
tender-aggregator/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/tenderaggregator/
│   │   │       ├── TenderAggregatorApplication.java
│   │   │       ├── controller/
│   │   │       │   └── HomeController.java
│   │   │       ├── entity/
│   │   │       │   ├── Tender.java
│   │   │       │   ├── Company.java
│   │   │       │   └── Bid.java
│   │   │       ├── repository/
│   │   │       │   ├── TenderRepository.java
│   │   │       │   └── CompanyRepository.java
│   │   │       └── service/
│   │   │           ├── TenderService.java
│   │   │           └── CompanyService.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   └── style.css
│   │       │   └── js/
│   │       │       └── main.js
│   │       ├── templates/
│   │       │   ├── fragments/
│   │       │   │   └── layout.html
│   │       │   ├── index.html
│   │       │   ├── tenders.html
│   │       │   ├── tender-details.html
│   │       │   ├── companies.html
│   │       │   └── company-details.html
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd windsurf-project
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

4. Open your browser and navigate to:
```
http://localhost:8080
```

## Sample Data

The application comes pre-loaded with sample data:

### Tenders (6 samples)
- Construction of New Government Hospital (Healthcare)
- E-Governance Portal Development (IT Services)
- Smart City Infrastructure Project (IT Services)
- Highway Construction and Maintenance (Construction)
- School Building Renovation (Education)
- Public Transportation Fleet Modernization (Transportation)

### Companies (6 samples)
- InfraBuild Solutions (Healthcare, Construction)
- TechNova Systems (IT Services)
- EduTech Builders (Education, Construction)
- SmartTransit Solutions (Transportation)
- MegaInfra Corp (Construction, Transportation)
- HealthCare Infra Ltd (Healthcare, Construction)

## Key Pages

### Home Page (`/`)
- Dashboard with quick stats
- Recent tenders overview
- Featured companies
- Quick navigation

### Tenders Page (`/tenders`)
- Complete list of all tenders
- Category-based filtering
- Advanced search functionality
- Sortable table view

### Tender Details (`/tender-details?id={id}`)
- Comprehensive tender information
- Matching companies display
- Important dates timeline
- Bid submission form
- Document downloads

### Companies Page (`/companies`)
- Grid view of all companies
- Category filtering
- Company stats and certifications
- Contact information

### Company Details (`/company-details?id={id}`)
- Detailed company profile
- Company statistics
- Certifications and accreditations
- Relevant tenders
- Contact form

## Features Highlights

### Beautiful UI
- Gradient backgrounds and modern color schemes
- Smooth animations and transitions
- Responsive design for all devices
- Interactive hover effects
- Professional typography

### Smart Matching
- Automatic tender-company matching based on categories
- Relevant tender suggestions for companies
- Matching companies display on tender details

### User Experience
- Intuitive navigation
- Quick search and filters
- Modal forms for actions
- Success/error notifications
- Loading states

## Configuration

Edit `src/main/resources/application.properties` to customize:
- Server port
- Thymeleaf settings
- Logging levels
- DevTools configuration

## Future Enhancements

- User authentication and authorization
- Database integration (PostgreSQL/MySQL)
- File upload for bid documents
- Email notifications
- Advanced analytics dashboard
- Bid tracking and management
- Company verification system
- Tender recommendation engine
- RESTful API endpoints
- Admin panel

## Development

### Hot Reload
The application uses Spring DevTools for automatic restart on code changes.

### Adding New Tenders/Companies
Modify the `initializeSampleData()` method in `HomeController.java` to add more sample data.

### Customizing Styles
Edit `src/main/resources/static/css/style.css` to customize the appearance.

### Adding New Pages
1. Create a new HTML template in `src/main/resources/templates/`
2. Add a new controller method in `HomeController.java`
3. Use Thymeleaf layout decorator for consistent styling

## License

This project is created for educational/assignment purposes.

## Author

Created as an assignment submission for the Multi-agent Tender Aggregator System.

## Support

For issues or questions, please contact the development team.

---

**Note**: This is a demonstration application with sample data. For production use, implement proper database integration, security measures, and data validation.
