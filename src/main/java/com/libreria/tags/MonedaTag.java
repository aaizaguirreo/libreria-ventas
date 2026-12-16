package com.libreria.tags;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.SimpleTagSupport;

public class MonedaTag extends SimpleTagSupport {

    private Object valor;
    private String simbolo = "S/";

    public void setValor(Object valor) {
        this.valor = valor;
    }

    public void setSimbolo(String simbolo) {
        if (simbolo != null && !simbolo.trim().isEmpty()) {
            this.simbolo = simbolo.trim();
        }
    }

    @Override
    public void doTag() throws JspException, IOException {
        double monto = 0.0;
        if (valor instanceof BigDecimal) {
            monto = ((BigDecimal) valor).doubleValue();
        } else if (valor instanceof Number) {
            monto = ((Number) valor).doubleValue();
        } else if (valor instanceof String) {
            try {
                monto = Double.parseDouble(((String) valor).trim());
            } catch (NumberFormatException ignored) {
                monto = 0.0;
            }
        }

        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setDecimalSeparator('.');
        DecimalFormat df = new DecimalFormat("0.00", symbols);

        getJspContext().getOut().write(simbolo + " " + df.format(monto));
    }
}
