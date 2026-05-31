package com.krakedev.Herencia;

public class Hijo extends Padre {
	
	private int juguetes;

	public Hijo(int defectos, int virtudes, int juguetes,String nombre) {
		super(defectos, virtudes,nombre);
		this.juguetes = juguetes;
		
	}

	public int getJuguetes() {
		return juguetes;
	}

	public void setJuguetes(int juguetes) {
		this.juguetes = juguetes;
	}

	@Override
	public String toString() {
		return "Juguetes :" +juguetes+","+"Defectos :" +getDefectos()+
				"Virtudes:"+getVirtudes()+ ","+"Total Ahorrado :"+getTotalAhorrado();
	
	
	}
	


}
