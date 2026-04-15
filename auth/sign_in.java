package auth;

import filemanager.*;

public class sign_in extends FileUtils {
    private String name, pass;

    FileUtils u_file = new FileUtils();
    public boolean flag = false;

    public sign_in(String name, String pass) {

        flag = u_file.sign_in(name, pass);

    }

    public boolean authenticateId() {
        return flag;
    }

}
