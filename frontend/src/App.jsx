import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navbar from './components/Navbar';
import Dashboard from './pages/Dashboard';
import Tenders from './pages/Tenders';
import TenderDetail from './pages/TenderDetail';
import Companies from './pages/Companies';
import CompanyDetail from './pages/CompanyDetail';
import AddCompany from './pages/AddCompany';

function App() {
  return (
    <Router>
      <div className="min-h-screen bg-gray-50">
        <Navbar />
        <Routes>
          <Route path="/" element={<Dashboard />} />
          <Route path="/tenders" element={<Tenders />} />
          <Route path="/tenders/:id" element={<TenderDetail />} />
          <Route path="/companies" element={<Companies />} />
          <Route path="/companies/add" element={<AddCompany />} />
          <Route path="/companies/:id" element={<CompanyDetail />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
