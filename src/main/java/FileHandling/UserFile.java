package FileHandling;


import java.io.*;

public class UserFile {
    private static final String FILE_NAME = "D:\\Library_management\\data\\admin-user-info";

    synchronized public static boolean validateUser( String role,String username, String password) throws IOException {
        File file=new File(FILE_NAME);

        if(!file.exists())
        {
            throw  new FileNotFoundException();
        }
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts[0].equals(role) && parts[1].equals(username) && parts[2].equals(password
            )) {
                reader.close();
                return true;
            }
        }
        reader.close();

        return false;
    }
    synchronized public static void addUser(String role, String username, String password) throws IOException {
        File file = new File(FILE_NAME);


        if (!file.exists()) {
            throw new FileNotFoundException("File does not exist: " + FILE_NAME);
        }

        BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));

        writer.write(role + "," + username + "," + password);
        writer.newLine();
        writer.close();
    }
}
