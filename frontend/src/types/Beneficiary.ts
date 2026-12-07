export interface Beneficiary {
  id: string;
  name: string;
  firstName: string;
  rib: string;
  type: 'PHYSICAL' | 'MORAL';
}