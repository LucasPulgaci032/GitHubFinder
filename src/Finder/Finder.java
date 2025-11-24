package Finder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;

import com.google.gson.GsonBuilder;

public class Finder {
    public static void main(String[] args) throws IOException, InterruptedException{
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira o nome do usuário que deseja encontrar:");
        String user = sc.nextLine();
        String userQuery = user.replace(" ","+");
        String address = String.format("https://api.github.com/search/users?q=%s" , userQuery);
        try {

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(address))
                    .build();
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();
          Gson gson = new GsonBuilder()
                  .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                  .create();
          MyUserNameGitHub userInfo = gson.fromJson(json, MyUserNameGitHub.class);
          if(userInfo.items() == null || userInfo.items().isEmpty()){
                throw new UserNotFoundException("Usuário não encontrado!");
          }
            System.out.println(userInfo);
        }catch(UserNotFoundException e){
            System.out.println(e.getMessage());
        }
    }

}
