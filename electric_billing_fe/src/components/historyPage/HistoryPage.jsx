import { useEffect, useState } from "react";
import { useLocation, useNavigate, useParams } from "react-router-dom";

export default function HistoryPage({ mode }) {
  const { userId } = useParams();
  const [histories, setHistories] = useState([]);
  const [error, setError] = useState("");
  const location = useLocation();
  const username = location.state?.username || "User #" + { userId };
  const isAdmin = mode === "admin";
  const url = isAdmin
    ? `http://localhost:8080/users/${userId}/history`
    : `http://localhost:8080/history`;

  const navigate = useNavigate();

  useEffect(() => {
    const fetchHistory = async () => {
      try {
        const token = localStorage.getItem("token");

        const res = await fetch(
          url,
          {
            headers: {
              Authorization: `Bearer ${token}`
            }
          }
        );

        if (!res.ok) throw new Error();

        const data = await res.json();
        setHistories(data);

      } catch (err) {
        setError("Không thể tải lịch sử điện");
      }
    };

    fetchHistory();
  }, [userId]);

  return (
    <div className="min-h-screen bg-gradient-to-b from-[#cfe8f3] to-white p-6">

      <div className="max-w-2xl mx-auto">

        {/* Header */}
        <div className="flex justify-between items-center mb-6">
          <h2 className="text-2xl font-semibold">
            {isAdmin ? "Lịch sử điện của " + username : "Lịch sử điện của bạn"}
          </h2>

          {isAdmin && (
            <button
              onClick={() => navigate(`/history/${userId}/add`)}
              className="px-4 py-2 rounded-lg bg-black text-white"
            >
              + Thêm bill
            </button>
          )}
        </div>

        {/* Error */}
        {error && (
          <p className="text-red-500 text-center mb-4">{error}</p>
        )}

        {/* Card */}
        <div className="bg-white/70 backdrop-blur-md shadow-lg rounded-2xl p-4">

          {histories.length === 0 ? (
            <p className="text-center text-gray-500">
              Chưa có dữ liệu
            </p>
          ) : (
            <div className="flex flex-col gap-3">

              {histories.map((h, index) => (
                <div
                  key={h.id || index}
                  className="p-4 rounded-xl bg-gray-100 hover:bg-gray-200 transition"
                >
                  <div className="flex justify-between mb-1">
                    <span className="font-medium">Tháng</span>
                    <span>{h.month}</span>
                  </div>

                  <div className="flex justify-between mb-1">
                    <span className="font-medium">Số điện</span>
                    <span>{h.kwH}</span>
                  </div>

                  <div className="flex justify-between">
                    <span className="font-medium">Tiền</span>
                    <span className="text-green-600 font-semibold">
                      {h.totalPrice.toLocaleString()} đ
                    </span>
                  </div>
                </div>
              ))}

            </div>
          )}

        </div>

      </div>
    </div>
  );
}