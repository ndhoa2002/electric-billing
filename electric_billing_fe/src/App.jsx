import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import heroImg from './assets/hero.png'
import './App.css'
import Login from './components/login/Login'
import { BrowserRouter, Routes, Route } from 'react-router-dom'
import ElectricianPage from './components/electricianPage/ElectricianPage'
import ProtectedRoute from './components/security/ProtectedRoute'
import HistoryPage from './components/historyPage/HistoryPage'
import AddHistoryPage from './components/addHistoryPage/AddHistoryPage'
import ElectrictTiers from './components/electrictTiers/ElectrictTiers'
import AddElectricTierPage from './components/addElectrictTierPage/AddElectrictTierPage'

function App() {
  const [count, setCount] = useState(0)

  return (
    <>
      <BrowserRouter>
        <Routes>

          {/* login */}
          <Route path="/" element={<Login />} />

          {/* electrician */}
          <Route path="/electrician" element={
            <ProtectedRoute roleRequired="ROLE_ELECTRICIAN">
              <ElectricianPage />
            </ProtectedRoute>
          } />

          <Route
            path="/history/:userId"
            element={
              <ProtectedRoute roleRequired="ROLE_ELECTRICIAN">
                <HistoryPage mode="admin" />
              </ProtectedRoute>
            }
          />

          {/* electrict tiers */}
          <Route path="/electric-tiers" element={
            <ProtectedRoute roleRequired="ROLE_ELECTRICIAN">
              <ElectrictTiers />
            </ProtectedRoute>
          } />

          {/* add electric tier */}
          <Route path="/electric-tiers/add" element={
            <ProtectedRoute roleRequired="ROLE_ELECTRICIAN">
              <AddElectricTierPage />
            </ProtectedRoute>
          } />

          <Route
            path="/my-history"
            element={
              <ProtectedRoute roleRequired="ROLE_CUSTOMER">
                <HistoryPage mode="self" />
              </ProtectedRoute>
            }
          />
          <Route path="/history/:userId/add" element={<AddHistoryPage />} />

          <Route path="/unauthorized" element={<h2>403 - Không có quyền</h2>} />

        </Routes>
      </BrowserRouter>
    </>
  )
}

export default App
