package steps;

import io.qameta.allure.Step;
import models.RequestModel.*;
import models.ResponseModel.*;
import org.junit.Assert;

import static io.restassured.RestAssured.given;

public class StepsApiPetStore {
    @Step("Добаление питомца")
    public void addPet(PetRequest petRequest) {
        PetResponse petResponse = given()
                .body(petRequest)
                .when()
                .post("/pet")
                .then()
                .statusCode(200).log().all()
                .extract().response().body().as(PetResponse.class);
        Assert.assertEquals(petRequest.getId(), petResponse.getId());
    }

    @Step("Обновление питомца")
    public void updatePet(PetRequest petRequest) {
        PetResponse petResponse = given()
                .body(petRequest)
                .when()
                .put("/pet")
                .then()
                .statusCode(200).log().all()
                .extract().response().body().as(PetResponse.class);
        Assert.assertEquals(petRequest.getName(), petResponse.getName());
    }

    @Step("Удаление питомца")
    public void deletePet(Integer petId) {
        given()
                .when()
                .delete("/pet/"+petId)
                .then()
                .statusCode(200).log().all();
    }

    @Step("Проверка питомца по id")
    public void checkPetById(Integer petId, Integer statusCode) {
        given()
                .when()
                .get("/pet/"+petId)
                .then()
                .statusCode(statusCode).log().all();
    }
}
