package com.gaston;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Conversor {

    private JsonObject tasas;

    public Conversor(String json) {

        JsonObject objeto = JsonParser.parseString(json).getAsJsonObject();
        tasas = objeto.getAsJsonObject("conversion_rates");
    }

    public double convertir(String origen, String destino, double cantidad) {

        double tasaOrigen = tasas.get(origen).getAsDouble();
        double tasaDestino = tasas.get(destino).getAsDouble();

        double valorEnUsd = cantidad / tasaOrigen;

        return valorEnUsd * tasaDestino;
    }
}
