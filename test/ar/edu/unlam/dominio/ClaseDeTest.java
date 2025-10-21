package ar.edu.unlam.dominio;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class ClaseDeTest {

	
	@Test
	public void dadoQueExisteUnaCajaAhorroPuedoConsultarSualdoInicial() {
		
		Integer dni=1;
		String apellido="perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		Integer cbu= 112233;
		CajaAhorro ca = new CajaAhorro (cbu,cliente);
		
	
		Double valorEsperado=0.0;
		Double valorObtenido=ca.getSaldo();
		
		assertEquals(valorEsperado, valorObtenido);
		
	
	}
	
	@Test
	public void dadoQueExisteUnaCajaAhorroYRealizoUndepositode1000AlConsultarSualdoObtngounValorDe1000() {
		
		Integer dni=1;
		String apellido="perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		Integer cbu= 112233;
		CajaAhorro ca = new CajaAhorro (cbu,cliente);
		Double monto=1000.0;
		ca.depositar(monto);
	
		Double valorEsperado=1000.0;
		Double valorObtenido=ca.getSaldo();
		
		assertEquals(valorEsperado, valorObtenido);
		
	
	}

	@Test
	public void dadoQueExisteUnaCajaAhorroConSaldo1000AlExtraer400ObtngounSaaldode600() {
		
		Integer dni=1;
		String apellido="perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		Integer cbu= 112233;
		CajaAhorro ca = new CajaAhorro (cbu,cliente);
		Double monto=1000.0;
		ca.depositar(monto);
	
		monto=400.0;
		ca.extraer(monto);
		Double valorEsperado=600.0;
		Double valorObtenido=ca.getSaldo();
		
		assertEquals(valorEsperado, valorObtenido);
		
	
	}
	
	@Test
	public void dadoQueExisteUnaCajaAhorroConSaldo1000AlExtraer1400ONoMePermiteExtraer() {
		
		Integer dni=1;
		String apellido="perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		Integer cbu= 112233;
		CajaAhorro ca = new CajaAhorro (cbu,cliente);
		Double monto=1000.0;
		ca.depositar(monto);
	
		monto=1400.0;
		assertFalse(ca.extraer(monto));
		Double valorEsperado=1000.0;
		Double valorObtenido=ca.getSaldo();
		
		assertEquals(valorEsperado, valorObtenido);
		
	
	}
	@Test
	public void dadoQueExisteUnaCuentaCorrienteConSaldo1000YUnDescubiertoDe500AlExtraer1400ObtengounSaldodeMenos400() {
		
		Integer dni=1;
		String apellido="perez";
		Cliente cliente = new Cliente(dni,apellido);
		
		
		Integer cbu= 112233;
		Double limiteDescubierto=500.0;
		CuentaCorriente ca = new CuentaCorriente (cbu,cliente,limiteDescubierto);
		Double monto=1000.0;
		ca.depositar(monto);
	
		monto=1400.0;
		assertTrue(ca.extraer(monto));
		Double valorEsperado=-400.0;
		Double valorObtenido=ca.getSaldo();
		
		assertEquals(valorEsperado, valorObtenido);
		
	
	}
	
	
//	testQueVerificaUnaTranferenciaBancaraEntre2CuentasDeUnResultadoExitoso
//	testQueAlExtraerdeUnaCuentaOrigenInexistenteLanceUnaNumeroCuentaInexistente
//	testQueAlDepositardeUnaCuentaDestinoInexistenteLanceUnaCBUInexistente
//	testQueAlExtraerdeUnaCuentaOrigenExadaElLimiteDeLoPermitidoLanceUna MontoInsuficienteException
//	
//	Dados que existe un banco varios clientes y distintos tipos de cuentas (Cajas de ahorro (no se permite extraer un monto mayor al saldo ) y cuentaCorrientes  ( se permite extraer hasta el límite en descubierto) en ambos casos si se quieren extraer mas de lo permitido se lanza una exception MontoInsuficienteException.  Se debe desarrollar un sistema de transferencias entre cuentas para ello se necesita numeroCuentaOrigen, Cbu Destino y monto a transferir 
//	método Boolena tanferencia (Integer numeroCuentaOrigen, Integer  cbuDesino, Double montoATransferir) 
//	Realizar Los siguientes test
//
//	testQueVerificaUnaTranferenciaBancaraEntre2CuentasDeUnResultadoExitoso
//	testQueAlExtraerdeUnaCuentaOrigenInexistenteLanceUnaNumeroCuentaInexistente
//	testQueAlDepositardeUnaCuentaDestinoInexistenteLanceUnaCBUInexistente
//	testQueAlExtraerdeUnaCuentaOrigenExadaElLimiteDeLoPermitidoLanceUna MontoInsuficienteException
	
	@Test
	public void testQueVerificaUnaTranferenciaBancaraEntre2CuentasDeUnResultadoExitoso() throws Exception{
		Banco banco = new Banco("Banco Sofia");
		
		Cliente cliente1 = new Cliente(1, "Perez");
		Cliente cliente2 = new Cliente(2, "Gandulfo");
		
		CajaAhorro cuentaOrigen = new CajaAhorro(123, cliente1);
		CajaAhorro cuentaDestino = new CajaAhorro(456, cliente2);
		
		banco.agregarCuenta(cuentaOrigen);
		banco.agregarCuenta(cuentaDestino);
		
		cuentaOrigen.depositar(1000.0);
		
		Boolean seTransfirio = banco.tranferencia(123, 456, 400.0);
		
		assertTrue(seTransfirio);
		assertEquals(600.0, cuentaOrigen.getSaldo(), 0.01);
		assertEquals(400.0, cuentaDestino.getSaldo(), 0.01);
		
	}
	
	@Test
	public void testQueAlExtraerdeUnaCuentaOrigenInexistenteLanceUnaNumeroCuentaInexistente() {
		Banco banco = new Banco("Banco Sofia");
		Cliente cliente2 = new Cliente(2, "Gandulfo");
		CajaAhorro cuentaDestino = new CajaAhorro(456, cliente2);
		
		try {
			banco.tranferencia(123, 456, 400.0);
			
		} catch(Exception e){
			assertEquals("NumeroDeCuentaInexistenteException", e.getMessage());
		}
		
		
	}
	
	
	@Test
	public void testQueAlDepositardeUnaCuentaDestinoInexistenteLanceUnaCBUInexistente() {
		Banco banco = new Banco("Banco Sofia");
		Cliente cliente1 = new Cliente(1, "Perez");
		CajaAhorro cuentaOrigen = new CajaAhorro(123, cliente1);
		
		try {
			banco.tranferencia(123, 456, 400.0);
			
		} catch(Exception e){
			assertEquals("NumeroDeCuentaInexistenteException", e.getMessage());
		}
		
		
	}
	
	@Test
	public void testQueAlExtraerdeUnaCuentaOrigenExadaElLimiteDeLoPermitidoLanceUnaMontoInsuficienteException() {
		Banco banco = new Banco("Banco Sofia");
		
		Cliente cliente1 = new Cliente(1, "Perez");
		Cliente cliente2 = new Cliente(2, "Gandulfo");
		
		CajaAhorro cuentaOrigen = new CajaAhorro(123, cliente1);
		CajaAhorro cuentaDestino = new CajaAhorro(456, cliente2);
		
		banco.agregarCuenta(cuentaOrigen);
		banco.agregarCuenta(cuentaDestino);
		
		cuentaOrigen.depositar(100.0);
		
		Boolean seTransfirio = false;
		try {
			seTransfirio = banco.tranferencia(123, 456, 400.0);
		} catch (Exception e) {
			assertEquals("MontoInsuficienteException", e.getMessage());
		}
		
		assertFalse(seTransfirio);
	}
	
	
}

