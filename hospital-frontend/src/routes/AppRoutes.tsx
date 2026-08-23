import {
  BrowserRouter,
  Navigate,
  Route,
  Routes,
} from "react-router-dom";

import Login from "../pages/Login";
import Dashboard from "../pages/Dashboard";
import Medicines from "../pages/Medicines";

import ProtectedRoute from "./ProtectedRoute";
import MainLayout from "../layouts/MainLayout";

const AppRoutes = () => {
  return (
    <BrowserRouter>
      <Routes>

        {/* =====================================================
            PUBLIC ROUTES
        ====================================================== */}

        <Route
          path="/login"
          element={<Login />}
        />


        {/* =====================================================
            PROTECTED ROUTES
        ====================================================== */}

        <Route element={<ProtectedRoute />}>

          {/* Dashboard */}
          <Route
            path="/dashboard"
            element={
              <MainLayout>
                <Dashboard />
              </MainLayout>
            }
          />

          {/* =================================================
              PHARMACY
          ================================================== */}

          {/* Medicines */}
          <Route
            path="/pharmacy/medicines"
            element={
              <MainLayout>
                <Medicines />
              </MainLayout>
            }
          />

          {/* Future Pharmacy pages */}

          {/* 
          <Route
            path="/pharmacy/inventory"
            element={
              <MainLayout>
                <Inventory />
              </MainLayout>
            }
          />

          <Route
            path="/pharmacy/prescriptions"
            element={
              <MainLayout>
                <Prescriptions />
              </MainLayout>
            }
          />

          <Route
            path="/pharmacy/dispensing"
            element={
              <MainLayout>
                <Dispensing />
              </MainLayout>
            }
          />
          */}


          {/* =================================================
              FUTURE HMS MODULES
          ================================================== */}

          {/* 
          <Route
            path="/patients"
            element={
              <MainLayout>
                <Patients />
              </MainLayout>
            }
          />

          <Route
            path="/doctors"
            element={
              <MainLayout>
                <Doctors />
              </MainLayout>
            }
          />

          <Route
            path="/appointments"
            element={
              <MainLayout>
                <Appointments />
              </MainLayout>
            }
          />

          <Route
            path="/reports"
            element={
              <MainLayout>
                <Reports />
              </MainLayout>
            }
          />
          */}

        </Route>


        {/* =====================================================
            DEFAULT ROUTE
        ====================================================== */}

        <Route
          path="/"
          element={
            <Navigate
              to="/dashboard"
              replace
            />
          }
        />


        {/* =====================================================
            UNKNOWN ROUTES
        ====================================================== */}

        <Route
          path="*"
          element={
            <Navigate
              to="/dashboard"
              replace
            />
          }
        />

      </Routes>
    </BrowserRouter>
  );
};

export default AppRoutes;