package com.ong.backend.dto;

import com.ong.backend.entities.Curso;

public class CursoDTO {
	private Long id;
	private String titulo;
	private String descricao;
	private String imgUrl;
	private String local;
	private float valor;
	
	public CursoDTO() {
	}
	
	public CursoDTO(Long id, String titulo, String descricao, String imgUrl, String local, float valor) {
		this.id = id;
		this.titulo = titulo;
		this.descricao = descricao;
		this.imgUrl = imgUrl;
		this.local = local;
		this.valor = valor;
	}

	public CursoDTO(Curso entity) {
		this.id = entity.getId();
		this.titulo = entity.getTitulo();
		this.descricao = entity.getDescricao();
		this.imgUrl = entity.getImgUrl();
		this.local = entity.getLocal();
		this.valor = entity.getValor();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getImgUrl() {
		return imgUrl;
	}

	public void setImgUrl(String imgUrl) {
		this.imgUrl = imgUrl;
	}

	public String getLocal() {
		return local;
	}

	public void setLocal(String local) {
		this.local = local;
	}

	public float getValor() {
		return valor;
	}

	public void setValor(float valor) {
		this.valor = valor;
	}
	
	
}