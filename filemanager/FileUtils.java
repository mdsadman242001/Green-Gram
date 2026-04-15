package filemanager;

import java.lang.*;
import java.io.*;
import java.util.Random;

public class FileUtils {
    public static void sign_up(String username, String password, String email, String number) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("user.txt", true))) {
            writer.println(username + ":" + password + ":" + email + ":" + number);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static boolean sign_in(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 4 && parts[0].equals(username) && parts[1].equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static String getName(String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 4 && parts[1].equals(password)) {
                    return parts[0];
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return password;
    }

    public static String getEmail(String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 4 && parts[1].equals(password)) {

                    return parts[2];
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return password;
    }

    public static String getPh(String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 4 && parts[1].equals(password)) {
                    return parts[3];
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return password;
    }

    public static String getPass(String mail) {
        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 4 && parts[2].equals(mail)) {
                    return parts[1];
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return mail;
    }

    public static void getPost(String name) {
        try (BufferedReader reader = new BufferedReader(new FileReader("filemanager/post.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2 && parts[0].equals(name)) {
                    System.out.println(parts[1]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void updateId(String pass, String new_name, String new_pass, String new_email, String phon) {
        System.out.println("check: " + pass);

        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 4 && parts[1].equals(pass)) {
                    try (PrintWriter writer = new PrintWriter(new FileWriter("user.txt", true))) {

                        writer.println(new_name + ":" + new_pass + ":" + new_email + ":" + phon);
                        System.out.println("check: " + phon);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        int serial = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 4 && parts[1].equals(pass)) {
                    System.out.println(parts[1]);
                    break;
                }
                serial += 1;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        String filePath = "user.txt";
        int lineToDelete = serial;

        try {
            File inputFile = new File(filePath);
            File tempFile = new File("x.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String currentLine = "abcs";
            int lineNumber = 1;

            while ((currentLine = reader.readLine()) != null) {
                if (lineNumber != lineToDelete) {
                    writer.write(currentLine);
                    writer.newLine();
                }
                lineNumber++;
            }

            reader.close();
            writer.close();

            if (inputFile.delete() && tempFile.renameTo(inputFile)) {
                System.out.println("Line updated successfully.");
            } else {
                System.out.println("Line deletion failed.");
            }
        } catch (IOException e) {
            // System.out.println("An error occurred: " + e.getMessage());
        }
    }

    public static void showPost() {
        try (BufferedReader reader = new BufferedReader(new FileReader("filemanager/post.txt"))) {
            String line;
            int i = 1;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    System.out.println("Post no." + i);
                    i += 1;
                    System.out.println("Name: " + parts[0]);
                    System.out.println(parts[1] + "\n");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void writePost(String username, String post) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("filemanager/post.txt", true))) {
            writer.println(username + ":" + post);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteId(String pass) {
        int serial = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 4 && parts[1].equals(pass)) {
                    System.out.println(parts[1]);
                    break;
                }

                serial += 1;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        String filePath = "user.txt";
        int lineToDelete = serial;

        try {
            File inputFile = new File(filePath);
            File tempFile = new File("x.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String currentLine = "abcs";
            int lineNumber = 1;

            while ((currentLine = reader.readLine()) != null) {
                if (lineNumber != lineToDelete) {
                    writer.write(currentLine);
                    writer.newLine();
                }
                lineNumber++;
            }

            reader.close();
            writer.close();

            if (inputFile.delete() && tempFile.renameTo(inputFile)) {
                System.out.println("Line deleted successfully.");
            } else {
                System.out.println("Line deletion failed.");
            }
        } catch (IOException e) {
        }

    }

    public int getRandomNumber() {
        Random random = new Random();
        int n = random.nextInt(9999) + 1111;
        return n;

    }

}
