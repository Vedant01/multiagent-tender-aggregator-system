import { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { matchingAPI } from '../services/api';
import { ArrowLeft, MapPin, Users, DollarSign, Award, Calendar, Mail, Globe, Building2, FileText, Clock, Building, Send, CheckCircle } from 'lucide-react';
import Modal from '../components/Modal';

const CompanyDetail = () => {
  const { id } = useParams();
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [showContactModal, setShowContactModal] = useState(false);
  const [contactForm, setContactForm] = useState({
    name: '',
    email: '',
    phone: '',
    message: ''
  });
  const [submitSuccess, setSubmitSuccess] = useState(false);

  useEffect(() => {
    fetchCompanyDetails();
  }, [id]);

  const fetchCompanyDetails = async () => {
    try {
      const response = await matchingAPI.getMatchingTendersForCompany(id);
      setData(response.data);
      setLoading(false);
    } catch (error) {
      console.error('Error fetching company details:', error);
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

  const handleContactSubmit = (e) => {
    e.preventDefault();
    // Simulate form submission
    console.log('Contact form submitted:', contactForm);
    setSubmitSuccess(true);
    setTimeout(() => {
      setShowContactModal(false);
      setSubmitSuccess(false);
      setContactForm({ name: '', email: '', phone: '', message: '' });
    }, 2000);
  };

  const handleInputChange = (e) => {
    setContactForm({
      ...contactForm,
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

  if (!data || !data.company) {
    return (
      <div className="container mx-auto px-4 py-8">
        <div className="text-center">
          <p className="text-gray-500 text-lg">Company not found</p>
          <Link to="/companies" className="text-blue-600 hover:text-blue-700 mt-4 inline-block">
            ← Back to Companies
          </Link>
        </div>
      </div>
    );
  }

  const { company, matchingTenders } = data;

  return (
    <div className="container mx-auto px-4 py-8">
      <Link to="/companies" className="inline-flex items-center text-blue-600 hover:text-blue-700 mb-6">
        <ArrowLeft className="h-4 w-4 mr-2" />
        Back to Companies
      </Link>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
        {/* Main Content */}
        <div className="lg:col-span-2">
          <div className="card">
            <div className="flex items-start mb-6">
              <div className="bg-blue-100 p-4 rounded-lg mr-4">
                <Building2 className="h-10 w-10 text-blue-600" />
              </div>
              <div>
                <h1 className="text-3xl font-bold text-gray-800 mb-1">{company.name}</h1>
                <p className="text-lg text-gray-600">{company.industry}</p>
              </div>
            </div>

            <div className="prose max-w-none mb-6">
              <h3 className="text-lg font-semibold text-gray-800 mb-2">About Company</h3>
              <p className="text-gray-600">{company.description}</p>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-4 mb-6">
              <div className="flex items-center text-gray-600">
                <MapPin className="h-5 w-5 mr-3 text-red-600" />
                <div>
                  <p className="text-sm text-gray-500">Location</p>
                  <p className="font-medium text-gray-800">{company.location}</p>
                </div>
              </div>

              <div className="flex items-center text-gray-600">
                <Users className="h-5 w-5 mr-3 text-purple-600" />
                <div>
                  <p className="text-sm text-gray-500">Employees</p>
                  <p className="font-medium text-gray-800">{company.employeeCount}</p>
                </div>
              </div>

              <div className="flex items-center text-gray-600">
                <DollarSign className="h-5 w-5 mr-3 text-green-600" />
                <div>
                  <p className="text-sm text-gray-500">Annual Revenue</p>
                  <p className="font-medium text-gray-800">{formatCurrency(company.annualRevenue)}</p>
                </div>
              </div>

              <div className="flex items-center text-gray-600">
                <Calendar className="h-5 w-5 mr-3 text-blue-600" />
                <div>
                  <p className="text-sm text-gray-500">Established</p>
                  <p className="font-medium text-gray-800">{company.yearEstablished}</p>
                </div>
              </div>

              <div className="flex items-center text-gray-600">
                <Mail className="h-5 w-5 mr-3 text-orange-600" />
                <div>
                  <p className="text-sm text-gray-500">Contact Email</p>
                  <p className="font-medium text-gray-800">{company.contactEmail}</p>
                </div>
              </div>

              <div className="flex items-center text-gray-600">
                <Globe className="h-5 w-5 mr-3 text-indigo-600" />
                <div>
                  <p className="text-sm text-gray-500">Website</p>
                  <p className="font-medium text-gray-800">{company.website}</p>
                </div>
              </div>
            </div>

            {/* Categories */}
            <div className="mb-6">
              <h3 className="text-lg font-semibold text-gray-800 mb-3">Categories</h3>
              <div className="flex flex-wrap gap-2">
                {company.categories.map((cat) => (
                  <span key={cat} className="badge bg-blue-100 text-blue-800">
                    {cat}
                  </span>
                ))}
              </div>
            </div>

            {/* Certifications */}
            {company.certifications && company.certifications.length > 0 && (
              <div>
                <h3 className="text-lg font-semibold text-gray-800 mb-3 flex items-center">
                  <Award className="h-5 w-5 mr-2 text-yellow-600" />
                  Certifications
                </h3>
                <div className="flex flex-wrap gap-2">
                  {company.certifications.map((cert) => (
                    <span key={cert} className="badge bg-yellow-100 text-yellow-800">
                      {cert}
                    </span>
                  ))}
                </div>
              </div>
            )}
          </div>

          {/* Matching Tenders */}
          <div className="mt-8">
            <h2 className="text-2xl font-bold text-gray-800 mb-4">
              Relevant Tenders ({matchingTenders.length})
            </h2>
            
            {matchingTenders.length > 0 ? (
              <div className="space-y-4">
                {matchingTenders.map((match) => (
                  <Link
                    key={match.tender.id}
                    to={`/tenders/${match.tender.id}`}
                    className="card hover:border-blue-300 border-2 border-transparent block"
                  >
                    <div className="flex justify-between items-start mb-3">
                      <div className="flex-1">
                        <div className="flex items-center justify-between mb-2">
                          <h3 className="text-xl font-bold text-gray-800">{match.tender.title}</h3>
                          <div className="flex items-center gap-2 ml-4">
                            <span className="text-2xl font-bold text-green-600">{match.matchPercentage}%</span>
                            <span className="text-sm text-gray-500">Match</span>
                          </div>
                        </div>
                        <div className="flex items-center gap-2 mb-3">
                          <span className="badge badge-success">{match.tender.status}</span>
                          <span className="px-3 py-1 bg-blue-100 text-blue-700 text-xs font-medium rounded-full">
                            {match.tender.category}
                          </span>
                        </div>
                      </div>
                    </div>
                    
                    <p className="text-gray-600 mb-4 line-clamp-2">{match.tender.description}</p>
                    
                    <div className="grid grid-cols-1 md:grid-cols-2 gap-3 mb-4">
                      <div className="flex items-start text-sm">
                        <Building className="h-4 w-4 mr-2 mt-0.5 text-blue-600 flex-shrink-0" />
                        <div>
                          <p className="text-gray-500 text-xs">Department</p>
                          <p className="text-gray-800 font-medium">{match.tender.governmentDepartment}</p>
                        </div>
                      </div>
                      <div className="flex items-start text-sm">
                        <DollarSign className="h-4 w-4 mr-2 mt-0.5 text-green-600 flex-shrink-0" />
                        <div>
                          <p className="text-gray-500 text-xs">Estimated Value</p>
                          <p className="text-gray-800 font-medium">{formatCurrency(match.tender.estimatedValue)}</p>
                        </div>
                      </div>
                      <div className="flex items-start text-sm">
                        <MapPin className="h-4 w-4 mr-2 mt-0.5 text-red-600 flex-shrink-0" />
                        <div>
                          <p className="text-gray-500 text-xs">Location</p>
                          <p className="text-gray-800 font-medium">{match.tender.location}</p>
                        </div>
                      </div>
                      <div className="flex items-start text-sm">
                        <Clock className="h-4 w-4 mr-2 mt-0.5 text-orange-600 flex-shrink-0" />
                        <div>
                          <p className="text-gray-500 text-xs">Deadline</p>
                          <p className="text-gray-800 font-medium">{formatDate(match.tender.deadline)}</p>
                        </div>
                      </div>
                    </div>

                    <div className="mb-3">
                      <p className="text-xs text-gray-500 mb-1">Requirements</p>
                      <p className="text-sm text-gray-700 line-clamp-2">{match.tender.requirements}</p>
                    </div>
                    
                    {/* Match Score Bar */}
                    <div className="mt-3 pt-3 border-t border-gray-200">
                      <div className="flex items-center justify-between text-xs text-gray-600 mb-1">
                        <span>Compatibility Score</span>
                        <span className="font-semibold">{match.similarityScore.toFixed(2)}</span>
                      </div>
                      <div className="w-full bg-gray-200 rounded-full h-2">
                        <div 
                          className="bg-gradient-to-r from-blue-400 to-blue-600 h-2 rounded-full transition-all duration-300"
                          style={{ width: `${match.matchPercentage}%` }}
                        ></div>
                      </div>
                    </div>
                  </Link>
                ))}
              </div>
            ) : (
              <div className="card text-center py-8">
                <p className="text-gray-500">No matching tenders found for this company's categories.</p>
              </div>
            )}
          </div>
        </div>

        {/* Sidebar */}
        <div className="lg:col-span-1">
          <div className="card sticky top-4">
            <h3 className="text-lg font-semibold text-gray-800 mb-4">Quick Stats</h3>
            
            <div className="space-y-4">
              <div className="bg-blue-50 p-4 rounded-lg">
                <p className="text-sm text-blue-600 font-medium mb-1">Experience</p>
                <p className="text-2xl font-bold text-blue-900">
                  {new Date().getFullYear() - company.yearEstablished} years
                </p>
              </div>

              <div className="bg-green-50 p-4 rounded-lg">
                <p className="text-sm text-green-600 font-medium mb-1">Certifications</p>
                <p className="text-2xl font-bold text-green-900">
                  {company.certifications.length}
                </p>
              </div>

              <div className="bg-purple-50 p-4 rounded-lg">
                <p className="text-sm text-purple-600 font-medium mb-1">Service Categories</p>
                <p className="text-2xl font-bold text-purple-900">
                  {company.categories.length}
                </p>
              </div>

              <div className="bg-orange-50 p-4 rounded-lg">
                <p className="text-sm text-orange-600 font-medium mb-1">Matching Tenders</p>
                <p className="text-2xl font-bold text-orange-900">
                  {matchingTenders.length}
                </p>
              </div>
            </div>

            <button 
              onClick={() => setShowContactModal(true)}
              className="btn-primary w-full mt-6"
            >
              <Mail className="h-4 w-4 mr-2 inline" />
              Contact Company
            </button>
          </div>
        </div>
      </div>

      {/* Contact Company Modal */}
      <Modal
        isOpen={showContactModal}
        onClose={() => setShowContactModal(false)}
        title="Contact Company"
      >
        {submitSuccess ? (
          <div className="text-center py-8">
            <CheckCircle className="h-16 w-16 text-green-500 mx-auto mb-4" />
            <h3 className="text-xl font-semibold text-gray-800 mb-2">Message Sent!</h3>
            <p className="text-gray-600">The company will contact you soon.</p>
          </div>
        ) : (
          <form onSubmit={handleContactSubmit}>
            <div className="space-y-4">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Your Name *
                </label>
                <input
                  type="text"
                  name="name"
                  value={contactForm.name}
                  onChange={handleInputChange}
                  required
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                  placeholder="Enter your name"
                />
              </div>

              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Email Address *
                </label>
                <input
                  type="email"
                  name="email"
                  value={contactForm.email}
                  onChange={handleInputChange}
                  required
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                  placeholder="your.email@example.com"
                />
              </div>

              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Phone Number
                </label>
                <input
                  type="tel"
                  name="phone"
                  value={contactForm.phone}
                  onChange={handleInputChange}
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                  placeholder="+91 XXXXX XXXXX"
                />
              </div>

              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  Message *
                </label>
                <textarea
                  name="message"
                  value={contactForm.message}
                  onChange={handleInputChange}
                  required
                  rows="4"
                  className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent resize-none"
                  placeholder="Tell us about your project requirements..."
                ></textarea>
              </div>

              <div className="bg-blue-50 p-3 rounded-lg">
                <p className="text-sm text-blue-800">
                  <strong>Company:</strong> {company.name}<br />
                  <strong>Email:</strong> {company.contactEmail}
                </p>
              </div>

              <button
                type="submit"
                className="btn-primary w-full"
              >
                <Send className="h-4 w-4 mr-2 inline" />
                Send Message
              </button>
            </div>
          </form>
        )}
      </Modal>
    </div>
  );
};

export default CompanyDetail;
