package Gababo;

public class Validation {

	public static boolean email(String id) {
		return id.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
	}
	public static boolean password(String password) {
		return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*]).{8,12}$");
	}
}
