package algorithms;

import static org.junit.Assert.*;

import java.util.List;
import java.util.Set;

import org.junit.Test;

import graph.Assert;
import graph.GrafoDirigido;

public class fuerzaBrutaTest {

//	@Test
//	public void test() {
//		int[][] matriz = {
//	              { 1, -1,-1, -1},     //0 1 2 3          [0, 1, 5, 6, 7, 11] = (1 , -1 , 1, 1, -1, -1 ) = 0													//	 [0, 4, 5, 6, 7, 11] = (1, -1, 1, 1, -1, -1 ) = 0      
//	              {-1, 1, 1, -1},	  //4 5 6 7 		  [0, 1, 2, 6, 10, 11] = (1, -1, -1, 1, 1, -1) = 0
//	              {1, 1, 1, -1}     //8 9 10 11  		  [0, 4, 5, 6, 7, 11] = (1, -1, 1, 1, -1, -1 ) = 0
//	              						
//	        };
//	        GrafoDirigido grafo = new GrafoDirigido(matriz);
//	        FuerzaBruta fuerza = new FuerzaBruta(grafo);
//	        List<Integer> mejorCamino = fuerza.obtenerFuerzaBruta();
//	        System.out.println("Mejor camino con suma 0: " + mejorCamino);
//	        System.out.println("Cantidad de caminos generados: " + fuerza.cantidadGenerados);
//	    }
	
//	@Test
//	public void testCaminoFuerzaBrutaConSolucion() {
//	    int[][] matriz = {
//	        { -1, 0 },  //0 1
//	        {  1, 0 }   //2 3      [0, 1, 3] esos nodos dan resultado 0
//	    };
//
//	    GrafoDirigido grafo = GrafoDirigido.construirGrafoDesdeMatriz(matriz);
//	    FuerzaBruta fuerza = new FuerzaBruta(grafo);
//
//
//	    List<Integer> mejorCamino = fuerza.obtenerFuerzaBruta();
//
//	    System.out.println("Mejor camino con suma 0: " + mejorCamino);
//	    System.out.println("Cantidad de caminos generados: " + fuerza.cantidadGenerados);
//	
//	}
	
//	@Test
//	public void test2() {
//		int[][] matriz = { { 1, -1, 1, 1, 1, 1, -1 }, // 0 1 2 3 [0, 1, 5, 6, 7, 11] = (1 , -1 , 1, 1, -1, -1 ) = 0 // [0, 4, 5,
//												// // 6, 7, 11] = (1, -1, 1, 1, -1, -1 ) = 0
//				{ -1, 1, 1, -1, 1, 1, -1 }, // 4 5 6 7 [0, 1, 2, 6, 10, 11] = (1, -1, -1, 1, 1, -1) = 0
//				{ 1, 1, 1, -1, 1, -1, 1 },// 8 9 10 11 [0, 4, 5, 6, 7, 11] = (1, -1, 1, 1, -1, -1 ) = 0
//				{ 1, -1, 1, 1, -1, 1, 1},
//				{-1, 1, 1, -1, -1, 1, 1},
//				{1, 1, 1, -1, -1, 1, -1}
//
//		};
//		
//		GrafoDirigido grafo = new GrafoDirigido(matriz);
//		FuerzaBruta fuerza = new FuerzaBruta(grafo);
//		List<Integer> mejorCamino = fuerza.obtenerFuerzaBruta();
//		System.out.println("Mejor camino con suma 0: " + mejorCamino);
//		System.out.println("Cantidad de caminos generados: " + fuerza.cantidadGenerados);
//	}
//	
	
	
	
	@Test(expected = IllegalArgumentException.class)
	public void grafoVacio() {
		int[][] matriz = new int[0][0];	
		GrafoDirigido grafo = new GrafoDirigido(matriz);
		FuerzaBruta fuerza = new FuerzaBruta(grafo);
		List<Integer> mejorCamino = fuerza.obtenerFuerzaBruta();
	}
	
	@Test
	public void noExisteCamino() {
		int[][] matriz = {{ 1,1,1},
				          {1,1,1}};
		
		GrafoDirigido grafo = new GrafoDirigido(matriz);
		FuerzaBruta fuerza = new FuerzaBruta(grafo);
		List<Integer> mejorCamino = fuerza.obtenerFuerzaBruta();
		int ninguno = mejorCamino.size();
		assertEquals(0, ninguno);
	}
	
	
	@Test
	public void unicoCaminoValido() {
		int[][] matriz = {{ 1,-1,1},
				          {-1,-1,-1}};
		
		GrafoDirigido grafo = new GrafoDirigido(matriz);
		FuerzaBruta fuerza = new FuerzaBruta(grafo);
		List<Integer> mejorCamino = fuerza.obtenerFuerzaBruta();
		int[] esperado = {0,1,2,5};
		Assert.igualesConList(esperado, mejorCamino);
	}
	
	
	@Test
	public void totalDePasosPar() {
		int[][] matriz = {{1,-1,-1,1},
		          		 {1, 1,-1,-1},
						 {1,-1,1,-1}};
		GrafoDirigido grafo = new GrafoDirigido(matriz);
		FuerzaBruta fuerza = new FuerzaBruta(grafo);
		grafo.obtenerVecinos(3);
		List<Integer> mejorCamino = fuerza.obtenerFuerzaBruta();
		int totalDePasos = mejorCamino.size();
		Assert.esPar(totalDePasos);
		}
		
	@Test
	public void VecinosDerechaAbajo() {
		int[][] matriz = {{1,-1,-1,1},
		          		 {1, 1,-1,-1},
						 {1,-1,1,-1}};
		GrafoDirigido grafo = new GrafoDirigido(matriz);
		Set<Integer> vecinos = grafo.obtenerVecinos(2);
		int[] esperado = {3,6}; 
		Assert.iguales(esperado, vecinos);
		}
	

		
	}
	
	
	
	
	
