import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { tenderAPI, companyAPI } from '../services/api';
import { FileText, Building2, TrendingUp, Clock, DollarSign, MapPin } from 'lucide-react';

const Dashboard = () => {
  const [tenders, setTenders] = useState([]);
  const [companies, setCompanies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [stats, setStats] = useState({
    totalTenders: 0,
    totalCompanies: 0,
    openTenders: 0,
    totalValue: 0,
  });

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      const [tendersRes, companiesRes] = await Promise.all([
        tenderAPI.getAll(),
        companyAPI.getAll(),
      ]);
      
      const tendersData = tendersRes.data;
      const companiesData = companiesRes.data;
      
      setTenders(tendersData.slice(0, 5)); // Show only 5 recent tenders
      setCompanies(companiesData.slice(0, 5)); // Show only 5 companies
      
      setStats({
        totalTenders: tendersData.length,
        totalCompanies: companiesData.length,
        openTenders: tendersData.filter(t => t.status === 'Open').length,
        totalValue: tendersData.reduce((sum, t) => sum + t.estimatedValue, 0),
      });
      
      setLoading(false);
    } catch (error) {
      console.error('Error fetching data:', error);
      setLoading(false);
    }
  };

  const formatCurrency = (value) => {
    return new Intl.NumberFormat('en-IN', {
      style: 'currency',
      currency: 'INR',
      maximumFractionDigits: 0,
    }).format(value);
  };

  const formatDate = (dateString) => {
    return new Date(dateString).toLocaleDateString('en-IN', {
      year: 'numeric',
      month: 'short',
      day: 'numeric',
    });
  };

  if (loading) {
    return (
      <div className="flex justify-center items-center h-screen">
        <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
      </div>
    );
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-gray-800 mb-2">Dashboard</h1>
        <p className="text-gray-600">Overview of government tenders and registered companies</p>
      </div>

      {/* Stats Cards */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8">
        <div className="card bg-gradient-to-br from-blue-500 to-blue-600 text-white">
          <div className="flex items-center justify-between">
            <div>
              <p className="text-blue-100 text-sm font-medium">Total Tenders</p>
              <p className="text-3xl font-bold mt-1">{stats.totalTenders}</p>
            </div>
            <FileText className="h-12 w-12 text-blue-200" />
          </div>
        </div>

        <div className="card bg-gradient-to-br from-green-500 to-green-600 text-white">
          <div className="flex items-center justify-between">
            <div>
              <p className="text-green-100 text-sm font-medium">Open Tenders</p>
              <p className="text-3xl font-bold mt-1">{stats.openTenders}</p>
            </div>
            <Clock className="h-12 w-12 text-green-200" />
          </div>
        </div>

        <div className="card bg-gradient-to-br from-purple-500 to-purple-600 text-white">
          <div className="flex items-center justify-between">
            <div>
              <p className="text-purple-100 text-sm font-medium">Total Companies</p>
              <p className="text-3xl font-bold mt-1">{stats.totalCompanies}</p>
            </div>
            <Building2 className="h-12 w-12 text-purple-200" />
          </div>
        </div>

        <div className="card bg-gradient-to-br from-orange-500 to-orange-600 text-white">
          <div className="flex items-center justify-between">
            <div>
              <p className="text-orange-100 text-sm font-medium">Total Value</p>
              <p className="text-2xl font-bold mt-1">{formatCurrency(stats.totalValue)}</p>
            </div>
            <DollarSign className="h-12 w-12 text-orange-200" />
          </div>
        </div>
      </div>

      {/* Recent Tenders and Companies */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
        {/* Recent Tenders */}
        <div>
          <div className="flex justify-between items-center mb-4">
            <h2 className="text-2xl font-bold text-gray-800">Recent Tenders</h2>
            <Link to="/tenders" className="text-blue-600 hover:text-blue-700 font-medium">
              View All →
            </Link>
          </div>
          
          <div className="space-y-4">
            {tenders.map((tender) => (
              <Link
                key={tender.id}
                to={`/tenders/${tender.id}`}
                className="card block hover:border-blue-300 border-2 border-transparent"
              >
                <div className="flex justify-between items-start mb-2">
                  <h3 className="font-semibold text-gray-800 flex-1">{tender.title}</h3>
                  <span className="badge badge-success ml-2">{tender.status}</span>
                </div>
                <p className="text-sm text-gray-600 mb-3 line-clamp-2">{tender.description}</p>
                <div className="flex flex-wrap gap-4 text-sm text-gray-500">
                  <div className="flex items-center">
                    <DollarSign className="h-4 w-4 mr-1" />
                    {formatCurrency(tender.estimatedValue)}
                  </div>
                  <div className="flex items-center">
                    <MapPin className="h-4 w-4 mr-1" />
                    {tender.location}
                  </div>
                  <div className="flex items-center">
                    <Clock className="h-4 w-4 mr-1" />
                    Deadline: {formatDate(tender.deadline)}
                  </div>
                </div>
              </Link>
            ))}
          </div>
        </div>

        {/* Top Companies */}
        <div>
          <div className="flex justify-between items-center mb-4">
            <h2 className="text-2xl font-bold text-gray-800">Top Companies</h2>
            <Link to="/companies" className="text-blue-600 hover:text-blue-700 font-medium">
              View All →
            </Link>
          </div>
          
          <div className="space-y-4">
            {companies.map((company) => (
              <Link
                key={company.id}
                to={`/companies/${company.id}`}
                className="card block hover:border-blue-300 border-2 border-transparent"
              >
                <div className="flex items-start justify-between mb-2">
                  <h3 className="font-semibold text-gray-800">{company.name}</h3>
                  <TrendingUp className="h-5 w-5 text-green-500" />
                </div>
                <p className="text-sm text-gray-600 mb-3 line-clamp-2">{company.description}</p>
                <div className="flex flex-wrap gap-2 mb-2">
                  {company.categories.slice(0, 2).map((cat, idx) => (
                    <span key={idx} className="badge bg-blue-100 text-blue-800 text-xs">
                      {cat}
                    </span>
                  ))}
                </div>
                <div className="flex items-center justify-between text-sm text-gray-500">
                  <div className="flex items-center">
                    <MapPin className="h-4 w-4 mr-1" />
                    {company.location}
                  </div>
                  <div>{company.employeeCount} employees</div>
                </div>
              </Link>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
