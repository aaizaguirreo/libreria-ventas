package com.libreria.listener;

import java.util.concurrent.atomic.AtomicInteger;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SesionesListener implements HttpSessionListener {

	private static final String ATRIBUTO = "sesionesActivas";

	@Override
	public void sessionCreated(HttpSessionEvent se) {
		AtomicInteger contador = obtenerContador(se);
		contador.incrementAndGet();
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		AtomicInteger contador = obtenerContador(se);
		if (contador.get() > 0) {
			contador.decrementAndGet();
		}
	}

	private AtomicInteger obtenerContador(HttpSessionEvent se) {
		Object valor = se.getSession().getServletContext().getAttribute(ATRIBUTO);
		if (valor instanceof AtomicInteger) {
			return (AtomicInteger) valor;
		}

		AtomicInteger contador = new AtomicInteger(0);
		se.getSession().getServletContext().setAttribute(ATRIBUTO, contador);
		return contador;
	}
}