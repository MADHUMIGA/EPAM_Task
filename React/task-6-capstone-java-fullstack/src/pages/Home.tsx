import { Link } from 'react-router-dom';
import { useApp } from '../context/AppContext';
import ProductCard from '../components/ProductCard';

export default function Home() {
  const { products, orders } = useApp();
  const topProducts = [...products].sort((a, b) => b.sold - a.sold).slice(0, 4);

  const stats = [
    { label: 'Total Products', value: products.length },
    { label: 'Total Orders', value: orders.length },
    { label: 'Revenue', value: `$${orders.reduce((s, o) => s + o.total, 0).toFixed(0)}` },
    { label: 'Delivered', value: orders.filter(o => o.status === 'delivered').length },
  ];

  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      <div className="text-center mb-10">
        <h1 className="text-4xl font-bold text-gray-900">Welcome to ShopEase</h1>
        <p className="mt-3 text-lg text-gray-600">Your one-stop shop for everything you need</p>
        <Link
          to="/products"
          className="mt-5 inline-block bg-blue-600 text-white px-8 py-3 rounded-full font-semibold hover:bg-blue-700 transition-colors"
        >
          Shop Now
        </Link>
      </div>

      <div className="grid grid-cols-2 md:grid-cols-4 gap-4 mb-12">
        {stats.map(stat => (
          <div key={stat.label} className="bg-white rounded-xl shadow p-5 text-center">
            <div className="text-3xl font-bold text-blue-600">{stat.value}</div>
            <div className="text-sm text-gray-500 mt-1">{stat.label}</div>
          </div>
        ))}
      </div>

      <div>
        <div className="flex items-center justify-between mb-6">
          <h2 className="text-2xl font-bold text-gray-800">Top Selling Products</h2>
          <Link to="/products" className="text-blue-600 hover:underline text-sm font-medium">
            View All
          </Link>
        </div>
        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
          {topProducts.map(product => (
            <ProductCard key={product.id} product={product} />
          ))}
        </div>
      </div>
    </div>
  );
}
