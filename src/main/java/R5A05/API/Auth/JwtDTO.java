package R5A05.API.Auth;

public class JwtDTO {
    private String token;
    private String type;
    private String nomUser;


    public JwtDTO(String token, String type, String nomUser) {
        this.token = token;
        this.type = type;
        this.nomUser = nomUser;
    }
    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public String getNomUser() {
        return nomUser;
    }
    public void setNomUser(String nomUser) {
        this.nomUser = nomUser;
    }

    
}
