// 1 - Pacote
package bookstore;

// 2 - Imports
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

// import static io.restassured.RestAssured.config;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
// import org.junit.jupiter.params.ParameterizedTest;
// import org.junit.jupiter.params.provider.CsvFileSource;
// import com.google.gson.Gson;

// 3 - Classe
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestStore {
    // 3.1 - Atributos
    String baseUrl = "https://demoqa.com/Account/v1";
    String baseUrlBooks = "https://demoqa.com/BookStore/v1";
    String ct = "application/json";
    //static String jsonBody;
    static String userID;
    static String token;
    static String isbn;

    // 3.2 - Funções de Apoio
    public String lerjson(String caminhoJson) throws IOException{
        return new String(Files.readAllBytes(Paths.get(caminhoJson)));
    }

    // 3.3 - Métodos e Funções
    @Test @Order(1)
    public void PostUser() throws IOException {
        String jsonBody = lerjson("data/User.json");

        userID = given()
            .contentType(ct)
            .log().all()
            .body(jsonBody)
        .when()
            .post(baseUrl + "/User")
        .then()
            .log().all()
            .statusCode(201)
            .body("username", is("fulano"))
            .extract().path("userID");
    }
    @Test @Order(2)
    public void PostToken() throws IOException {
        String jsonBody = lerjson("data/user.json");
        token = given()
            .contentType(ct)
            .body(jsonBody)
        .when()
            .post(baseUrl + "/GenerateToken")
        .then()
            .log().all()
            .statusCode(200)
            .body("status", is("Success"))
            .extract().path("token");
    }

    @Test @Order(3)
    public void LogarNaAPI() {
        io.restassured.RestAssured.authentication = io.restassured.RestAssured.oauth2(token);
        System.out.println("Cadeado fechado! Estamos logados com o token: " + token);
    }

    @Test @Order(4)
    public void AutorizarUsuario() throws IOException {
        String jsonBody = lerjson("data/user.json");
        given()
            .contentType(ct)
            .body(jsonBody)
        .when()
            .post(baseUrl + "/Authorized")
        .then()
        .log().all()
        .statusCode(200)
        .body(is ("true"));
        System.out.println("Usuário Autorizado");
    }

    @Test @Order(5)
    public void GetUser() {
    given()
        .contentType(ct)
        //.header("Authorization", "Bearer " + token)
        .log().all()
    .when()
        .get(baseUrl + "/User/" + userID)
    .then()
        .log().all()
        .statusCode(200);        
    }

    @Test @Order(6)
    public void GetLivros() {
    isbn = given()
        .contentType(ct)
    .when()
        .get(baseUrlBooks + "/Books")
    .then()
        .log().all()
        .statusCode(200)
        .extract().path("books[3].isbn");
        System.out.println("ISBN utilizdo: " + isbn);
    }

    @Test @Order(7)
    public void PostLivro() throws IOException {
        String jsonBody = lerjson("data/livro.json");
        jsonBody = jsonBody.replace("user_id", userID)
                           .replace("livro_isbn", isbn);
        given()
        .contentType(ct)
        .body(jsonBody)
        .log().all()
    .when()
        .post(baseUrlBooks + "/Books")
    .then()
        .log().all()
        .statusCode(201);
    }

    @Test @Order(8)
    public void GetUserLivro() {
    given()
        .contentType(ct)
        //.header("Authorization", "Bearer " + token)
        .log().all()
    .when()
        .get(baseUrl + "/User/" + userID)
    .then()
        .log().all()
        .statusCode(200);        
    }


} // Final da Classe
