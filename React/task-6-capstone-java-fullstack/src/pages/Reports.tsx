import { useMemo, useState } from 'react';
import { useApp } from '../context/AppContext';
import { categories } from '../data/mockData';

export default function Reports() {
  const { products, orders } = useApp();
  const [search, setSearch] = useState('');
  const [selectedCategory, setSelectedCategory] = useState('All');

  const totalRevenue = orders.reduce((s, o) => s + o.total, 0);
  const deliveredOrders = orders.filter(o => o.status === 'delivered').length;
  const avgOrderValue = orders.length > 0 ? totalRevenue / orders.length : 0;

  const topSellingProducts = useMemo(() =>
    [...products].sort((a, b) => b.sold - a.sold).slice(0, 5),
    [products]
  );

  const salesByCategory = useMemo(() => {
    const map: Record<string, { revenue: number; units: number }> = {};
    orders.forEach(order => {
      order.items.forEach(item => {
        const cat = item.product.category;
        if (!map[cat]) map[cat] = { revenue: 0, units: 0 };
        map[cat].revenue += item.product.price * item.quantity;
        map[cat].units += item.quantity;
      });
    });
    return Object.entries(map).sort((a, b) => b[1].revenue - a[1].revenue);
  }, [orders]);

  const filteredProducts = useMemo(() => {
    return products.filter(p => {
      const matchSearch = p.name.toLowerCase().includes(search.toLowerCase());
      const matchCat = selectedCategory === 'All' || p.category === selectedCategory;
      return matchSearch && matchCat;
    });
  }, [products, search, selectedCategory]);

  const maxSold = topSellingProducts[0]?.sold || 1;

  return (
    <div className="max-w-7xl mx-auto px-4 py-8">
      <h1 className="text-2xl font-bold text-gray-800 mb-6">Sales Reports & Analytics</h1>

      {/* Summary Stats */}
      <div className="grid grid-cols-2 md:grid-cols-4 gap-4 mb-8">
        {[
          { label: 'Total Revenue', value: `$${totalRevenue.toFixed(2)}`, color: 'text-green-600' },
          { label: 'Total Orders', value: orders.length, color: 'text-blue-600' },
          { label: 'Delivered Orders', value: deliveredOrders, color: 'text-purple-600' },
          { label: 'Avg. Order Value', value: `$${avgOrderValue.toFixed(2)}`, color: 'text-orange-600' },
        ].map(stat => (
          <div key={stat.label} className="bg-white rounded-xl shadow p-5">
            <div className={`text-2xl font-bold ${stat.color}`}>{stat.value}</div>
            <div className="text-sm text-gray-500 mt-1">{stat.label}</div>
          </div>
        ))}
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6 mb-8">
        {/* Top Selling Products Chart */}
        <div className="bg-white rounded-xl shadow p-6">
          <h2 className="text-lg font-bold text-gray-800 mb-4">Top 5 Best-Selling Products</h2>
          <div className="space-y-3">
            {topSellingProducts.map((p, i) => (
              <div key={p.id}>
                <div className="flex justify-between text-sm mb-1">
                  <span className="font-medium text-gray-700 flex items-center gap-1">
                    <span className="text-xs text-gray-400 w-4">#{i + 1}</span> {p.name}
                  </span>
                  <span className="text-gray-500">{p.sold} sold</span>
                </div>
                <div className="w-full bg-gray-100 rounded-full h-2">
                  <div
                    className="bg-blue-500 h-2 rounded-full transition-all"
                    style={{ width: `${(p.sold / maxSold) * 100}%` }}
                  />
                </div>
              </div>
            ))}
          </div>
        </div>

        {/* Sales by Category */}
        <div className="bg-white rounded-xl shadow p-6">
          <h2 className="text-lg font-bold text-gray-800 mb-4">Revenue by Category</h2>
          {salesByCategory.length === 0 ? (
            <p className="text-gray-400 text-sm">No sales data yet.</p>
          ) : (
            <div className="space-y-3">
              {salesByCategory.map(([cat, data]) => (
                <div key={cat} className="flex items-center justify-between py-2 border-b border-gray-50 last:border-0">
                  <div>
                    <span className="font-medium text-gray-700">{cat}</span>
                    <span className="text-xs text-gray-400 ml-2">{data.units} units</span>
                  </div>
                  <span className="font-bold text-green-600">${data.revenue.toFixed(2)}</span>
                </div>
              ))}
            </div>
          )}
        </div>
      </div>

      {/* Order Status Summary */}
      <div className="bg-white rounded-xl shadow p-6 mb-8">
        <h2 className="text-lg font-bold text-gray-800 mb-4">Order Status Summary</h2>
        <div className="grid grid-cols-2 sm:grid-cols-5 gap-3">
          {(['pending', 'processing', 'shipped', 'delivered', 'cancelled'] as const).map(status => {
            const count = orders.filter(o => o.status === status).length;
            const colors: Record<string, string> = {
              pending: 'bg-yellow-50 text-yellow-700 border-yellow-200',
              processing: 'bg-blue-50 text-blue-700 border-blue-200',
              shipped: 'bg-purple-50 text-purple-700 border-purple-200',
              delivered: 'bg-green-50 text-green-700 border-green-200',
              cancelled: 'bg-red-50 text-red-700 border-red-200',
            };
            return (
              <div key={status} className={`border rounded-lg p-3 text-center capitalize ${colors[status]}`}>
                <div className="text-2xl font-bold">{count}</div>
                <div className="text-xs font-medium mt-1">{status}</div>
              </div>
            );
          })}
        </div>
      </div>

      {/* Product Search Table */}
      <div className="bg-white rounded-xl shadow p-6">
        <h2 className="text-lg font-bold text-gray-800 mb-4">Product Sales Overview</h2>
        <div className="flex gap-3 mb-4">
          <input
            type="text"
            placeholder="Search products..."
            value={search}
            onChange={e => setSearch(e.target.value)}
            className="border border-gray-300 rounded-lg px-3 py-2 text-sm flex-1 focus:outline-none focus:ring-2 focus:ring-blue-500"
          />
          <select
            value={selectedCategory}
            onChange={e => setSelectedCategory(e.target.value)}
            className="border border-gray-300 rounded-lg px-3 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-500"
          >
            <option value="All">All Categories</option>
            {categories.map(c => <option key={c} value={c}>{c}</option>)}
          </select>
        </div>
        <div className="overflow-x-auto">
          <table className="w-full text-sm">
            <thead className="bg-gray-50">
              <tr>
                {['Product', 'Category', 'Price', 'Stock', 'Units Sold', 'Revenue'].map(h => (
                  <th key={h} className="px-4 py-2 text-left text-xs font-semibold text-gray-500 uppercase">{h}</th>
                ))}
              </tr>
            </thead>
            <tbody className="divide-y divide-gray-100">
              {filteredProducts.map(p => (
                <tr key={p.id} className="hover:bg-gray-50">
                  <td className="px-4 py-2 font-medium text-gray-800">{p.name}</td>
                  <td className="px-4 py-2 text-gray-500">{p.category}</td>
                  <td className="px-4 py-2">${p.price.toFixed(2)}</td>
                  <td className="px-4 py-2">
                    <span className={p.stock < 10 ? 'text-red-600 font-semibold' : 'text-gray-700'}>{p.stock}</span>
                  </td>
                  <td className="px-4 py-2">{p.sold}</td>
                  <td className="px-4 py-2 font-bold text-green-600">${(p.price * p.sold).toFixed(2)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}
