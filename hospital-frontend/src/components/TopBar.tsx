import {
  AppBar,
  Avatar,
  Badge,
  Box,
  IconButton,
  Menu,
  MenuItem,
  Toolbar,
  Tooltip,
  Typography,
} from "@mui/material";

import {
  Menu as MenuIcon,
  Notifications,
  AccountCircle,
  Logout,
} from "@mui/icons-material";

import { useState } from "react";
import { useNavigate } from "react-router-dom";

import { useAuth } from "../context/AuthContext";

import { drawerWidth } from "./Sidebar";

interface TopBarProps {
  onMenuClick: () => void;
}

const TopBar = ({ onMenuClick }: TopBarProps) => {
  const navigate = useNavigate();

  const { username, logout } = useAuth();

  const [anchorEl, setAnchorEl] =
    useState<null | HTMLElement>(null);

  const handleProfileClick = (
    event: React.MouseEvent<HTMLElement>
  ) => {
    setAnchorEl(event.currentTarget);
  };

  const handleClose = () => {
    setAnchorEl(null);
  };

  const handleLogout = () => {
    handleClose();

    logout();

    navigate("/login", {
      replace: true,
    });
  };

  const displayName = username || "User";

  const avatarLetter =
    displayName.charAt(0).toUpperCase();

  return (
    <AppBar
      position="fixed"
      color="inherit"
      elevation={0}
      sx={{
        /*
         * Desktop:
         * Start AFTER the sidebar.
         *
         * Mobile:
         * Use the complete screen width.
         */
        left: {
          xs: 0,
          md: `${drawerWidth}px`,
        },

        width: {
          xs: "100%",
          md: `calc(100% - ${drawerWidth}px)`,
        },

        backgroundColor: "white",

        borderBottom:
          "1px solid rgba(0,0,0,0.08)",

        /*
         * Keep the top bar above page content.
         */
        zIndex: (theme) =>
          theme.zIndex.drawer + 1,
      }}
    >
      <Toolbar
        sx={{
          minHeight: "72px !important",

          px: {
            xs: 2,
            sm: 3,
            md: 4,
          },
        }}
      >
        {/* =================================================
            MOBILE MENU
        ================================================== */}

        <IconButton
          onClick={onMenuClick}
          sx={{
            display: {
              xs: "inline-flex",
              md: "none",
            },

            mr: 1,
          }}
        >
          <MenuIcon />
        </IconButton>

        {/* =================================================
            PAGE TITLE
        ================================================== */}

        <Box
          sx={{
            flexGrow: 1,
            minWidth: 0,
          }}
        >
          <Typography
            variant="h6"
            sx={{
              fontWeight: 700,
              color: "text.primary",

              overflow: "hidden",
              textOverflow: "ellipsis",
              whiteSpace: "nowrap",
            }}
          >
            Hospital Management System
          </Typography>
        </Box>

        {/* =================================================
            NOTIFICATIONS
        ================================================== */}

        <Tooltip title="Notifications">
          <IconButton
            sx={{
              mr: {
                xs: 0.5,
                sm: 1,
              },
            }}
          >
            <Badge
              badgeContent={3}
              color="error"
            >
              <Notifications />
            </Badge>
          </IconButton>
        </Tooltip>

        {/* =================================================
            USER PROFILE
        ================================================== */}

        <Tooltip title="Account">
          <IconButton
            onClick={handleProfileClick}
            sx={{
              p: 0.5,
            }}
          >
            <Avatar
              sx={{
                width: 40,
                height: 40,
                backgroundColor:
                  "primary.main",
              }}
            >
              {avatarLetter}
            </Avatar>
          </IconButton>
        </Tooltip>

        {/* =================================================
            USER MENU
        ================================================== */}

        <Menu
          anchorEl={anchorEl}
          open={Boolean(anchorEl)}
          onClose={handleClose}
          anchorOrigin={{
            vertical: "bottom",
            horizontal: "right",
          }}
          transformOrigin={{
            vertical: "top",
            horizontal: "right",
          }}
        >
          <MenuItem disabled>
            <AccountCircle
              sx={{
                mr: 1,
              }}
            />

            {displayName}
          </MenuItem>

          <MenuItem onClick={handleLogout}>
            <Logout
              sx={{
                mr: 1,
              }}
            />

            Logout
          </MenuItem>
        </Menu>
      </Toolbar>
    </AppBar>
  );
};

export default TopBar;