package Gababo;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class User implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private String id;
    private String password;
    private int win;
    private int lose;
    private int draw;
    private LocalDateTime lastLogin;
    
    public User(String id, String password){
    	this.id = id;
    	this.password = password;
    }
    public void addWin() { win++; }
    public void addLose() { lose++; }
    public void addDraw() { draw++; }
    
    public double getRanked() {
        int total = win + lose + draw;
        if (total == 0) return 0;
        return (double) win / total;
    }
}
