import { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { matchingAPI } from '../services/api';
import { ArrowLeft, Building, DollarSign, MapPin, Clock, Calendar, FileText, CheckCircle, Building2, Send, Upload } from 'lucide-react';
import Modal from '../components/Modal';

const TenderDetail = () => {
  const { id } = useParams();
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [showApplyModal, setShowApplyModal] = useState(false);
  const [applicationForm, setApplicationForm] = useState({
    companyName: '',
    contactPerson: '',
    email: '',
    phone: '',
    experience: '',
    proposal: ''
  });
  const [submitSuccess, setSubmitSuccess] = useState(false);

  useEffect(() => {
    fetchTenderDetails();
  }, [id]);

  const fetchTenderDetails = async () => {
    try {
      const response = await matchingAPI.getMatchingCompaniesForTender(id);
      setData(response.data);
      setLoading(false);
    } catch (error) {
      console.error('Error fetching tender details:', error);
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
      month: 'long',
      day: 'numeric',
    });
  };

  const handleApplicationSubmit = (e) => {
    e.preventDefault();
    // Simulate form submission
    console.log('Application submitted:', applicationForm);
    setSubmitSuccess(true);
    setTimeout(() => {
      setShowApplyModal(false);
      setSubmitSuccess(false);
      setApplicationForm({ companyName: '', contactPerson: '', email: '', phone: '', experience: '', proposal: '' });
    }, 2000);
  };

  const handleInputChange = (e) => {
    setApplicationForm({
      ...applicationForm,
      [e.target.name]: e.target.value
    });
  };

  if (loading) {
    return (
      <div className="flex justify-center items-center h-screen">
        <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
      </div>
    );
  }

  if (!data || !data.tender) {
    return (
      <div className="container mx-auto px-4 py-8">
        <div className="text-center">
          <p className="text-gray-500 text-lg">Tender not found</p>
          <Link to="/tenders" className="text-blue-600 hover:text-blue-700 mt-4 inline-block">
            ← Back to Tenders
          </Link>
        </div>
      </div>
    );
  }

  const { tender, matchingCompanies } = data;

  return (
    <div className="container mx-auto px-4 py-8">
      <Link to="/tenders" className="inline-flex items-center text-blue-600 hover:text-blue-700 mb-6">
        <ArrowLeft className="h-4 w-4 mr-2" />
        Back to Tenders
      </Link>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
        {/* Main Content */}
        <div className="lg:col-span-2">
          <div className="card">
            <div className="flex items-start justify-between mb-4">
              <h1 className="text-3xl font-bold text-gray-800">{tender.title}</h1>
              <span className="badge badge-success">{tender.status}</span>
            </div>

            <div className="flex items-center text-gray-600 mb-6">
              <Building className="h-5 w-5 mr-2" />
              <span className="font-medium">{tender.governmentDepartment}</span>
            </div>

            <div className="prose max-w-none mb-6">
              <h3 className="text-lg font-semibold text-gray-800 mb-2">Description</h3>
              <p className="text-gray-600">{tender.description}</p>
            </div>

            <div className="prose max-w-none mb-6">
              <h3 className="text-lg font-semibold text-gray-800 mb-2">Requirements</h3>
              <p className="text-gray-600">{tender.requirements}</p>
            </div>

            <div className="pt-6 border-t border-gray-200">
              <span className="inline-block px-4 py-2 bg-blue-100 text-blue-800 font-semibold rounded-full">
                {tender.category}
              </span>
            </div>
          </div>

          {/* Matching Companies */}
          <div className="mt-8">
            <h2 className="text-2xl font-bold text-gray-800 mb-4">
              Matching Companies ({matchingCompanies.length})
            </h2>
            
            {matchingCompanies.length > 0 ? (
              <div className="space-y-4">
                {matchingCompanies.map((match) => (
                  <Link
                    key={match.company.id}
                    to={`/companies/${match.company.id}`}
                    className="card hover:border-blue-300 border-2 border-transparent block"
                  >
                    <div className="flex items-start justify-between mb-3">
                      <div className="flex-1">
                        <div className="flex items-center justify-between mb-2">
                          <h3 className="text-xl font-bold text-gray-800">{match.company.name}</h3>
                          <div className="flex items-center gap-2">
                            <span className="text-2xl font-bold text-green-600">{match.matchPercentage}%</span>
                            <span className="text-sm text-gray-500">Match</span>
                          </div>
                        </div>
                        <p className="text-gray-600 mb-3 line-clamp-2">{match.company.description}</p>
                        
                        <div className="flex flex-wrap gap-4 text-sm text-gray-600 mb-3">
                          <div className="flex items-center">
                            <MapPin className="h-4 w-4 mr-1" />
                            {match.company.location}
                          </div>
                          <div className="flex items-center">
                            <Building2 className="h-4 w-4 mr-1" />
                            {match.company.employeeCount} employees
                          </div>
                          <div className="flex items-center">
                            <CheckCircle className="h-4 w-4 mr-1 text-green-600" />
                            {match.company.certifications.length} certifications
                          </div>
                        </div>

                        <div className="flex flex-wrap gap-2">
                          {match.company.categories.slice(0, 3).map((cat, idx) => (
                            <span key={idx} className="px-3 py-1 bg-blue-100 text-blue-700 text-xs font-medium rounded-full">
                              {cat}
                            </span>
                          ))}
                        </div>
                      </div>
                    </div>
                    
                    {/* Match Score Bar */}
                    <div className="mt-3 pt-3 border-t border-gray-200">
                      <div className="flex items-center justify-between text-xs text-gray-600 mb-1">
                        <span>Compatibility Score</span>
                        <span className="font-semibold">{match.similarityScore.toFixed(2)}</span>
                      </div>
                      <div className="w-full bg-gray-200 rounded-full h-2">
                        <div 
                          className="bg-gradient-to-r from-green-400 to-green-600 h-2 rounded-full transition-all duration-300"
                          style={{ width: `${match.matchPercentage}%` }}
                        ></div>
                      </div>
                    </div>
                  </Link>
                ))}
              </div>
            ) : (
              <div className="card text-center py-8">
                <p className="text-gray-500">No matching companies found for this tender category.</p>
              </div>
            )}
          </div>
        </div>

        {/* Sidebar */}
        <div className="lg:col-span-1">
          <div className="card sticky top-4">
            <h3 className="text-lg font-semibold text-gray-800 mb-4">Tender Information</h3>
            
            <div className="space-y-4">
              <div>
                <div className="flex items-center text-gray-600 mb-1">
                  <DollarSign className="h-5 w-5 mr-2 text-green-600" />
                  <span className="text-sm font-medium">Estimated Value</span>
                </div>
                <p className="text-2xl font-bold text-gray-800 ml-7">
                  {formatCurrency(tender.estimatedValue)}
                </p>
              </div>

              <div className="pt-4 border-t border-gray-200">
                <div className="flex items-center text-gray-600 mb-1">
                  <MapPin className="h-5 w-5 mr-2 text-red-600" />
                  <span className="text-sm font-medium">Location</span>
                </div>
                <p className="text-gray-800 ml-7">{tender.location}</p>
              </div>

              <div className="pt-4 border-t border-gray-200">
                <div className="flex items-center text-gray-600 mb-1">
                  <Calendar className="h-5 w-5 mr-2 text-blue-600" />
                  <span className="text-sm font-medium">Published Date</span>
                </div>
                <p className="text-gray-800 ml-7">{formatDate(tender.publishDate)}</p>
              </div>

              <div className="pt-4 border-t border-gray-200">
                <div className="flex items-center text-gray-600 mb-1">
                  <Clock className="h-5 w-5 mr-2 text-orange-600" />
                  <span className="text-sm font-medium">Deadline</span>
                </div>
                <p className="text-gray-800 ml-7 font-semibold">{formatDate(tender.deadline)}</p>
              </div>

              <div className="pt-4 border-t border-gray-200">
                <div className="flex items-center text-gray-600 mb-1">
                  <FileText className="h-5 w-5 mr-2 text-purple-600" />
                  <span className="text-sm font-medium">Category</span>
                </div>
                <p className="text-gray-800 ml-7">{tender.category}</p>
              </div>
            </div>

            <button 
              onClick={() => setShowApplyModal(true)}
              className="btn-primary w-full mt-6"
            >
              <FileText className="h-4 w-4 mr-2 inline" />
              Apply for Tender
            </button>
          </div>
        </div>
      </div>

      {/* Apply for Tender Modal */}
      <Modal
        isOpen={showApplyModal}
        onClose={() => setShowApplyModal(false)}
        title="Apply for Tender"
      >
        {submitSuccess ? (
          <div className="text-center py-8">
            <CheckCircle className="h-16 w-16 text-green-500 mx-auto mb-4" />
            <h3 className="text-xl font-semibold text-gray-800 mb-2">Application Submitted!</h3>
            <p className="text-gray-600">Your application has been sent successfully.</p>
          </div>
        ) : (
          <form onSubmit={handleApplicationSubmit}>
            <div className="space-y-4">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Company Name *
                </label>
                <input
                  type="text"
                  name="companyName"
                  value={applicationForm.companyName}
                  onChange={handleInputChange}
                  required
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                  placeholder="Your company name"
                />
              </div>

              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Contact Person *
                </label>
                <input
                  type="text"
                  name="contactPerson"
                  value={applicationForm.contactPerson}
                  onChange={handleInputChange}
                  required
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                  placeholder="Full name"
                />
              </div>

              <div className="grid grid-cols-2 gap-4">
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">
                    Email *
                  </label>
                  <input
                    type="email"
                    name="email"
                    value={applicationForm.email}
                    onChange={handleInputChange}
                    required
                    className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                    placeholder="email@company.com"
                  />
                </div>

                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">
                    Phone *
                  </label>
                  <input
                    type="tel"
                    name="phone"
                    value={applicationForm.phone}
                    onChange={handleInputChange}
                    required
                    className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                    placeholder="+91 XXXXX XXXXX"
                  />
                </div>
              </div>

              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Years of Experience *
                </label>
                <input
                  type="number"
                  name="experience"
                  value={applicationForm.experience}
                  onChange={handleInputChange}
                  required
                  min="0"
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                  placeholder="Years in this domain"
                />
              </div>

              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Proposal / Cover Letter *
                </label>
                <textarea
                  name="proposal"
                  value={applicationForm.proposal}
                  onChange={handleInputChange}
                  required
                  rows="4"
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent resize-none"
                  placeholder="Briefly describe your approach and why you're the best fit for this tender..."
                ></textarea>
              </div>

              <div className="bg-blue-50 p-3 rounded-lg">
                <p className="text-sm text-blue-800">
                  <strong>Tender:</strong> {tender.title}<br />
                  <strong>Department:</strong> {tender.governmentDepartment}<br />
                  <strong>Deadline:</strong> {formatDate(tender.deadline)}
                </p>
              </div>

              <div className="flex items-center gap-2 text-sm text-gray-600">
                <Upload className="h-4 w-4" />
                <span>Documents can be uploaded after initial submission</span>
              </div>

              <button
                type="submit"
                className="btn-primary w-full"
              >
                <Send className="h-4 w-4 mr-2 inline" />
                Submit Application
              </button>
            </div>
          </form>
        )}
      </Modal>
    </div>
  );
};

export default TenderDetail;
