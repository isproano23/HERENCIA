package com.krakedev.Herencia;

public class Padre {

	private int defectos;
	private int virtudes;
	private double totalAhorrado;
	private String nombre;

	public Padre(int defectos, int virtudes,String nombre) {
		this.defectos = defectos;
		this.virtudes = virtudes;
		this.nombre=nombre;
		
	}

	public int getDefectos() {
		return defectos;
	}

	public void setDefectos(int defectos) {
		this.defectos = defectos;
	}

	public int getVirtudes() {
		return virtudes;
	}

	public void setVirtudes(int virtudes) {
		this.virtudes = virtudes;
	}

	public double getTotalAhorrado() {
		return totalAhorrado;
	}

	public void setTotalAhorrado(double totalAhorrado) {
		this.totalAhorrado = totalAhorrado;
	}
	
	

	  public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	  @Override
	public String toString() {
		return "Nombre: " + nombre +"Defectos=" + defectos + ", virtudes=" + virtudes + ", totalAhorrado=" + totalAhorrado ;
	}

	  public void ahorrar(double monto) {
	        double ahorro = monto * 0.5; 
	        System.out.println("El hijo ahorra: " + ahorro);
	    }
}
