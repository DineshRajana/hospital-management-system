import {
  useEffect,
  useMemo,
  useState,
  type ChangeEvent,
} from "react";

import {
  Alert,
  Box,
  Button,
  Chip,
  CircularProgress,
  Paper,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TablePagination,
  TableRow,
  TextField,
  Typography,
} from "@mui/material";

import {
  Add,
  Block,
  CheckCircle,
  Edit,
  Refresh,
  Search,
  Warning,
} from "@mui/icons-material";

import {
  activateMedicine,
  deactivateMedicine,
  getMedicines,
  type Medicine,
} from "../services/medicineService";

const Medicines = () => {
  const [medicines, setMedicines] = useState<Medicine[]>([]);

  const [loading, setLoading] = useState(true);

  const [error, setError] = useState("");

  const [search, setSearch] = useState("");

  const [page, setPage] = useState(0);

  const [rowsPerPage, setRowsPerPage] = useState(10);

  const [processingId, setProcessingId] = useState<number | null>(
    null
  );

  // =========================================================
  // LOAD MEDICINES
  // =========================================================

  const loadMedicines = async () => {
    try {
      setLoading(true);
      setError("");

      const data = await getMedicines();

      setMedicines(data);
    } catch (err: any) {
      console.error("Failed to load medicines:", err);

      if (err?.response?.status === 401) {
        setError(
          "Your session has expired. Please login again."
        );
      } else {
        setError(
          "Unable to load medicines from pharmacy service."
        );
      }
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadMedicines();
  }, []);

  // =========================================================
  // SEARCH
  // =========================================================

  const filteredMedicines = useMemo(() => {
    const searchValue = search.trim().toLowerCase();

    if (!searchValue) {
      return medicines;
    }

    return medicines.filter((medicine) => {
      return (
        medicine.medicineCode
          .toLowerCase()
          .includes(searchValue) ||
        medicine.medicineName
          .toLowerCase()
          .includes(searchValue) ||
        medicine.genericName
          .toLowerCase()
          .includes(searchValue) ||
        medicine.category
          .toLowerCase()
          .includes(searchValue) ||
        medicine.manufacturer
          .toLowerCase()
          .includes(searchValue)
      );
    });
  }, [medicines, search]);

  // =========================================================
  // PAGINATION
  // =========================================================

  const paginatedMedicines = filteredMedicines.slice(
    page * rowsPerPage,
    page * rowsPerPage + rowsPerPage
  );

  // =========================================================
  // SUMMARY
  // =========================================================

  const lowStockCount = medicines.filter(
    (medicine) =>
      medicine.stockQuantity <= medicine.reorderLevel
  ).length;

  const activeCount = medicines.filter(
    (medicine) => medicine.active
  ).length;

  // =========================================================
  // STATUS CHANGE
  // =========================================================

  const handleStatusChange = async (
    medicine: Medicine
  ) => {
    try {
      setProcessingId(medicine.id);
      setError("");

      if (medicine.active) {
        await deactivateMedicine(medicine.id);
      } else {
        await activateMedicine(medicine.id);
      }

      await loadMedicines();
    } catch (err: any) {
      console.error(
        "Failed to update medicine status:",
        err
      );

      setError(
        "Unable to update medicine status."
      );
    } finally {
      setProcessingId(null);
    }
  };

  // =========================================================
  // SEARCH CHANGE
  // =========================================================

  const handleSearchChange = (
    event: ChangeEvent<HTMLInputElement>
  ) => {
    setSearch(event.target.value);
    setPage(0);
  };

  // =========================================================
  // PAGINATION CHANGE
  // =========================================================

  const handleChangePage = (
    _event: unknown,
    newPage: number
  ) => {
    setPage(newPage);
  };

  const handleChangeRowsPerPage = (
    event: ChangeEvent<
      HTMLTextAreaElement | HTMLInputElement
    >
  ) => {
    setRowsPerPage(
      parseInt(event.target.value, 10)
    );

    setPage(0);
  };

  // =========================================================
  // RENDER
  // =========================================================

  return (
    <Box>
      {/* =====================================================
          HEADER
      ====================================================== */}

      <Box
        sx={{
          display: "flex",
          flexDirection: {
            xs: "column",
            sm: "row",
          },
          justifyContent: "space-between",
          alignItems: {
            xs: "flex-start",
            sm: "center",
          },
          gap: 2,
          mb: 3,
        }}
      >
        <Box>
          <Typography
            variant="h4"
            sx={{
              fontWeight: 700,
            }}
          >
            Medicines
          </Typography>

          <Typography
            color="text.secondary"
            sx={{
              mt: 0.5,
            }}
          >
            Manage medicines and pharmacy stock
          </Typography>
        </Box>

        <Button
          variant="contained"
          startIcon={<Add />}
          sx={{
            borderRadius: 2,
          }}
        >
          Add Medicine
        </Button>
      </Box>

      {/* =====================================================
          SUMMARY CARDS
      ====================================================== */}

      <Box
        sx={{
          display: "grid",
          gridTemplateColumns: {
            xs: "1fr",
            sm: "repeat(3, 1fr)",
          },
          gap: 2,
          mb: 3,
        }}
      >
        {/* Total */}
        <Paper
          sx={{
            p: 2.5,
            borderRadius: 3,
          }}
        >
          <Typography
            color="text.secondary"
            variant="body2"
          >
            Total Medicines
          </Typography>

          <Typography
            variant="h4"
            sx={{
              fontWeight: 700,
              mt: 0.5,
            }}
          >
            {medicines.length}
          </Typography>
        </Paper>

        {/* Active */}
        <Paper
          sx={{
            p: 2.5,
            borderRadius: 3,
          }}
        >
          <Typography
            color="text.secondary"
            variant="body2"
          >
            Active Medicines
          </Typography>

          <Typography
            variant="h4"
            sx={{
              fontWeight: 700,
              mt: 0.5,
            }}
          >
            {activeCount}
          </Typography>
        </Paper>

        {/* Low Stock */}
        <Paper
          sx={{
            p: 2.5,
            borderRadius: 3,
          }}
        >
          <Box
            sx={{
              display: "flex",
              alignItems: "center",
              gap: 1,
            }}
          >
            <Warning color="warning" />

            <Typography
              color="text.secondary"
              variant="body2"
            >
              Low Stock
            </Typography>
          </Box>

          <Typography
            variant="h4"
            sx={{
              fontWeight: 700,
              mt: 0.5,
            }}
          >
            {lowStockCount}
          </Typography>
        </Paper>
      </Box>

      {/* =====================================================
          ERROR
      ====================================================== */}

      {error && (
        <Alert
          severity="error"
          sx={{
            mb: 3,
          }}
        >
          {error}
        </Alert>
      )}

      {/* =====================================================
          SEARCH
      ====================================================== */}

      <Paper
        sx={{
          p: 2,
          borderRadius: 3,
          mb: 2,
        }}
      >
        <Box
          sx={{
            display: "flex",
            gap: 2,
            alignItems: "center",
          }}
        >
          <TextField
            fullWidth
            size="small"
            placeholder="Search by medicine name, code, generic name, category..."
            value={search}
            onChange={handleSearchChange}
            slotProps={{
              input: {
                startAdornment: (
                  <Search
                    sx={{
                      mr: 1,
                      color: "text.secondary",
                    }}
                  />
                ),
              },
            }}
          />

          <Button
            variant="outlined"
            onClick={loadMedicines}
            disabled={loading}
            sx={{
              minWidth: 110,
              height: 40,
            }}
            startIcon={<Refresh />}
          >
            Refresh
          </Button>
        </Box>
      </Paper>

      {/* =====================================================
          TABLE
      ====================================================== */}

      <TableContainer
        component={Paper}
        sx={{
          borderRadius: 3,
        }}
      >
        {loading ? (
          <Box
            sx={{
              display: "flex",
              justifyContent: "center",
              alignItems: "center",
              minHeight: 300,
            }}
          >
            <CircularProgress />
          </Box>
        ) : (
          <>
            <Table>
              <TableHead>
                <TableRow>
                  <TableCell>
                    <strong>Code</strong>
                  </TableCell>

                  <TableCell>
                    <strong>Medicine</strong>
                  </TableCell>

                  <TableCell>
                    <strong>Generic Name</strong>
                  </TableCell>

                  <TableCell>
                    <strong>Category</strong>
                  </TableCell>

                  <TableCell>
                    <strong>Manufacturer</strong>
                  </TableCell>

                  <TableCell align="right">
                    <strong>Price</strong>
                  </TableCell>

                  <TableCell align="right">
                    <strong>Stock</strong>
                  </TableCell>

                  <TableCell>
                    <strong>Expiry</strong>
                  </TableCell>

                  <TableCell>
                    <strong>Status</strong>
                  </TableCell>

                  <TableCell align="center">
                    <strong>Actions</strong>
                  </TableCell>
                </TableRow>
              </TableHead>

              <TableBody>
                {paginatedMedicines.length === 0 ? (
                  <TableRow>
                    <TableCell
                      colSpan={10}
                      align="center"
                      sx={{
                        py: 6,
                      }}
                    >
                      <Typography
                        color="text.secondary"
                      >
                        No medicines found.
                      </Typography>
                    </TableCell>
                  </TableRow>
                ) : (
                  paginatedMedicines.map(
                    (medicine) => {
                      const lowStock =
                        medicine.stockQuantity <=
                        medicine.reorderLevel;

                      return (
                        <TableRow
                          key={medicine.id}
                          hover
                        >
                          {/* Code */}
                          <TableCell>
                            <Typography
                              sx={{
                                fontWeight: 600,
                              }}
                            >
                              {
                                medicine.medicineCode
                              }
                            </Typography>
                          </TableCell>

                          {/* Medicine */}
                          <TableCell>
                            <Typography>
                              {
                                medicine.medicineName
                              }
                            </Typography>
                          </TableCell>

                          {/* Generic */}
                          <TableCell>
                            {
                              medicine.genericName
                            }
                          </TableCell>

                          {/* Category */}
                          <TableCell>
                            <Chip
                              label={
                                medicine.category
                              }
                              size="small"
                              variant="outlined"
                            />
                          </TableCell>

                          {/* Manufacturer */}
                          <TableCell>
                            {
                              medicine.manufacturer
                            }
                          </TableCell>

                          {/* Price */}
                          <TableCell align="right">
                            ₹
                            {Number(
                              medicine.unitPrice
                            ).toFixed(2)}
                          </TableCell>

                          {/* Stock */}
                          <TableCell align="right">
                            <Box
                              sx={{
                                display: "flex",
                                alignItems:
                                  "center",
                                justifyContent:
                                  "flex-end",
                                gap: 0.5,
                              }}
                            >
                              <Typography
                                sx={{
                                  fontWeight:
                                    lowStock
                                      ? 700
                                      : 400,
                                }}
                              >
                                {
                                  medicine.stockQuantity
                                }
                              </Typography>

                              {lowStock && (
                                <Warning
                                  fontSize="small"
                                  color="warning"
                                />
                              )}
                            </Box>
                          </TableCell>

                          {/* Expiry */}
                          <TableCell>
                            {
                              medicine.expiryDate
                            }
                          </TableCell>

                          {/* Status */}
                          <TableCell>
                            <Chip
                              label={
                                medicine.active
                                  ? "Active"
                                  : "Inactive"
                              }
                              size="small"
                              color={
                                medicine.active
                                  ? "success"
                                  : "default"
                              }
                            />
                          </TableCell>

                          {/* Actions */}
                          <TableCell align="center">
                            <Box
                              sx={{
                                display: "flex",
                                justifyContent:
                                  "center",
                                gap: 0.5,
                              }}
                            >
                              <Button
                                size="small"
                                variant="outlined"
                                startIcon={
                                  <Edit />
                                }
                              >
                                Edit
                              </Button>

                              <Button
                                size="small"
                                variant="outlined"
                                color={
                                  medicine.active
                                    ? "error"
                                    : "success"
                                }
                                disabled={
                                  processingId ===
                                  medicine.id
                                }
                                onClick={() =>
                                  handleStatusChange(
                                    medicine
                                  )
                                }
                                startIcon={
                                  medicine.active ? (
                                    <Block />
                                  ) : (
                                    <CheckCircle />
                                  )
                                }
                              >
                                {medicine.active
                                  ? "Deactivate"
                                  : "Activate"}
                              </Button>
                            </Box>
                          </TableCell>
                        </TableRow>
                      );
                    }
                  )
                )}
              </TableBody>
            </Table>

            {/* Pagination */}
            <TablePagination
              component="div"
              count={filteredMedicines.length}
              page={page}
              onPageChange={handleChangePage}
              rowsPerPage={rowsPerPage}
              onRowsPerPageChange={
                handleChangeRowsPerPage
              }
              rowsPerPageOptions={[
                5,
                10,
                25,
                50,
              ]}
            />
          </>
        )}
      </TableContainer>
    </Box>
  );
};

export default Medicines;