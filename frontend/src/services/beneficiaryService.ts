import { apiClient } from './api';
import { Beneficiary } from '../types/Beneficiary';

// Récupérer la liste (Query side)
export const getBeneficiaries = async (): Promise<Beneficiary[]> => {
  // La gateway redirige /queries/beneficiaires/** vers le service bénéficiaire
  const response = await apiClient.get('/queries/beneficiaires');
  return response.data;
};

// Créer un bénéficiaire (Command side)
export const createBeneficiary = async (data: Partial<Beneficiary>) => {
  // La gateway redirige /commands/beneficiaires/** vers le service bénéficiaire
  const response = await apiClient.post('/commands/beneficiaires', data);
  return response.data;
};