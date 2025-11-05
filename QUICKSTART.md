# Quick Start Guide

## Multi-agent Tender Aggregator System

### Running the Application

The application is currently running on **http://localhost:8080**

### Main Features

#### 1. Home Page (/)
- **Dashboard Overview**: See total active tenders, registered companies, and categories
- **Recent Tenders**: Quick view of the latest government tenders
- **Featured Companies**: Browse top companies in the system
- **Quick Navigation**: Easy access to all sections

#### 2. Browse Tenders (/tenders)
- View all available government tenders
- Filter by category (Construction, IT Services, Healthcare, Education, Transportation)
- Search functionality
- Sort by deadline, value, or status
- Click on any tender to view full details

#### 3. Tender Details (/tender-details?id={id})
- Complete tender information
- Government department and requirements
- Estimated value and deadline
- Matching companies based on expertise
- Submit bid functionality
- Download tender documents
- Important dates timeline
- Contact information

#### 4. Browse Companies (/companies)
- Grid view of all registered companies
- Filter by category and certifications
- View company stats (employees, revenue, established year)
- Search by location or industry
- Click on any company for detailed profile

#### 5. Company Details (/company-details?id={id})
- Comprehensive company profile
- Expertise areas and certifications
- Company statistics and achievements
- Recent projects portfolio
- Relevant tender recommendations
- Contact form
- Quick actions (save, share, download profile)

### Sample Data Included

#### Tenders (6 samples):
1. **Construction of New Government Hospital** - Healthcare, $5M
2. **E-Governance Portal Development** - IT Services, $1.2M
3. **Smart City Infrastructure Project** - IT Services, $8.5M
4. **Highway Construction and Maintenance** - Construction, $25M
5. **School Building Renovation** - Education, $3.5M
6. **Public Transportation Fleet Modernization** - Transportation, $15M

#### Companies (6 samples):
1. **InfraBuild Solutions** - Healthcare & Construction
2. **TechNova Systems** - IT Services
3. **EduTech Builders** - Education & Construction
4. **SmartTransit Solutions** - Transportation
5. **MegaInfra Corp** - Construction & Transportation
6. **HealthCare Infra Ltd** - Healthcare & Construction

### UI Features

#### Beautiful Design Elements:
- **Gradient Backgrounds**: Purple to violet gradient theme
- **Smooth Animations**: Hover effects, transitions, and fade-ins
- **Responsive Layout**: Works perfectly on desktop, tablet, and mobile
- **Interactive Cards**: Hover to see elevation effects
- **Modern Typography**: Clean, professional fonts
- **Color-coded Categories**: Easy visual identification
- **Status Badges**: Clear tender and bid status indicators

#### User Experience:
- **Intuitive Navigation**: Clear menu structure
- **Quick Search**: Find tenders and companies instantly
- **Smart Filters**: Category-based filtering
- **Modal Forms**: Clean bid submission and contact forms
- **Success Notifications**: Visual feedback for actions
- **Loading States**: Smooth transitions

### How to Use

#### For Tender Seekers:
1. Go to **Tenders** page
2. Browse or filter by category
3. Click on a tender to view details
4. Check matching companies
5. Submit a bid using the form

#### For Companies:
1. Go to **Companies** page
2. Browse company profiles
3. View relevant tenders for each company
4. Contact companies directly

#### Smart Matching:
- The system automatically matches tenders with companies based on:
  - Category alignment
  - Certifications
  - Expertise areas
  - Industry experience

### Technical Details

- **Framework**: Spring Boot 3.1.0
- **Language**: Java 17
- **Frontend**: Bootstrap 5.3.0, Custom CSS, Vanilla JavaScript
- **Template Engine**: Thymeleaf
- **Port**: 8080

### Stopping the Application

To stop the application, press `Ctrl+C` in the terminal where it's running.

### Restarting the Application

```bash
cd /Users/ishaanyadav/CascadeProjects/windsurf-project
java -jar target/tender-aggregator-0.0.1-SNAPSHOT.jar
```

Or use your IDE's run configuration.

### Browser Compatibility

- Chrome (Recommended)
- Firefox
- Safari
- Edge

### Performance Tips

- The application uses in-memory storage, so data resets on restart
- For production, integrate with a database (PostgreSQL/MySQL)
- Enable caching for better performance
- Use CDN for static assets in production

### Customization

#### Change Colors:
Edit `/src/main/resources/static/css/style.css` and modify the CSS variables:
```css
:root {
    --primary-color: #4f46e5;
    --primary-dark: #4338ca;
    --primary-light: #818cf8;
    /* ... more variables */
}
```

#### Add More Data:
Edit `/src/main/java/com/tenderaggregator/controller/HomeController.java` in the `initializeSampleData()` method.

### Troubleshooting

**Port Already in Use:**
- Change the port in `application.properties`: `server.port=8081`

**Application Won't Start:**
- Check Java version: `java -version` (should be 17+)
- Verify all dependencies are downloaded
- Check logs for error messages

**Styles Not Loading:**
- Clear browser cache
- Check browser console for errors
- Verify static resources are in correct folders

### Next Steps

1. Explore all pages and features
2. Test the bid submission form
3. Try filtering and searching
4. View the responsive design on different screen sizes
5. Check out the company matching algorithm

---

**Enjoy using the Multi-agent Tender Aggregator System!**

For questions or issues, refer to the main README.md file.
