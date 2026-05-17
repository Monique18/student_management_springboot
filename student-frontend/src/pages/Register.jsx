import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import api from "../api/api";

function Register() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    name: "",
    email: "",
    password: "",
    role: "STUDENT",
  });

  const handleRegister = async (e) => {
    e.preventDefault();

    try {
      await api.post("/auth/register",form);
     

      //localStorage.setItem("token", res.data.access_token);
      //localStorage.setItem("user",JSON.stringify(res.data.user));
      alert("Account created successfully. Please login.");
      navigate("/login");
    } catch (error) {
      console.error(error);

       const message =
      error.response?.data?.message ||
      error.response?.data?.fields?.name ||
      error.response?.data?.fields?.email ||
      error.response?.data?.fields?.password ||
      error.response?.data?.fields?.role ||
      "Registration failed.";

    alert(message);

      //alert("Registration failed. Email may already exist.");
    }
  };

  return (
    <div className="auth-page">
      <form className="auth-card" onSubmit={handleRegister}>
        <h1>Create Account</h1>
        <p>Register as a student or admin.</p>

        <input
          type="text"
          placeholder="Full name"
          value={form.name}
          onChange={(e) =>
            setForm({
              ...form,
              name: e.target.value,
            })
          }
          required
        />

        <input
          type="email"
          placeholder="Email address"
          value={form.email}
          onChange={(e) =>
            setForm({
              ...form,
              email: e.target.value,
            })
          }
          required
        />

        <input
          type="password"
          placeholder="Password"
          value={form.password}
          onChange={(e) =>
            setForm({
              ...form,
              password: e.target.value,
            })
          }
          required
        />

        <select
          value={form.role}
          onChange={(e) =>
            setForm({
              ...form,
              role: e.target.value,
            })
          }
        >
          <option value="STUDENT">Student</option>
          <option value="ADMIN">Admin</option>
        </select>

        <button type="submit">Register</button>

        <p className="auth-switch">
          Already have an account? <Link to="/login">Login here</Link>
        </p>
      </form>
    </div>
  );
}

export default Register;