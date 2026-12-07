import { apiClient } from './api';

export const askChatBot = async (question: string): Promise<string> => {
  try {
    // La gateway redirige /chat vers http://localhost:8083/chat
    const response = await apiClient.get('/chat', {
      params: {
        question: question
      }
    });
    return response.data;
  } catch (error) {
    console.error("Erreur Chatbot:", error);
    return "Désolé, je n'ai pas pu répondre à votre question.";
  }
};