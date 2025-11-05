import { Link, useLocation } from 'react-router-dom';
import { FileText, Building2, GitMerge } from 'lucide-react';

const Navbar = () => {
  const location = useLocation();
  
  const isActive = (path) => location.pathname === path;
  
  return (
    <nav className="bg-white shadow-lg">
      <div className="container mx-auto px-4">
        <div className="flex justify-between items-center h-16">
          <Link to="/" className="flex items-center space-x-2">
            <GitMerge className="h-8 w-8 text-blue-600" />
            <span className="text-xl font-bold text-gray-800">Tender Aggregator</span>
          </Link>
          
          <div className="flex space-x-1">
            <Link
              to="/"
              className={`flex items-center space-x-2 px-4 py-2 rounded-lg transition-colors ${
                isActive('/') 
                  ? 'bg-blue-600 text-white' 
                  : 'text-gray-700 hover:bg-gray-100'
              }`}
            >
              <GitMerge className="h-5 w-5" />
              <span>Dashboard</span>
            </Link>
            
            <Link
              to="/tenders"
              className={`flex items-center space-x-2 px-4 py-2 rounded-lg transition-colors ${
                isActive('/tenders') 
                  ? 'bg-blue-600 text-white' 
                  : 'text-gray-700 hover:bg-gray-100'
              }`}
            >
              <FileText className="h-5 w-5" />
              <span>Tenders</span>
            </Link>
            
            <Link
              to="/companies"
              className={`flex items-center space-x-2 px-4 py-2 rounded-lg transition-colors ${
                isActive('/companies') 
                  ? 'bg-blue-600 text-white' 
                  : 'text-gray-700 hover:bg-gray-100'
              }`}
            >
              <Building2 className="h-5 w-5" />
              <span>Companies</span>
            </Link>
          </div>
        </div>
      </div>
    </nav>
  );
};

export default Navbar;
