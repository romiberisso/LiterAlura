package com.example.Literalura.service;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class consulta {
    public static String traduccion (String texto){
        String modelo = "gemini-2.5-flash";
        String prompt = "Traducir el siguiente texto al español";
        try (Client cliente = new Client()){
            GenerateContentResponse respuesta = cliente.models.generateContent(
                    modelo,
                    prompt,
                    null );

            if (respuesta.text()!= null && !respuesta.text().isEmpty()){
                return respuesta.text().trim();
            }
        } catch (Exception e){
            System.out.println("Error al llamar a Gemini: " + e.getMessage());
        }
        return texto + ("traduccion no disponible");

    }
}
