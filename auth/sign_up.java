package auth;

import filemanager.*;

import java.util.*;

public class sign_up extends FileUtils {

    FileUtils u_file = new FileUtils();

    public sign_up() {
    }

    public sign_up(String name, String pass, String email, String ph) {
        u_file.sign_up(name, pass, email, ph);
    }

}