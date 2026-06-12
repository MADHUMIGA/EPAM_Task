import { Link, useLocation } from 'react-router-dom';
import { useApp } from '../context/AppContext';

export default function Navbar() {
  const { cartCount } = useApp();
  const location = useLocation();

  const navLink = (to: string, label: string) => (
    <Link
      to={to}
      className={`px-3 py-2 rounded-md text-sm font-medium transition-colors ${
        location.pathname === to
          ? 'bg-blue-700 text-white'
          : 'text-blue-100 hover:bg-blue-600 hover:text-white'
      }`}
    >
      {label}
    </Link>
  );

  return (
    <nav className="bg-blue-800 shadow-lg">
      <div className="max-w-7xl mx-auto px-4">
        <div className="flex items-center justify-between h-16">
          <Link to="/" className="text-white text-xl font-bold tracking-wide">
            ShopEase
          </Link>
          <div className="flex items-center gap-1">
            {navLink('/', 'Home')}
            {navLink('/products', 'Products')}
            {navLink('/orders', 'Orders')}
            {navLink('/reports', 'Reports')}
            <Link
              to="/cart"
              className={`relative px-3 py-2 rounded-md text-sm font-medium transition-colors ${
                location.pathname === '/cart'
                  ? 'bg-blue-700 text-white'
                  : 'text-blue-100 hover:bg-blue-600 hover:text-white'
              }`}
            >
              Cart
              {cartCount > 0 && (
                <span className="absolute -top-1 -right-1 bg-red-500 text-white text-xs rounded-full w-5 h-5 flex items-center justify-center font-bold">
                  {cartCount > 9 ? '9+' : cartCount}
                </span>
              )}
            </Link>
          </div>
        </div>
      </div>
    </nav>
  );
}
