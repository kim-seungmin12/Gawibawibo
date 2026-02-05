package Gababo;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
public class MemberInformation {

	public static void information(Map<String, User> users) {
		try {
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("C:\\Temp\\user.dat"));
			oos.writeObject(users);
			oos.close();
		}catch(Exception e) {
			System.out.println("저장 실패.");
		}
	}

	public static Map<String, User> load() {
        File f = new File("C:\\Temp\\user.dat");
        if (!f.exists()) {
        	return new HashMap<>();
        }

        try {
        	ObjectInputStream ois =new ObjectInputStream(new FileInputStream(f));
            return (Map<String, User>) ois.readObject();
        } catch (Exception e) {
            return new HashMap<>();
        }
	}
	
}
