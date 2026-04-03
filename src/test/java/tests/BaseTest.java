package tests;

import interfaces.IConfig;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.ObjectMapperConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.mapper.ObjectMapperType;
import io.restassured.specification.RequestSpecification;
import models.prompts.RequestPrompt;
import models.prompts.ResponsePrompt;
import org.aeonbits.owner.ConfigFactory;
import org.junit.jupiter.api.*;

public class BaseTest {
    protected static IConfig iConfig = ConfigFactory.create(IConfig.class, System.getProperties());
    protected final static String BASE_URL = iConfig.getUrl();
    protected static RequestPrompt requestPrompt;

    @BeforeAll
    public static void getRequestPrompt() {
        RestAssured.config = RestAssuredConfig.config()
                .objectMapperConfig(new ObjectMapperConfig(ObjectMapperType.GSON));

        RequestSpecification promptSpec = new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setBasePath("/ai-api-service/rest/v1/client/langgraph/prompt")
                .setAccept("*/*")
                .setContentType(ContentType.JSON)
                .build();
        ResponsePrompt responsePrompt = RestAssured.given(promptSpec)
                .when()
                .get()
                .then()
                .extract().response().as(ResponsePrompt.class);

        requestPrompt = responsePrompt.convertToRequestPromptDev();
    }

    @BeforeAll
    public static void setFilter() {
        RestAssured.filters(new AllureRestAssured());
    }
}
