import models.RequestModel.*;
import org.testng.annotations.Test;
import steps.StepsApiPetStore;

import java.util.ArrayList;

public class TestApiPetStore extends BaseTest{
    @Test(testName = "Тест-кейс 1: Создание нового питомца", description = "Тест-кейс 1: Создание нового питомца")
    public void checkAddPet(){
        Category category = new Category(1, "dog");
        ArrayList<String> photoUrls = new ArrayList<>();
        ArrayList<Tag> tags = new ArrayList<>();
        photoUrls.add("http://example.com/photo.jpg");
        tags.add(new Tag(101, "friendly"));
        PetRequest petRequest = new PetRequest(12345,"Шарик", category, photoUrls, tags, "available");
        STEPS_API_PET_STORE.addPet(petRequest);
        STEPS_API_PET_STORE.checkPetById(12345, 200);
    }

    @Test(testName = "Тест-кейс 2: Обновление данных питомца", description = "Тест-кейс 2: Обновление данных питомца")
    public void checkUpdatePet(){
        Category category = new Category(1, "dog");
        ArrayList<String> photoUrls = new ArrayList<>();
        ArrayList<Tag> tags = new ArrayList<>();
        photoUrls.add("http://example.com/photo.jpg");
        tags.add(new Tag(101, "friendly"));
        PetRequest petRequest = new PetRequest(12345,"Барбос", category, photoUrls, tags, "sold");
        STEPS_API_PET_STORE.updatePet(petRequest);
        STEPS_API_PET_STORE.checkPetById(12345, 200);
    }

    @Test(testName = "Тест-кейс 3: Удаление питомца", description = "Тест-кейс 3: Удаление питомца")
    public void checkDeletePet(){
        STEPS_API_PET_STORE.deletePet(12345);
        STEPS_API_PET_STORE.checkPetById(12345, 404);
    }
}
