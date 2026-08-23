import {
  Box,
  Divider,
  Drawer,
  List,
  ListItemButton,
  ListItemIcon,
  ListItemText,
  Typography,
} from "@mui/material";

import {
  Dashboard,
  People,
  MedicalServices,
  Event,
  LocalPharmacy,
  Inventory,
  Medication,
  LocalShipping,
  Assessment,
} from "@mui/icons-material";

import {
  useLocation,
  useNavigate,
} from "react-router-dom";

interface SidebarProps {
  mobileOpen: boolean;
  onMobileClose: () => void;
}

const drawerWidth = 260;

const Sidebar = ({
  mobileOpen,
  onMobileClose,
}: SidebarProps) => {
  const navigate = useNavigate();

  const location = useLocation();

  const menuItems = [
    {
      label: "Dashboard",
      path: "/dashboard",
      icon: <Dashboard />,
    },
    {
      label: "Patients",
      path: "/patients",
      icon: <People />,
    },
    {
      label: "Doctors",
      path: "/doctors",
      icon: <MedicalServices />,
    },
    {
      label: "Appointments",
      path: "/appointments",
      icon: <Event />,
    },
  ];

  const pharmacyItems = [
    {
      label: "Medicines",
      path: "/pharmacy/medicines",
      icon: <LocalPharmacy />,
    },
    {
      label: "Inventory",
      path: "/pharmacy/inventory",
      icon: <Inventory />,
    },
    {
      label: "Prescriptions",
      path: "/pharmacy/prescriptions",
      icon: <Medication />,
    },
    {
      label: "Dispensing",
      path: "/pharmacy/dispensing",
      icon: <LocalShipping />,
    },
  ];

  const bottomItems = [
    {
      label: "Reports",
      path: "/reports",
      icon: <Assessment />,
    },
  ];

  const handleNavigation = (path: string) => {
    navigate(path);

    onMobileClose();
  };

  const renderItem = (
    item: {
      label: string;
      path: string;
      icon: React.ReactNode;
    }
  ) => {
    const active =
      location.pathname === item.path ||
      location.pathname.startsWith(
        `${item.path}/`
      );

    return (
      <ListItemButton
        key={item.path}
        selected={active}
        onClick={() =>
          handleNavigation(item.path)
        }
        sx={{
          mx: 1,
          mb: 0.5,
          borderRadius: 2,

          minHeight: 48,

          "&.Mui-selected": {
            backgroundColor:
              "primary.main",

            color: "white",

            "& .MuiListItemIcon-root": {
              color: "white",
            },

            "&:hover": {
              backgroundColor:
                "primary.dark",
            },
          },

          "&:hover": {
            backgroundColor:
              "rgba(25,118,210,0.08)",
          },
        }}
      >
        <ListItemIcon
          sx={{
            minWidth: 42,

            color: active
              ? "white"
              : "text.secondary",
          }}
        >
          {item.icon}
        </ListItemIcon>

        <ListItemText
          primary={item.label}
        />
      </ListItemButton>
    );
  };

  const drawerContent = (
    <Box
      sx={{
        height: "100%",

        display: "flex",

        flexDirection: "column",

        overflowY: "auto",

        overflowX: "hidden",
      }}
    >
      {/* =====================================================
          LOGO
      ====================================================== */}

      <Box
        sx={{
          height: 72,

          minHeight: 72,

          display: "flex",

          alignItems: "center",

          px: 2.5,
        }}
      >
        <Box
          sx={{
            width: 42,
            height: 42,

            borderRadius: 2,

            backgroundColor:
              "primary.main",

            color: "white",

            display: "flex",

            alignItems: "center",

            justifyContent: "center",

            mr: 1.5,

            fontWeight: 800,

            fontSize: 20,
          }}
        >
          H
        </Box>

        <Box>
          <Typography
            variant="h6"
            sx={{
              fontWeight: 800,

              lineHeight: 1.1,
            }}
          >
            HMS
          </Typography>

          <Typography
            variant="caption"
            color="text.secondary"
          >
            Hospital Management
          </Typography>
        </Box>
      </Box>

      <Divider />

      {/* =====================================================
          MAIN MENU
      ====================================================== */}

      <Box
        sx={{
          px: 1,
          pt: 2,
        }}
      >
        <Typography
          variant="caption"
          color="text.secondary"
          sx={{
            px: 2,

            fontWeight: 700,

            textTransform: "uppercase",
          }}
        >
          Main
        </Typography>

        <List>
          {menuItems.map(renderItem)}
        </List>
      </Box>

      {/* =====================================================
          PHARMACY
      ====================================================== */}

      <Box
        sx={{
          px: 1,
        }}
      >
        <Typography
          variant="caption"
          color="text.secondary"
          sx={{
            px: 2,

            fontWeight: 700,

            textTransform: "uppercase",
          }}
        >
          Pharmacy
        </Typography>

        <List>
          {pharmacyItems.map(
            renderItem
          )}
        </List>
      </Box>

      {/* =====================================================
          MANAGEMENT
      ====================================================== */}

      <Box
        sx={{
          px: 1,
        }}
      >
        <Typography
          variant="caption"
          color="text.secondary"
          sx={{
            px: 2,

            fontWeight: 700,

            textTransform: "uppercase",
          }}
        >
          Management
        </Typography>

        <List>
          {bottomItems.map(
            renderItem
          )}
        </List>
      </Box>

      {/* Bottom spacing */}
      <Box sx={{ height: 24 }} />
    </Box>
  );

  return (
    <>
      {/* =====================================================
          DESKTOP SIDEBAR
      ====================================================== */}

      <Drawer
        variant="permanent"
        sx={{
          display: {
            xs: "none",
            md: "block",
          },

          width: drawerWidth,

          flexShrink: 0,

          "& .MuiDrawer-paper": {
            width: drawerWidth,

            boxSizing: "border-box",

            borderRight:
              "1px solid rgba(0,0,0,0.08)",

            backgroundColor: "white",

            height: "100vh",

            overflowX: "hidden",
          },
        }}
        open
      >
        {drawerContent}
      </Drawer>

      {/* =====================================================
          MOBILE SIDEBAR
      ====================================================== */}

      <Drawer
        variant="temporary"
        open={mobileOpen}
        onClose={onMobileClose}
        ModalProps={{
          keepMounted: true,
        }}
        sx={{
          display: {
            xs: "block",
            md: "none",
          },

          "& .MuiDrawer-paper": {
            width: drawerWidth,

            boxSizing: "border-box",

            backgroundColor: "white",
          },
        }}
      >
        {drawerContent}
      </Drawer>
    </>
  );
};

export default Sidebar;

export { drawerWidth };