package com.krakedev.Herencia.Test;

import com.krakedev.Herencia.Hijo;
import com.krakedev.Herencia.Padre;

public class TestAhorro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Padre padre = new Padre(1, 2,"Isaac");
		padre.ahorrar(8.5);

		System.out.println(padre);
		
		
		Hijo hijo = new Hijo(1, 2, 4,"Isaac");
		hijo.ahorrar(8.5);
		System.out.println(hijo);
		

	}

}
