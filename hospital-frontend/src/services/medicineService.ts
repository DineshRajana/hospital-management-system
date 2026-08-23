import api from "./api";

export interface Medicine {
  id: number;
  medicineCode: string;
  medicineName: string;
  genericName: string;
  manufacturer: string;
  category: string;
  unitPrice: number;
  stockQuantity: number;
  reorderLevel: number;
  expiryDate: string;
  active: boolean;
}

export interface MedicineRequest {
  medicineCode: string;
  medicineName: string;
  genericName: string;
  manufacturer: string;
  category: string;
  unitPrice: number;
  stockQuantity: number;
  reorderLevel: number;
  expiryDate: string;
  active: boolean;
}

export const getMedicines = async (): Promise<Medicine[]> => {
  const response = await api.get<Medicine[]>("/api/medicines");

  return response.data;
};

export const getActiveMedicines = async (): Promise<Medicine[]> => {
  const response = await api.get<Medicine[]>(
    "/api/medicines/active"
  );

  return response.data;
};

export const searchMedicines = async (
  name: string
): Promise<Medicine[]> => {
  const response = await api.get<Medicine[]>(
    "/api/medicines/search",
    {
      params: {
        name,
      },
    }
  );

  return response.data;
};

export const getLowStockMedicines =
  async (): Promise<Medicine[]> => {
    const response = await api.get<Medicine[]>(
      "/api/medicines/low-stock"
    );

    return response.data;
  };

export const getMedicineById = async (
  id: number
): Promise<Medicine> => {
  const response = await api.get<Medicine>(
    `/api/medicines/${id}`
  );

  return response.data;
};

export const createMedicine = async (
  medicine: MedicineRequest
): Promise<Medicine> => {
  const response = await api.post<Medicine>(
    "/api/medicines",
    medicine
  );

  return response.data;
};

export const updateMedicine = async (
  id: number,
  medicine: MedicineRequest
): Promise<Medicine> => {
  const response = await api.put<Medicine>(
    `/api/medicines/${id}`,
    medicine
  );

  return response.data;
};

export const activateMedicine = async (
  id: number
): Promise<void> => {
  await api.patch(
    `/api/medicines/${id}/activate`
  );
};

export const deactivateMedicine = async (
  id: number
): Promise<void> => {
  await api.patch(
    `/api/medicines/${id}/deactivate`
  );
};