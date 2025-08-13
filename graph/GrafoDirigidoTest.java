package graph;

import static org.junit.Assert.*;

import org.junit.Test;

public class GrafoDirigidoTest {
//	@Test(expected = IllegalArgumentException.class)
//	public void primerVerticeNegativoTest() {
//		GrafoDirigido graph = new GrafoDirigido(3);
//		graph.agregarArco(-1, 2, 10);
//	}
//
//	@Test(expected = IllegalArgumentException.class)
//	public void primerVerticeExcedidoTest() {
//		GrafoDirigido graph = new GrafoDirigido(3);
//		graph.agregarArco(3, 2, 10);
//	}
//
//	@Test(expected = IllegalArgumentException.class)
//	public void segundoVerticeNegativoTest() {
//		GrafoDirigido graph = new GrafoDirigido(5);
//		graph.agregarArco(2, -1, 10);
//	}
//
//	@Test(expected = IllegalArgumentException.class)
//	public void segundoVerticeExcedidoTest() {
//		GrafoDirigido graph = new GrafoDirigido(5);
//		graph.agregarArco(2, 5, 10);
//	}
//
//	@Test(expected = IllegalArgumentException.class)
//	public void agregarLoopTest() {
//		GrafoDirigido graph = new GrafoDirigido(5);
//		graph.agregarArco(2, 2, 10);
//	}
//
//	@Test
//	public void agregarExistenteTest() {
//		GrafoDirigido graph = new GrafoDirigido(5);
//		graph.agregarArco(2, 3, 10);
//		assertTrue(graph.existeArco(2, 3));
//	}
//
//	@Test
//	public void aristaOpuestaTest() {
//		GrafoDirigido graph = new GrafoDirigido(5);
//		graph.agregarArco(2, 3, 10);
//		assertFalse(graph.existeArco(3, 2));
//	}
//
//	@Test
//	public void aristaInexistenteTest() {
//		GrafoDirigido graph = new GrafoDirigido(5);
//		graph.agregarArco(2, 3, 10);
//		assertFalse(graph.existeArco(2, 4));
//	}
//
//	@Test
//	public void deleteArcTest() {
//		GrafoDirigido graph = new GrafoDirigido(5);
//		graph.eliminarArco(1, 3);
//		assertFalse(graph.existeArco(1, 3));
//	}
//
//	@Test
//	public void vecinosTest() {
//		GrafoDirigido graph = new GrafoDirigido(5);
//		graph.agregarArco(1, 3, 10);
//		graph.agregarArco(1, 2, 10);
//		int[] c = { 2, 3 };
//		Assert.iguales(c, graph.obtenerVecinos(1));
//	}
//
////	@Test
////	public void agregarVerticeTest() {
////		DirectedGraph graph = new DirectedGraph(1);
////		graph.agregarVertice(1);
////		assertEquals(2, graph.tamanio());
////	}
//
////	@Test
////	public void agregarDosVerticesTest() {
////		DirectedGraph graph = new DirectedGraph(1);
////		graph.agregarVertice(2);
////		assertEquals(3, graph.tamanio());
////
////	}
//
////	@Test
////	public void agregarVerticeConAristasTest() {
////		DirectedGraph graph = creargraphConAristas();
////		graph.agregarVertice(2);
////		int[] esperado = { 1, 2 };
////		Assert.iguales(esperado, graph.vecinos(0));
////	}
////	
////	@Test
////	public void eliminarVertice() {
////		DirectedGraph graph = creargraphConAristas();
////		graph.eliminarVertice(3);
////		int[] esperado = { 1, 2 };
////		Assert.iguales(esperado, graph.vecinos(0));
////	}
//
//	private GrafoDirigido creargraphConAristas() {
//		GrafoDirigido graph = new GrafoDirigido(5);
//		graph.agregarArco(0, 1, 10);
//		graph.agregarArco(1, 2, 5);
//		graph.agregarArco(0, 2, 10);
//		return graph;
//	}
}
