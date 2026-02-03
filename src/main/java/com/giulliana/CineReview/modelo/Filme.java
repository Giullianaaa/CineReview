package com.giulliana.CineReview.modelo;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
public class Filme {
	
	@Id
	private Long idAPI;
	
	private String titulo;
	private int ano;
	private String plot;
	private String poster;
	
	
	
	
	//Getters and Setters
	public Long getIdAPI() {
		return idAPI;
	}
	public void setIdAPI(Long idAPI) {
		this.idAPI = idAPI;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public int getAno() {
		return ano;
	}
	public void setAno(int ano) {
		this.ano = ano;
	}
	public String getPlot() {
		return plot;
	}
	public void setPlot(String plot) {
		this.plot = plot;
	}
	public String getPoster() {
		return poster;
	}
	public void setPoster(String poster) {
		this.poster = poster;
	}
	
	

}
