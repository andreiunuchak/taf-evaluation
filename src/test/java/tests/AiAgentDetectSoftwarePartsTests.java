package tests;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import constants.TestTags;
import controllers.RequestController;
import enums.AiModels;
import enums.PresaleNotes;
import helpers.FileHelper;
import io.qameta.allure.Epic;
import io.restassured.response.Response;
import models.AIModel;
import models.FigmaModel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;

@Epic(TestTags.Epics.EPIC_API)
@Tag(TestTags.Tags.DETECT_SOFTWARE_PARTS)
public class AiAgentDetectSoftwarePartsTests extends BaseTest {

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Detect Software Parts - Aegis")
    public void agentDetectSoftwarePartsAegisTest(AiModels testAiModel) {
        List<String> softwareParts = agentDetectSoftwarePartsTest(PresaleNotes.aegis, testAiModel, null);
        Assertions.assertAll(
                () -> Assertions.assertEquals(6, softwareParts.size()),
                () -> Assertions.assertTrue(softwareParts.contains("mobile"), "Missing mobile"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForMobile"), "Missing backendForMobile"),
                () -> Assertions.assertTrue(softwareParts.contains("frontend"), "Missing frontend"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForFrontend"), "Missing backendForFrontend"),
                () -> Assertions.assertTrue(softwareParts.contains("frontendForAdministrationPanel"), "Missing frontendForAdministrationPanel"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForAdministrationPanel"), "Missing backendForAdministrationPanel")
        );
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Detect Software Parts - Atos")
    public void agentDetectSoftwarePartsAtosTest(AiModels testAiModel) {
        List<String> softwareParts = agentDetectSoftwarePartsTest(PresaleNotes.atos, testAiModel, null);
        Assertions.assertAll(
                () -> Assertions.assertEquals(6, softwareParts.size()),
                () -> Assertions.assertTrue(softwareParts.contains("mobile"), "Missing mobile"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForMobile"), "Missing backendForMobile"),
                () -> Assertions.assertTrue(softwareParts.contains("frontend"), "Missing frontend"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForFrontend"), "Missing backendForFrontend"),
                () -> Assertions.assertTrue(softwareParts.contains("frontendForAdministrationPanel"), "Missing frontendForAdministrationPanel"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForAdministrationPanel"), "Missing backendForAdministrationPanel")
        );
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Detect Software Parts - Azur")
    public void agentDetectSoftwarePartsAzurTest(AiModels testAiModel) {
        List<String> softwareParts = agentDetectSoftwarePartsTest(PresaleNotes.azur, testAiModel, null);
        Assertions.assertAll(
                () -> Assertions.assertEquals(4, softwareParts.size()),
                () -> Assertions.assertTrue(softwareParts.contains("mobile")),
                () -> Assertions.assertTrue(softwareParts.contains("backendForMobile")),
                () -> Assertions.assertTrue(softwareParts.contains("frontendForAdministrationPanel")),
                () -> Assertions.assertTrue(softwareParts.contains("backendForAdministrationPanel"))
        );
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Detect Software Parts - ExpoCenter")
    public void agentDetectSoftwarePartsExpoCenterTest(AiModels testAiModel) {
        List<String> softwareParts = agentDetectSoftwarePartsTest(PresaleNotes.expocenter, testAiModel, null);
        Assertions.assertAll(
                () -> Assertions.assertEquals(4, softwareParts.size()),
                () -> Assertions.assertTrue(softwareParts.contains("frontend"), "Missing frontend"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForFrontend"), "Missing backendForFrontend"),
                () -> Assertions.assertTrue(softwareParts.contains("frontendForAdministrationPanel"), "Missing frontendForAdministrationPanel"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForAdministrationPanel"), "Missing backendForAdministrationPanel")
        );
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Detect Software Parts - Serenity")
    public void agentDetectSoftwarePartsSerenityTest(AiModels testAiModel) {
        List<String> softwareParts = agentDetectSoftwarePartsTest(PresaleNotes.serenity, testAiModel, null);
        Assertions.assertAll(
                () -> Assertions.assertEquals(4, softwareParts.size()),
                () -> Assertions.assertTrue(softwareParts.contains("frontend"), "Missing frontend"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForFrontend"), "Missing backendForFrontend"),
                () -> Assertions.assertTrue(softwareParts.contains("frontendForAdministrationPanel"), "Missing frontendForAdministrationPanel"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForAdministrationPanel"), "Missing backendForAdministrationPanel")
        );
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Detect Software Parts - SnowTurns")
    public void agentDetectSoftwarePartsSnowturnsTest(AiModels testAiModel) {
        List<String> softwareParts = agentDetectSoftwarePartsTest(PresaleNotes.snowturns, testAiModel, null);
        Assertions.assertAll(
                () -> Assertions.assertEquals(6, softwareParts.size()),
                () -> Assertions.assertTrue(softwareParts.contains("mobile"), "Missing mobile"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForMobile"), "Missing backendForMobile"),
                () -> Assertions.assertTrue(softwareParts.contains("frontend"), "Missing frontend"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForFrontend"), "Missing backendForFrontend"),
                () -> Assertions.assertTrue(softwareParts.contains("frontendForAdministrationPanel"), "Missing frontendForAdministrationPanel"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForAdministrationPanel"), "Missing backendForAdministrationPanel")
        );
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Detect Software Parts - TechPlanet")
    public void agentDetectSoftwarePartsTechplanetTest(AiModels testAiModel) {
        List<String> softwareParts = agentDetectSoftwarePartsTest(PresaleNotes.techplanet, testAiModel, null);
        Assertions.assertAll(
                () -> Assertions.assertEquals(2, softwareParts.size()),
                () -> Assertions.assertTrue(softwareParts.contains("frontend"), "Missing frontend"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForFrontend"), "Missing backendForFrontend")
        );
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Detect Software Parts - Tornike")
    public void agentDetectSoftwarePartsTornikeTest(AiModels testAiModel) {
        List<String> softwareParts = agentDetectSoftwarePartsTest(PresaleNotes.tornike, testAiModel, null);
        Assertions.assertAll(
                () -> Assertions.assertEquals(4, softwareParts.size()),
                () -> Assertions.assertTrue(softwareParts.contains("frontend"), "Missing frontend"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForFrontend"), "Missing backendForFrontend"),
                () -> Assertions.assertTrue(softwareParts.contains("frontendForAdministrationPanel"), "Missing frontendForAdministrationPanel"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForAdministrationPanel"), "Missing backendForAdministrationPanel")
        );
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Detect Software Parts - Uniplus")
    public void agentDetectSoftwarePartsUniplusTest(AiModels testAiModel) {
        List<String> softwareParts = agentDetectSoftwarePartsTest(PresaleNotes.uniplus, testAiModel, null);
        Assertions.assertAll(
                () -> Assertions.assertEquals(2, softwareParts.size()),
                () -> Assertions.assertTrue(softwareParts.contains("frontend"), "Missing frontend"),
                () -> Assertions.assertTrue(softwareParts.contains("backendForFrontend"), "Missing backendForFrontend")
        );
    }

    public List<String> agentDetectSoftwarePartsTest(PresaleNotes presaleNotes, AiModels testAiModel, FigmaModel figmaModel) {
        System.out.printf("Running: %s on %s%n", presaleNotes.name(), testAiModel.getName());
        Gson gson = new GsonBuilder().disableHtmlEscaping().create();
        String requestPromptJson = gson.toJson(requestPrompt);

        AIModel aiModel = new AIModel();
        aiModel.setGetFigmaImageDescription(AiModels.GPT_4O);
        aiModel.setGetImageDescription(AiModels.GPT_4O);
        aiModel.setDetectSoftwareParts(testAiModel);
        String aiModelJSON = new Gson().toJson(aiModel);

        Response response;
        if (figmaModel == null) {
            response = new RequestController().getSoftwareParts(presaleNotes, aiModelJSON, requestPromptJson, false);
        } else {
            response = new RequestController().getSoftwareParts(presaleNotes, aiModelJSON, requestPromptJson, false, figmaModel);
        }

        String agentResponseString = response.asPrettyString();
        FileHelper.saveSoftwareParts(presaleNotes, testAiModel.getName(), agentResponseString);

        return response.jsonPath().getList("data.error.state.detectedSoftwareParts", String.class);
    }
}
