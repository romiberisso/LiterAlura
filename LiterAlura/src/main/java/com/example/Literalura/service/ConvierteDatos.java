package com.example.Literalura.service;

public interface ConvierteDatos {
    <T> T convertirDatos (String json, Class <T> clase);
}
