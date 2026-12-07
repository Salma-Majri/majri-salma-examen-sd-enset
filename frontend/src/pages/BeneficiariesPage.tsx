import React, { useEffect, useState } from 'react';
import { getBeneficiaries } from '../services/beneficiaryService';
import { Beneficiary } from '../types/Beneficiary';

const BeneficiariesPage: React.FC = () => {
  const [beneficiaries, setBeneficiaries] = useState<Beneficiary[]>([]);

  useEffect(() => {
    loadBeneficiaries();
  }, []);

  const loadBeneficiaries = async () => {
    try {
      const data = await getBeneficiaries();
      setBeneficiaries(data);
    } catch (error) {
      console.error("Erreur chargement bénéficiaires", error);
    }
  };

  return (
    <div className="p-4">
      <h1 className="text-2xl font-bold mb-4">Gestion des Bénéficiaires</h1>
      <ul>
        {beneficiaries.map((b) => (
          <li key={b.id} className="border p-2 mb-2 rounded">
            {b.firstName} {b.name} - {b.rib}
          </li>
        ))}
      </ul>
    </div>
  );
};

export default BeneficiariesPage;