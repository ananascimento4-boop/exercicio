package atividade;

public class Cliente {
	    private String nome;
	    private String nickname;
	    private String nivelVip;

	    public Cliente(String nome, String nickname, String nivelVip) {
	        this.nome = nome;
	        this.nickname = nickname;
	        this.nivelVip = nivelVip;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public String getNickname() {
	        return nickname;
	    }

	    public void setNickname(String nickname) {
	        this.nickname = nickname;
	    }

	    public String getNivelVip() {
	        return nivelVip;
	    }

	    public void setNivelVip(String nivelVip) {
	        this.nivelVip = nivelVip;
	    }
	}

