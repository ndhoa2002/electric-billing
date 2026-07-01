import { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function AddElectricTierPage() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    fromKwH: "",
    toKwH: "",
    pricePerKwH: ""
  });

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const token = localStorage.getItem("token");

      const res = await fetch(
        "http://localhost:8080/api/electricity-tiers",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${token}`
          },
          body: JSON.stringify({
            fromKwH: Number(form.fromKwH),
            toKwH: Number(form.toKwH),
            pricePerKwH: Number(form.pricePerKwH)
          })
        }
      );

      if (!res.ok) {
        throw new Error();
      }

      alert("Thêm thành công");

      navigate("/electric-tiers");

    } catch (err) {
      alert("Thêm thất bại");
    }
  };

  return (
    <div className="min-h-screen bg-slate-100 flex justify-center items-center">

      <form
        onSubmit={handleSubmit}
        className="bg-white shadow-lg rounded-xl p-6 w-full max-w-md"
      >
        <h2 className="text-xl font-bold mb-5">
          Thêm bậc thang điện
        </h2>

        <div className="mb-4">
          <label>From Kwh</label>

          <input
            type="number"
            name="fromKwH"
            value={form.fromKwH}
            onChange={handleChange}
            className="w-full border rounded-lg p-2 mt-1"
            required
          />
        </div>

        <div className="mb-4">
          <label>To Kwh</label>

          <input
            type="number"
            name="toKwH"
            value={form.toKwH}
            onChange={handleChange}
            className="w-full border rounded-lg p-2 mt-1"
            required
          />
        </div>

        <div className="mb-4">
          <label>Price Per Kwh</label>

          <input
            type="number"
            name="pricePerKwH"
            value={form.pricePerKwH}
            onChange={handleChange}
            className="w-full border rounded-lg p-2 mt-1"
            required
          />
        </div>

        <button
          type="submit"
          className="w-full bg-blue-500 hover:bg-blue-600 text-white py-2 rounded-lg"
        >
          Lưu
        </button>
      </form>

    </div>
  );
}