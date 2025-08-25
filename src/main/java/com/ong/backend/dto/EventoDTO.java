package com.ong.backend.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ong.backend.entities.Evento;

public class EventoDTO {
	
	private Long id;
	private String nome;
	private String descricao;
	private String imgUrl;
	private LocalDateTime data;
	private String local;
	
	public EventoDTO() {
	}
	
	public EventoDTO(Long id, String nome, String descricao, String imgUrl, LocalDateTime data, String local) {
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
		this.imgUrl = imgUrl;
		this.data = data;
		this.local = local;
	}

	public EventoDTO(Evento entity) {
		this.id = entity.getId();
		this.nome = entity.getNome();
		this.descricao = entity.getDescricao();
		this.imgUrl = entity.getImgUrl();
		this.data = entity.getData();
		this.local = entity.getLocal();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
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

	public LocalDateTime getData() {
		return data;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}

	public String getLocal() {
		return local;
	}

	public void setLocal(String local) {
		this.local = local;
	}

}