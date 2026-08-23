import { Box, Toolbar } from "@mui/material";
import { useState, type ReactNode } from "react";

import Sidebar, {
  drawerWidth,
} from "../components/Sidebar";

import TopBar from "../components/TopBar";

interface MainLayoutProps {
  children: ReactNode;
}

const MainLayout = ({ children }: MainLayoutProps) => {
  const [mobileOpen, setMobileOpen] = useState(false);

  const handleMobileClose = () => {
    setMobileOpen(false);
  };

  const handleMobileOpen = () => {
    setMobileOpen(true);
  };

  return (
    <Box
      sx={{
        minHeight: "100vh",
        backgroundColor: "#f5f7fb",
        overflowX: "hidden",
      }}
    >
      {/* =====================================================
          SIDEBAR
      ====================================================== */}

      <Sidebar
        mobileOpen={mobileOpen}
        onMobileClose={handleMobileClose}
      />

      {/* =====================================================
          TOP BAR
      ====================================================== */}

      <TopBar onMenuClick={handleMobileOpen} />

      {/* =====================================================
          MAIN CONTENT
      ====================================================== */}

      <Box
        component="main"
        sx={{
          minHeight: "100vh",

          /*
           * Permanent desktop sidebar occupies 260px.
           * Mobile has no permanent sidebar.
           */
          ml: {
            xs: 0,
            md: `${drawerWidth}px`,
          },

          width: {
            xs: "100%",
            md: `calc(100% - ${drawerWidth}px)`,
          },

          transition: "margin-left 0.2s ease",

          overflowX: "hidden",
        }}
      >
        {/* Space for fixed TopBar */}
        <Toolbar
          sx={{
            minHeight: "72px !important",
          }}
        />

        {/* Page content */}
        <Box
          sx={{
            width: "100%",
            maxWidth: "100%",
            px: {
              xs: 2,
              sm: 3,
              md: 4,
              lg: 4,
            },
            py: {
              xs: 2,
              sm: 3,
              md: 4,
            },
          }}
        >
          {children}
        </Box>
      </Box>
    </Box>
  );
};

export default MainLayout;