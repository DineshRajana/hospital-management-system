import {
  createContext,
  useContext,
  useEffect,
  useState,
  type ReactNode,
} from "react";

import {
  login as loginApi,
  type LoginRequest,
} from "../services/authService";

interface AuthContextType {
  token: string | null;
  username: string | null;
  isAuthenticated: boolean;
  loading: boolean;
  login: (credentials: LoginRequest) => Promise<void>;
  logout: () => void;
}

const AuthContext = createContext<AuthContextType | undefined>(
  undefined
);

interface AuthProviderProps {
  children: ReactNode;
}

export const AuthProvider = ({
  children,
}: AuthProviderProps) => {
  const [token, setToken] = useState<string | null>(
    localStorage.getItem("hms_token")
  );

  const [username, setUsername] = useState<string | null>(
    localStorage.getItem("hms_username")
  );

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    setLoading(false);
  }, []);

  const login = async (credentials: LoginRequest) => {
    const response = await loginApi(credentials);

    localStorage.setItem("hms_token", response.token);
    localStorage.setItem("hms_username", response.username);

    setToken(response.token);
    setUsername(response.username);
  };

  const logout = () => {
    localStorage.removeItem("hms_token");
    localStorage.removeItem("hms_username");

    setToken(null);
    setUsername(null);
  };

  return (
    <AuthContext.Provider
      value={{
        token,
        username,
        isAuthenticated: Boolean(token),
        loading,
        login,
        logout,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => {
  const context = useContext(AuthContext);

  if (!context) {
    throw new Error(
      "useAuth must be used inside AuthProvider"
    );
  }

  return context;
};