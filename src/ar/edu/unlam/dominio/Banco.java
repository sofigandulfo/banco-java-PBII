package ar.edu.unlam.dominio;

import java.util.HashMap;
import java.util.Map;

public class Banco {

	private String nombre;
	private Map<Integer, Cuenta> cuentas;

	public Banco(String nombre) {
		this.nombre = nombre;
		this.cuentas = new HashMap<>();
	}

	public void agregarCuenta(Cuenta cuenta) {
		Integer cbu = cuenta.getCbu();
		cuentas.put(cbu, cuenta);
	}
	
	public Cuenta buscarCuentaPorCbu(Integer cbu) {
		return cuentas.get(cbu);
	}
	

	public Boolean tranferencia(Integer cbuOrigen, Integer cbuDestino, Double monto) throws Exception {
		Boolean seTransfirio = false;
		
		Cuenta cuentaOrigen = buscarCuentaPorCbu(cbuOrigen);
		Cuenta cuentaDestino = buscarCuentaPorCbu(cbuDestino);
		
		if(cuentaOrigen == null || cuentaDestino == null) {
			throw new Exception("NumeroDeCuentaInexistenteException");
		}
		
		Boolean seExtracciono = false;
		if(cuentaOrigen instanceof IExtraible) {
			seExtracciono = ((IExtraible) cuentaOrigen).extraer(monto);
		}
		
		if(!seExtracciono) {
			throw new Exception("MontoInsuficienteException");
		}
		
		return seTransfirio;
	}

}
