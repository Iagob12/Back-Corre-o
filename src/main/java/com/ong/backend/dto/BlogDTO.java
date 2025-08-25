package com.ong.backend.dto;

import java.time.LocalDateTime;

import com.ong.backend.entities.Blog;

public class BlogDTO {
	private Long id;
	private Long idUsuario;
	private String titulo;
	private String descricao;
	private String imgUrl;
	private String bairro;
	private boolean anonima;
	private LocalDateTime dataPostagem;
	
	public BlogDTO() {
	}
	
	public BlogDTO(Long id, Long idUsuario, String titulo, String descricao, String imgUrl, String bairro, boolean anonima, LocalDateTime dataPostagem) {
		this.id = id;
		this.idUsuario = idUsuario;
		this.titulo = titulo;
		this.descricao = descricao;
		this.imgUrl = imgUrl;
		this.bairro = bairro;
		this.anonima = anonima;
		this.dataPostagem = dataPostagem;
	}

	public BlogDTO(Blog entity) {
		this.id = entity.getId();
		this.idUsuario = entity.getIdUsuario().getId();
		this.titulo = entity.getTitulo();
		this.descricao = entity.getDescricao();
		this.imgUrl = entity.getImgUrl();
		this.bairro = entity.getBairro();
		this.anonima = entity.isAnonima();
		this.dataPostagem = entity.getDataPostagem();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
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

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public boolean isAnonima() {
		return anonima;
	}

	public void setAnonima(boolean anonima) {
		this.anonima = anonima;
	}

	public LocalDateTime getDataPostagem() {
		return dataPostagem;
	}

	public void setDataPostagem(LocalDateTime dataPostagem) {
		this.dataPostagem = dataPostagem;
	}
	
	
}