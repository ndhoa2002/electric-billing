import { useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import "./addHistory.css";

export default function AddHistoryPage() {
  const { userId } = useParams();
  const navigate = useNavigate();

  const [kwh, setKwh] = useState("");
  const [error, setError] = useState("");

  const handleSubmit = async () => {
    try {
      const token = localStorage.getItem("token");

      const res = await fetch(
        `http://localhost:8080/users/${userId}/history`,
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${token}`
          },
          body: JSON.stringify({
            kwh: Number(kwh)
          })
        }
      );

      if (!res.ok) throw new Error();

      navigate(`/history/${userId}`);

    } catch (err) {
      setError("Không thể thêm bill");
    }
  };

  return (
    <div className="page">
      <div className="form-card">

        <h2>Thêm bill</h2>

        <div className="input-group">
          <input
            type="number"
            placeholder="kWh"
            className="input"
            value={kwh}
            onChange={(e) => setKwh(e.target.value)}
          />
        </div>

        {error && <p className="error">{error}</p>}

        <button className="btn" onClick={handleSubmit}>
          Lưu
        </button>

      </div>
    </div>
  );
}