import { FaApple, FaFacebook, FaGoogle } from "react-icons/fa";
import "./Login.css";
import { MdLockOutline, MdOutlineEmail } from "react-icons/md";
import { jwtDecode } from "jwt-decode";
import { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Login() {

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);
    const navigate = useNavigate();

    const handleLogin = async () => {
        try {
            setLoading(true);

            const res = await fetch("http://localhost:8080/api/auth/login", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    username,
                    password
                })
            });

            if (!res.ok) {
                throw new Error("Login failed");
            }

            const token = await res.text();

            localStorage.setItem("token", token);

            const decoded = jwtDecode(token);
            const role = decoded.role;

            localStorage.setItem("role", role);

            if (role === "ROLE_ELECTRICIAN") {
                navigate("/electrician");
            } else {
                navigate("/my-history");
            }

        } catch (error) {
            setError("Invalid username or password");
        } finally {
            setLoading(false);
        }
    };
    return (
        <div className="h-screen flex justify-center items-center bg-gradient-to-b from-[#cfe8f3] to-white">

            <div className="w-[350px] p-8 rounded-2xl bg-white/60 backdrop-blur-md shadow-lg text-center">

                <div className="text-2xl mb-2">↪</div>

                <h2 className="text-xl font-semibold my-4">
                    Sign in with email
                </h2>

                <p className="text-[13px] text-gray-500 mb-5">
                    Make a new doc to bring your words, data, and teams together. For free
                </p>

                {/* Email */}
                <div className="relative mb-3">
                    <MdOutlineEmail className="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400 text-lg" />
                    <input
                        type="email"
                        placeholder="Email"
                        className="w-full pl-9 pr-3 py-2 rounded-lg bg-gray-200 outline-none"
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                    />
                </div>

                {/* Password */}
                <div className="relative mb-3">
                    <MdLockOutline className="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400 text-lg" />
                    <input
                        type="password"
                        placeholder="Password"
                        className="w-full pl-9 pr-3 py-2 rounded-lg bg-gray-200 outline-none"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />
                </div>

                <div className="text-right text-xs mb-4 cursor-pointer">
                    Forgot password?
                </div>

                <button 
                    className="w-full py-3 rounded-lg bg-gradient-to-r from-black to-gray-800 text-white font-bold hover:opacity-90 transition cursor-pointer"
                    onClick={handleLogin}
                    disabled={loading}
                >
                    Login
                </button>

                <div className="my-4 text-xs text-gray-400">
                    Or sign in with
                </div>

                <div className="flex justify-between">
                    <button className="w-[30%] py-2 rounded-lg border bg-white">
                        <FaFacebook />
                    </button>
                    <button className="w-[30%] py-2 rounded-lg border bg-white">
                        <FaGoogle />
                    </button>
                    <button className="w-[30%] py-2 rounded-lg border bg-white">
                        <FaApple />
                    </button>
                </div>

            </div>
        </div>
    );
}