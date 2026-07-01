import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

export default function ElectricianPage() {
  const [customers, setCustomers] = useState([]);
  const [error, setError] = useState("");

  const navigate = useNavigate();

  useEffect(() => {
    const fetchCustomers = async () => {
      try {
        const token = localStorage.getItem("token");

        const res = await fetch("http://localhost:8080/users", {
          headers: {
            Authorization: `Bearer ${token}`
          }
        });

        if (!res.ok) throw new Error();

        const data = await res.json();
        setCustomers(data);

      } catch (err) {
        setError("Không thể tải danh sách user");
      }
    };

    fetchCustomers();
  }, []);

  return (
    <div className="min-h-screen bg-gradient-to-b from-[#cfe8f3] to-white p-6">

      {/* Container */}
      <div className="max-w-2xl mx-auto">

        {/* Title */}
        <h2 className="text-2xl font-semibold mb-6 text-center">
          Customer List
        </h2>

        <div className="flex justify-end mb-4">
          <button
            onClick={() => navigate("/electric-tiers")}
            className="bg-blue-500 hover:bg-blue-600 text-white px-4 py-2 rounded-lg"
          >
            Quản lý bậc thang giá điện
          </button>
        </div>

        {/* Error */}
        {error && (
          <p className="text-red-500 text-center mb-4">{error}</p>
        )}

        {/* Card */}
        <div className="bg-white/70 backdrop-blur-md shadow-lg rounded-2xl p-4">

          {/* List */}
          <div className="flex flex-col gap-3">

            {customers.map((c, index) => (
              <div
                key={c.id || index}
                onClick={() =>
                  navigate(`/history/${c.id}`, {
                    state: { username: c.username }
                  })
                }
                className="p-4 rounded-xl bg-gray-100 hover:bg-gray-200 cursor-pointer transition flex justify-between items-center"
              >
                <span className="font-medium">{c.username}</span>

                {/* Icon arrow */}
                <span className="text-gray-400">→</span>
              </div>
            ))}

          </div>

        </div>

      </div>
    </div>
  );
}