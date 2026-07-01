import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

export default function ElectrictTiers() {
  const [prices, setPrices] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    fetchPrices();
  }, []);

  const fetchPrices = async () => {
    try {
      const token = localStorage.getItem("token");

      const res = await fetch(
        "http://localhost:8080/api/electricity-tiers",
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }
      );

      const data = await res.json();
      setPrices(data);
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="min-h-screen bg-slate-100 p-6">

      <div className="max-w-3xl mx-auto">

        <div className="flex justify-between items-center mb-6">
          <h2 className="text-2xl font-bold">
            Danh sách bậc thang điện
          </h2>

          <button
            onClick={() => navigate("/electric-tiers/add")}
            className="bg-green-500 hover:bg-green-600 text-white px-4 py-2 rounded-lg"
          >
            + Thêm bậc thang
          </button>
        </div>

        <div className="bg-white rounded-xl shadow p-4">

          <table className="w-full">
            <thead>
              <tr className="border-b">
                <th className="text-left p-2">From</th>
                <th className="text-left p-2">To</th>
                <th className="text-left p-2">Price</th>
              </tr>
            </thead>

            <tbody>
              {prices.map((item) => (
                <tr key={item.id} className="border-b">
                  <td className="p-2">{item.fromKwH}</td>
                  <td className="p-2">{item.toKwH}</td>
                  <td className="p-2">
                    {item.pricePerKwH.toLocaleString()}
                  </td>
                </tr>
              ))}
            </tbody>

          </table>

        </div>

      </div>

    </div>
  );
}