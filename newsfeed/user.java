package newsfeed;

import filemanager.FileUtils;

public class user {
    private String name,pass;

    FileUtils u_file = new FileUtils();

    public user()
    {

    }

    public void setName(String name)
    {
        this.name=name;
        System.out.println("n"+name);
    }

    public void setPass(String pass)
    {
        this.pass=pass;
                System.out.println("p"+pass);

    }

     public String getName()
    {
        return name;
    }

    public void update(String pass, String n_name, String n_pass, String n_email, String n_ph)
    {
        u_file.updateId(pass, n_name, n_pass, n_email, n_ph);
    }

    public String getPass()
    {
        return pass;
    }    
}
