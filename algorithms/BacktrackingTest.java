package algorithms;

import static org.junit.Assert.*;

import java.util.List;
import java.util.Set;

import org.junit.Test;

import graph.GrafoDirigido;

public class BacktrackingTest {

	@Test
	public void test() {
		int[][] matriz = { 
				{ 1, -1, 1, 1, 1, 1, -1 },
				{ -1, 1, 1, -1, 1, 1, -1 }, 
				{ 1, 1, 1, -1, 1, -1, 1 }, 
				{ 1, -1, 1, 1, -1, 1, 1 },
				{ -1, 1, 1, -1, -1, 1, 1 }, 
				{ 1, 1, 1, -1, -1, 1, -1 }

		};

		GrafoDirigido grafo = new GrafoDirigido(matriz);
		Backtracking backtracking = new Backtracking(grafo);
		List<Integer> mejorCamino = backtracking.resolver();
		System.out.println("Mejor camino con suma 0: " + mejorCamino);
		System.out.println("Cantidad de caminos generados: ");
	}

//	@Test
//	public void test2() {
//		int[][] matriz = {
//	              { 1, -1,-1, -1},     //0 1 2 3          [0, 1, 5, 6, 7, 11] = (1 , -1 , 1, 1, -1, -1 ) = 0													//	 [0, 4, 5, 6, 7, 11] = (1, -1, 1, 1, -1, -1 ) = 0      
//	              {-1, 1, 1, -1},	  //4 5 6 7 		  [0, 1, 2, 6, 10, 11] = (1, -1, -1, 1, 1, -1) = 0
//	              {1, 1, 1, -1}     //8 9 10 11  		  [0, 4, 5, 6, 7, 11] = (1, -1, 1, 1, -1, -1 ) = 0
//	              						
//	        };
//	        GrafoDirigido grafo = new GrafoDirigido(matriz);
//	        Backtracking fuerza = new Backtracking(grafo);
//	        List<Integer> mejorCamino = fuerza.resolver();
//	        System.out.println("Mejor camino con suma 0: " + mejorCamino);
//	        System.out.println("Cantidad de caminos generados: ");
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

}
