package com.campuslands.tienda.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

/**
 * Utilidad para formatear valores monetarios con separador de miles por punto (ej. $ 3.500).
 */
public final class MonedaUtil {

    private static final DecimalFormat FORMATO_MONEDA;

    static {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols();
        simbolos.setGroupingSeparator('.');
        simbolos.setDecimalSeparator(',');
        FORMATO_MONEDA = new DecimalFormat("#,##0.##", simbolos);
    }

    private MonedaUtil() {
    }

    /**
     * Formatea un valor numérico como moneda local con prefijo "$ ".
     */
    public static String formatear(double valor) {
        return "$ " + FORMATO_MONEDA.format(valor);
    }
}
