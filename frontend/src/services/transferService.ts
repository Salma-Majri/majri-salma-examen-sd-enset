import { apiClient } from './api';
import { Transfer } from '../types/Transfer';

export const getTransfers = async (): Promise<Transfer[]> => {
  const response = await apiClient.get('/queries/virements');
  return response.data;
};

export const createTransfer = async (data: any) => {
  const response = await apiClient.post('/commands/virements', data);
  return response.data;
};