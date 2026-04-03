package controllers;

import com.google.gson.Gson;
import enums.KnowledgeBase;
import enums.PresaleNotes;
import enums.StopSteps;
import helpers.FileHelper;
import interfaces.IConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.FigmaModel;
import org.aeonbits.owner.ConfigFactory;
import org.hamcrest.Matchers;

import java.io.File;

public class RequestController {

    private final RequestSpecification specification = RestAssured.given();
    private final String HEADER_REQUIREMENTS = "requirements";
    private final String HEADER_MODEL = "model";
    private final String HEADER_PROMPT = "prompt";
    private final String HEADER_INCLUDE_KNOWLEDGE_BASE = "includeKnowledgeBase";
    private final String HEADER_FIRST_EXAMPLE = "firstExample";
    private final String HEADER_STOP_AT_EDGE = "stopAtEdge";
    private final String HEADER_FIGMA = "figma";
    private final String DATA_ERROR_MESSAGE = "data.error.message";
    private final String DATA_ERROR_ORIGINAL = "data.error.originalError";
    private final String DATA_ERROR_REASON = "Stop by user";
    private final String FILEPATH_PRESALE_NOTES = "src/test/resources/notes/%s";

    private final IConfig config = ConfigFactory.create(IConfig.class, System.getProperties());

    public RequestController() {
        specification.baseUri(config.getUrl());
        specification.basePath("/ai-api-service/rest/v1/client/langgraph/estimate");
        specification.contentType(ContentType.MULTIPART);
        specification.accept("*/*");
    }

    public String getFigmaImageDescription(PresaleNotes presaleNotes, String aiModelJSON, String requestPromptJson, boolean includeKB, FigmaModel figmaModel) {
        File file = new File(String.format(FILEPATH_PRESALE_NOTES, presaleNotes.name() + presaleNotes.getExtension()));
        specification.multiPart(HEADER_REQUIREMENTS, file, FileHelper.getMimeType(presaleNotes));
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_STOP_AT_EDGE, StopSteps.GET_IMAGE_DESCRIPTION.getStopAtEdge());
        specification.multiPart(HEADER_FIGMA, new Gson().toJson(figmaModel));

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .statusCode(400)
                .body(DATA_ERROR_MESSAGE, Matchers.equalTo(DATA_ERROR_REASON))
                .extract().response()
                .getBody().asPrettyString();
    }

    public String getFigmaImageDescription(String aiModelJSON, String requestPromptJson, boolean includeKB, FigmaModel figmaModel) {
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_STOP_AT_EDGE, StopSteps.GET_IMAGE_DESCRIPTION.getStopAtEdge());
        specification.multiPart(HEADER_FIGMA, new Gson().toJson(figmaModel));

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .statusCode(400)
                .body(DATA_ERROR_MESSAGE, Matchers.equalTo(DATA_ERROR_REASON))
                .extract().response()
                .getBody().asPrettyString();
    }

    public String getImageDescription(PresaleNotes presaleNotes, String aiModelJSON, String requestPromptJson, boolean includeKB) {
        File file = new File(String.format(FILEPATH_PRESALE_NOTES, presaleNotes.name() + presaleNotes.getExtension()));
        specification.multiPart(HEADER_REQUIREMENTS, file, FileHelper.getMimeType(presaleNotes));
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_STOP_AT_EDGE, StopSteps.DETECT_SOFTWARE_PARTS.getStopAtEdge());

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .statusCode(400)
                .body(DATA_ERROR_MESSAGE, Matchers.equalTo(DATA_ERROR_REASON))
                .extract().response()
                .getBody().asPrettyString();
    }

    public Response getSoftwareParts(PresaleNotes presaleNotes, String aiModelJSON, String requestPromptJson, boolean includeKB) {
        File file = new File(String.format(FILEPATH_PRESALE_NOTES, presaleNotes.name() + presaleNotes.getExtension()));
        specification.multiPart(HEADER_REQUIREMENTS, file, FileHelper.getMimeType(presaleNotes));
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_STOP_AT_EDGE, StopSteps.SUMMARIZE_USER_REQUIREMENTS.getStopAtEdge());

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .log().all()
                .statusCode(400)
                .body(DATA_ERROR_MESSAGE, Matchers.equalTo(DATA_ERROR_REASON))
                .extract().response();
    }

    public Response getSoftwareParts(PresaleNotes presaleNotes, String aiModelJSON, String requestPromptJson, boolean includeKB, FigmaModel figmaModel) {
        File file = new File(String.format(FILEPATH_PRESALE_NOTES, presaleNotes.name() + presaleNotes.getExtension()));
        specification.multiPart(HEADER_REQUIREMENTS, file, FileHelper.getMimeType(presaleNotes));
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_STOP_AT_EDGE, StopSteps.SUMMARIZE_USER_REQUIREMENTS.getStopAtEdge());
        specification.multiPart(HEADER_FIGMA, new Gson().toJson(figmaModel));

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .log().all()
                .statusCode(400)
                .body(DATA_ERROR_MESSAGE, Matchers.equalTo(DATA_ERROR_REASON))
                .extract().response();
    }

    public String getSummary(PresaleNotes presaleNotes, String aiModelJSON, String requestPromptJson, boolean includeKB) {
        File file = new File(String.format(FILEPATH_PRESALE_NOTES, presaleNotes.name() + presaleNotes.getExtension()));
        specification.multiPart(HEADER_REQUIREMENTS, file, FileHelper.getMimeType(presaleNotes));
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_STOP_AT_EDGE, StopSteps.GENERATE_BACKLOG.getStopAtEdge());

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .statusCode(400)
                .body(DATA_ERROR_MESSAGE, Matchers.equalTo(DATA_ERROR_REASON))
                .extract().response().getBody().asPrettyString();
    }

    public String getSummary(PresaleNotes presaleNotes, String aiModelJSON, String requestPromptJson, boolean includeKB, FigmaModel figmaModel) {
        File file = new File(String.format(FILEPATH_PRESALE_NOTES, presaleNotes.name() + presaleNotes.getExtension()));
        specification.multiPart(HEADER_REQUIREMENTS, file, FileHelper.getMimeType(presaleNotes));
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_STOP_AT_EDGE, StopSteps.GENERATE_BACKLOG.getStopAtEdge());
        specification.multiPart(HEADER_FIGMA, new Gson().toJson(figmaModel));

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .statusCode(400)
                .body(DATA_ERROR_MESSAGE, Matchers.equalTo(DATA_ERROR_REASON))
                .extract().response().getBody().asPrettyString();
    }

    public String getBacklog(PresaleNotes presaleNotes, String aiModelJSON, String requestPromptJson, boolean includeKB, KnowledgeBase knowledgeBase, FigmaModel figmaModel) {
        File file = new File(String.format(FILEPATH_PRESALE_NOTES, presaleNotes.name() + presaleNotes.getExtension()));
        specification.multiPart(HEADER_REQUIREMENTS, file, FileHelper.getMimeType(presaleNotes));
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_FIRST_EXAMPLE, knowledgeBase.getName());
        specification.multiPart(HEADER_STOP_AT_EDGE, StopSteps.ESTIMATE_BACKLOG.getStopAtEdge());
        specification.multiPart(HEADER_FIGMA, new Gson().toJson(figmaModel));

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .statusCode(400)
                .body(DATA_ERROR_ORIGINAL, Matchers.equalTo(DATA_ERROR_REASON))
                .extract().response()
                .getBody().asPrettyString();
    }

    public String getBacklog(PresaleNotes presaleNotes, String aiModelJSON, String requestPromptJson, boolean includeKB) {
        File file = new File(String.format(FILEPATH_PRESALE_NOTES, presaleNotes.name() + presaleNotes.getExtension()));
        specification.multiPart(HEADER_REQUIREMENTS, file, FileHelper.getMimeType(presaleNotes));
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_STOP_AT_EDGE, StopSteps.ESTIMATE_BACKLOG.getStopAtEdge());

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .statusCode(400)
                .body(DATA_ERROR_ORIGINAL, Matchers.contains(DATA_ERROR_REASON))
                .extract().response()
                .getBody().asPrettyString();
    }

    public String getBacklog(String aiModelJSON, String requestPromptJson, boolean includeKB, KnowledgeBase knowledgeBase, FigmaModel figmaModel) {
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_FIRST_EXAMPLE, knowledgeBase.getName());
        specification.multiPart(HEADER_STOP_AT_EDGE, StopSteps.ESTIMATE_BACKLOG.getStopAtEdge());
        specification.multiPart(HEADER_FIGMA, new Gson().toJson(figmaModel));

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .statusCode(400)
                .body(DATA_ERROR_ORIGINAL, Matchers.contains(DATA_ERROR_REASON))
                .extract().response()
                .getBody().asPrettyString();
    }

    public byte[] getEstimation(PresaleNotes presaleNotes, String aiModelJSON, String requestPromptJson, boolean includeKB, KnowledgeBase knowledgeBase) {
        File file = new File(String.format(FILEPATH_PRESALE_NOTES, presaleNotes.name() + presaleNotes.getExtension()));
        specification.multiPart(HEADER_REQUIREMENTS, file, FileHelper.getMimeType(presaleNotes));
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_FIRST_EXAMPLE, knowledgeBase.getName());

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .statusCode(201)
                .extract().response().asByteArray();
    }

    public byte[] getEstimation(PresaleNotes presaleNotes, String aiModelJSON, String requestPromptJson, boolean includeKB, KnowledgeBase knowledgeBase, FigmaModel figmaModel) {
        File file = new File(String.format(FILEPATH_PRESALE_NOTES, presaleNotes.name() + presaleNotes.getExtension()));
        specification.multiPart(HEADER_REQUIREMENTS, file, FileHelper.getMimeType(presaleNotes));
        specification.multiPart(HEADER_MODEL, aiModelJSON);
        specification.multiPart(HEADER_PROMPT, requestPromptJson);
        specification.multiPart(HEADER_INCLUDE_KNOWLEDGE_BASE, String.valueOf(includeKB));
        specification.multiPart(HEADER_FIRST_EXAMPLE, knowledgeBase.getName());
        specification.multiPart(HEADER_FIGMA, new Gson().toJson(figmaModel));

        return RestAssured.given(specification)
                .when()
                .post()
                .then()
                .statusCode(201)
                .extract().response().asByteArray();
    }
}
