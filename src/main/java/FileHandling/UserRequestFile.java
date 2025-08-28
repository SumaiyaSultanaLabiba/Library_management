package FileHandling;

import java.io.*;
import java.util.ArrayList;
import java.util.List;



import process.UserRequest;

public class UserRequestFile {
    private static final String FILE_NAME = "D:\\Library_management\\data\\user_signup_request";

    synchronized public static void addRequest(UserRequest userRequest) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(userRequest.toFileString());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    synchronized public static List<UserRequest> getAllRequests() {
        List<UserRequest> userRequests = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    UserRequest userRequest = new UserRequest(parts[0], parts[1]);
                    userRequests.add(userRequest);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return userRequests;
    }


    synchronized public static void deleteRequest(String name, String password) {
        List<UserRequest> userRequests = getAllRequests();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (UserRequest request : userRequests) {
                if ((!request.getName().equals(name)) || (!request.getPassword().equals(password))) {
                    writer.write(request.toFileString());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    synchronized public static boolean checkUser(String username, String password) {
        List<UserRequest> userRequests = getAllRequests();
        for (UserRequest request : userRequests) {
         if (request.getName().equals(username) && request.getPassword().equals(password)) {return true;}
        }
        return false;
    }
}