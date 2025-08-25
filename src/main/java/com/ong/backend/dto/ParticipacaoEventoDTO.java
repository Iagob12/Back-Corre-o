package com.ong.backend.dto;

import java.time.LocalDateTime;
import com.ong.backend.entities.ParticipacaoEvento;

public class ParticipacaoEventoDTO {

	private Long id;
	private Long idUsuario;
	private Long idEvento;
	private LocalDateTime data;
	
	public ParticipacaoEventoDTO() {
	}
	
	public ParticipacaoEventoDTO(Long id, Long idUsuario, Long idEvento, LocalDateTime data) {
		this.id = id;
		this.idUsuario = idUsuario;
		this.idEvento = idEvento;
		this.data = data;
	}

	public ParticipacaoEventoDTO(ParticipacaoEvento entity) {
		this.id = entity.getId();
		this.idUsuario = entity.getUsuario().getId();
		this.idEvento = entity.getEvento().getId();
		this.data = entity.getData();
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

	public Long getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Long idEvento) {
		this.idEvento = idEvento;
	}

	public LocalDateTime getData() {
		return data;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}

	
}
