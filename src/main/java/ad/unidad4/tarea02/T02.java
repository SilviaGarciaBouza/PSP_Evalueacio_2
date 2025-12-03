package ad.unidad4.tarea02;

import ad.unidad4.tarea02.data.*;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static java.lang.Character.getType;

public class T02 {
    public static void main(String[] args) throws IOException, InterruptedException {


        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://dummyjson.com/posts"))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Obtener todos los posts disponibles.");
        System.out.println("Código: " + response.statusCode());
        System.out.println("Respuesta: " + response.body());
        System.out.println("Descerialización de los posts: ");
        Gson gson = new Gson();
        PostPage result= gson.fromJson(response.body(), PostPage.class);
        System.out.println(" solo la lista: "+result.posts);
        System.out.println(result);
        System.out.println("-------------------------------");




        String json = """
                {
                     "id": 1,
                     "title": "His mother had always taught him",
                     "body": "His mother had always taught him not to ever think of himself as better than others. He'd tried to live by this motto. He never looked down on those who were less fortunate or who had less money than him. But the stupidity of the group of people he was talking to made him change his mind.",
                     "tags": [
                       "history",
                       "american",
                       "crime"
                     ],
                     "reactions": {
                       "likes": 192,
                       "dislikes": 25
                     },
                     "views": 305,
                     "userId": 121
                   }
    """;

        HttpRequest request2 = HttpRequest.newBuilder()
                .uri(URI.create("https://dummyjson.com/posts/add"))
                .header("Content-Type", "application/json")
                .POST((HttpRequest.BodyPublishers.ofString(json)))
                .build();
        HttpResponse<String> response2 = client.send(request2, HttpResponse.BodyHandlers.ofString());
        System.out.println(" Crear un nuevo post a partir de uno ya existente (copiando los datos de otro como si fuera una copia o versión modificada).");
        System.out.println("Código: " + response2.statusCode());
        System.out.println("Respuesta: " + response2.body());
        System.out.println("Descerializamos un post:");
        Post result2= gson.fromJson(response2.body(), Post.class);
        System.out.println(result2);
        System.out.println("-------------------------------");


        String json3 = """
                {    "id": 1,
                     "title": "Change title"
                   }
    """;
        Post p= new Post(2,"Cambiado");//lo creas con los atributos q quieras
        String mipostjson= gson.toJson(p);
        HttpRequest request3 = HttpRequest.newBuilder()
                .uri(URI.create("https://dummyjson.com/posts/update"))
                .header("Content-Type", "application/json")
                .PUT((HttpRequest.BodyPublishers.ofString(mipostjson)))
                .build();
        HttpResponse<String> response3 = client.send(request3, HttpResponse.BodyHandlers.ofString());
        System.out.println("Reemplazar completamente la información de un post ya creado.");
        System.out.println("Código: " + response3.statusCode());
        System.out.println("Respuesta: " + response3.body());
        System.out.println("Descerializamos un post:");
        Post result3= gson.fromJson(response3.body(), Post.class);
        System.out.println(result3);
        System.out.println();
        System.out.println("-------------------------------");




        HttpRequest request4 = HttpRequest.newBuilder()
                .uri(URI.create("https://dummyjson.com/posts/1/comments"))
                .GET()
                .build();
        HttpResponse<String> response4 = client.send(request4, HttpResponse.BodyHandlers.ofString());
        System.out.println("Obtén todos los comentarios de un post.");
        System.out.println("Código: " + response4.statusCode());
        System.out.println("Respuesta: " + response4.body());
        ComentPage result4= gson.fromJson(response4.body(), ComentPage.class);
        System.out.println("-------------------------------");


String json2="""
        {
              "id": 31,
              "body": "What an accomplishment!",
              "postId": 126,
              "likes": 8,
              "userId": 55
            }
    """;

    HttpRequest request5 = HttpRequest.newBuilder()
            .uri(URI.create("https://dummyjson.com/comments/add"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json2))//hago un constriuctor de post solo con 2 atributos o los q necesitses
            .build();
    HttpResponse<String> response5 = client.send(request5, HttpResponse.BodyHandlers.ofString());

        System.out.println("\n" +
                "Crear un comentario para un post");
        System.out.println("Código: " + response5.statusCode());
        System.out.println("Respuesta: " + response5.body());
        System.out.println("-------------------------------");
        System.out.println("comentario serializando: ");
        Comment myComment = new Comment(
                329,
                "Este es el body",
                5,
                1,
                new User(121, null, null));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id",myComment.id);
        jsonObject.addProperty("body",myComment.body);
        jsonObject.addProperty("postId",myComment.postId);
        jsonObject.addProperty("likes",myComment.likes);
        jsonObject.addProperty("userId",myComment.user.id);
        HttpRequest request5b = HttpRequest.newBuilder()
                .uri(URI.create("https://dummyjson.com/comments/add"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonObject.toString()))
                .build();
        HttpResponse<String> response5b = client.send(request5b, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n" +
                "Crear un comentario para un post");
        System.out.println("Código: " + response5b.statusCode());
        System.out.println("Respuesta: " + response5b.body());
























        String json6 = """
                {   
                     "body": "Change title"
                   }
    """;

        HttpRequest request6 = HttpRequest.newBuilder()
                .uri(URI.create("https://dummyjson.com/comments/1"))
                .header("Content-Type", "application/json")
                .PUT((HttpRequest.BodyPublishers.ofString(json6)))
                .build();
        HttpResponse<String> response6 = client.send(request6, HttpResponse.BodyHandlers.ofString());

        System.out.println("Modifica el titulo de un comentario");
        System.out.println("Código: " + response6.statusCode());
        System.out.println("Respuesta: " + response6.body());
        System.out.println("-------------------------------");








        HttpRequest request7 = HttpRequest.newBuilder()
                .uri(URI.create("https://dummyjson.com/comments/2"))
                .DELETE()
                .build();
        HttpResponse<String> response7 = client.send(request7, HttpResponse.BodyHandlers.ofString());

        System.out.println("Elimina un comentario .");
        System.out.println("Código: " + response7.statusCode());
        System.out.println("Respuesta: " + response7.body());
        System.out.println("-------------------------------");







}










public static void hilos(){
        //creas varios hilos y vas ejecutando get posts/i++
  //  lista de threads neww arraylist al lanzarlos los vas metiendo en esa lista list.add y un for treD IN LISTA Y HACES IJN JOIN
    //con hilos fue mas rapido claro en principoo depende de l manejo de hilos de ordenadoer pero a ver deberia tardar menos
    //pero hay una forma mejor crear un conjunto de hilos q hagan todo esto executors
    ExecutorService e= Executors.newFixedThreadPool(5);//le metes el numero de threads q quieres q use
    e.submit(()->{});//aqui le metes lo q quieres q haga lo ideal es lanzarle muchas tareas con un for no mandarle solo una

}



}
