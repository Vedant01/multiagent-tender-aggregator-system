import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { companyAPI } from '../services/api';
import { MapPin, Users, DollarSign, Award, Filter, Building2, Plus } from 'lucide-react';

const Companies = () => {
  const [companies, setCompanies] = useState([]);
  const [filteredCompanies, setFilteredCompanies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [selectedCategory, setSelectedCategory] = useState('All');
  
  const categories = ['All', 'Healthcare', 'IT Services', 'Construction', 'Education', 'Transportation', 'Energy', 'Agriculture', 'Technology', 'Infrastructure', 'Manufacturing'];

  useEffect(() => {
    fetchCompanies();
  }, []);

  useEffect(() => {
    if (selectedCategory === 'All') {
      setFilteredCompanies(companies);
    } else {
      setFilteredCompanies(companies.filter(c => c.categories.includes(selectedCategory)));
    }
  }, [selectedCategory, companies]);

  const fetchCompanies = async () => {
    try {
      const response = await companyAPI.getAll();
      setCompanies(response.data);
      setFilteredCompanies(response.data);
      setLoading(false);
    } catch (error) {
      console.error('Error fetching companies:', error);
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

  if (loading) {
    return (
      <div className="flex justify-center items-center h-screen">
        <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
      </div>
    );
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <div className="mb-8 flex justify-between items-start">
        <div>
          <h1 className="text-3xl font-bold text-gray-800 mb-2">Registered Companies</h1>
          <p className="text-gray-600">Explore companies eligible for government tenders</p>
        </div>
        <Link
          to="/companies/add"
          className="btn-primary flex items-center"
        >
          <Plus className="h-5 w-5 mr-2" />
          Add Company
        </Link>
      </div>

      {/* Filter Section */}
      <div className="card mb-6">
        <div className="flex items-center mb-4">
          <Filter className="h-5 w-5 text-gray-600 mr-2" />
          <h3 className="font-semibold text-gray-800">Filter by Category</h3>
        </div>
        <div className="flex flex-wrap gap-2">
          {categories.map((category) => (
            <button
              key={category}
              onClick={() => setSelectedCategory(category)}
              className={`px-4 py-2 rounded-lg font-medium transition-colors ${
                selectedCategory === category
                  ? 'bg-blue-600 text-white'
                  : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
              }`}
            >
              {category}
            </button>
          ))}
        </div>
      </div>

      {/* Companies Count */}
      <div className="mb-4">
        <p className="text-gray-600">
          Showing <span className="font-semibold">{filteredCompanies.length}</span> {filteredCompanies.length === 1 ? 'company' : 'companies'}
        </p>
      </div>

      {/* Companies Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {filteredCompanies.map((company) => (
          <Link
            key={company.id}
            to={`/companies/${company.id}`}
            className="card hover:border-blue-300 border-2 border-transparent transition-all"
          >
            <div className="flex items-start justify-between mb-3">
              <div className="flex items-center">
                <div className="bg-blue-100 p-3 rounded-lg mr-3">
                  <Building2 className="h-6 w-6 text-blue-600" />
                </div>
                <div>
                  <h3 className="text-lg font-bold text-gray-800">{company.name}</h3>
                  <p className="text-sm text-gray-500">{company.industry}</p>
                </div>
              </div>
            </div>

            <p className="text-gray-600 text-sm mb-4 line-clamp-3">{company.description}</p>

            <div className="space-y-2 mb-4">
              <div className="flex items-center text-sm text-gray-600">
                <MapPin className="h-4 w-4 mr-2 text-red-600" />
                <span>{company.location}</span>
              </div>

              <div className="flex items-center text-sm text-gray-600">
                <Users className="h-4 w-4 mr-2 text-purple-600" />
                <span>{company.employeeCount} employees</span>
              </div>

              <div className="flex items-center text-sm text-gray-600">
                <DollarSign className="h-4 w-4 mr-2 text-green-600" />
                <span>Revenue: {formatCurrency(company.annualRevenue)}</span>
              </div>
            </div>

            {/* Categories */}
            <div className="flex flex-wrap gap-2 mb-4">
              {company.categories.slice(0, 3).map((cat) => (
                <span key={cat} className="badge bg-blue-100 text-blue-800 text-xs">
                  {cat}
                </span>
              ))}
            </div>

            {/* Certifications */}
            {company.certifications && company.certifications.length > 0 && (
              <div className="pt-4 border-t border-gray-200">
                <div className="flex items-center text-sm text-gray-600">
                  <Award className="h-4 w-4 mr-2 text-yellow-600" />
                  <span className="font-medium">{company.certifications.length} Certification{company.certifications.length !== 1 ? 's' : ''}</span>
                </div>
              </div>
            )}

            <div className="mt-4 text-sm text-blue-600 font-medium text-right">
              View Details →
            </div>
          </Link>
        ))}
      </div>

      {filteredCompanies.length === 0 && (
        <div className="text-center py-12">
          <p className="text-gray-500 text-lg">No companies found in this category.</p>
        </div>
      )}
    </div>
  );
};

export default Companies;
