import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { tenderAPI } from '../services/api';
import { DollarSign, MapPin, Clock, Building, Filter } from 'lucide-react';

const Tenders = () => {
  const [tenders, setTenders] = useState([]);
  const [filteredTenders, setFilteredTenders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [selectedCategory, setSelectedCategory] = useState('All');
  
  const categories = ['All', 'Healthcare', 'IT Services', 'Construction', 'Education', 'Transportation', 'Energy', 'Agriculture', 'Technology', 'Infrastructure', 'Manufacturing'];

  useEffect(() => {
    fetchTenders();
  }, []);

  useEffect(() => {
    if (selectedCategory === 'All') {
      setFilteredTenders(tenders);
    } else {
      setFilteredTenders(tenders.filter(t => t.category === selectedCategory));
    }
  }, [selectedCategory, tenders]);

  const fetchTenders = async () => {
    try {
      const response = await tenderAPI.getAll();
      setTenders(response.data);
      setFilteredTenders(response.data);
      setLoading(false);
    } catch (error) {
      console.error('Error fetching tenders:', error);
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

  const getStatusBadgeClass = (status) => {
    switch (status) {
      case 'Open':
        return 'badge-success';
      case 'Closed':
        return 'badge-danger';
      case 'Awarded':
        return 'badge-warning';
      default:
        return 'badge-success';
    }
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
        <h1 className="text-3xl font-bold text-gray-800 mb-2">Government Tenders</h1>
        <p className="text-gray-600">Browse and explore available government tenders</p>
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

      {/* Tenders Count */}
      <div className="mb-4">
        <p className="text-gray-600">
          Showing <span className="font-semibold">{filteredTenders.length}</span> tender{filteredTenders.length !== 1 ? 's' : ''}
        </p>
      </div>

      {/* Tenders Grid */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        {filteredTenders.map((tender) => (
          <Link
            key={tender.id}
            to={`/tenders/${tender.id}`}
            className="card hover:border-blue-300 border-2 border-transparent transition-all"
          >
            <div className="flex justify-between items-start mb-3">
              <h3 className="text-xl font-bold text-gray-800 flex-1">{tender.title}</h3>
              <span className={`badge ${getStatusBadgeClass(tender.status)} ml-2`}>
                {tender.status}
              </span>
            </div>

            <p className="text-gray-600 mb-4 line-clamp-2">{tender.description}</p>

            <div className="space-y-2 mb-4">
              <div className="flex items-center text-sm text-gray-600">
                <Building className="h-4 w-4 mr-2 text-blue-600" />
                <span className="font-medium">{tender.governmentDepartment}</span>
              </div>
              
              <div className="flex items-center text-sm text-gray-600">
                <DollarSign className="h-4 w-4 mr-2 text-green-600" />
                <span className="font-medium">Estimated Value: {formatCurrency(tender.estimatedValue)}</span>
              </div>

              <div className="flex items-center text-sm text-gray-600">
                <MapPin className="h-4 w-4 mr-2 text-red-600" />
                <span>{tender.location}</span>
              </div>

              <div className="flex items-center text-sm text-gray-600">
                <Clock className="h-4 w-4 mr-2 text-orange-600" />
                <span>Deadline: {formatDate(tender.deadline)}</span>
              </div>
            </div>

            <div className="flex items-center justify-between pt-4 border-t border-gray-200">
              <span className="inline-block px-3 py-1 bg-blue-100 text-blue-800 text-sm font-semibold rounded-full">
                {tender.category}
              </span>
              <span className="text-sm text-blue-600 font-medium">View Details →</span>
            </div>
          </Link>
        ))}
      </div>

      {filteredTenders.length === 0 && (
        <div className="text-center py-12">
          <p className="text-gray-500 text-lg">No tenders found in this category.</p>
        </div>
      )}
    </div>
  );
};

export default Tenders;
