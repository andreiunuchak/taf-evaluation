package tests;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import constants.TestTags;
import controllers.RequestController;
import enums.AiModels;
import enums.PresaleNotes;
import helpers.FileHelper;
import io.qameta.allure.Epic;
import models.AIModel;
import models.FigmaModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

@Epic(TestTags.Epics.EPIC_API)
@Tag(TestTags.Tags.GET_FIGMA_IMAGE_DESCRIPTION)
public class AiAgentGetFigmaImageDescriptionTests extends BaseTest {

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Get Figma Image Description - TechPlanet")
    public void agentFigmaImageDescriptionTechPlanetTest(AiModels testAiModel) {
        agentFigmaImageDescriptionTest(PresaleNotes.techplanet, testAiModel);
    }

    public void agentFigmaImageDescriptionTest(PresaleNotes presaleNotes, AiModels testAiModel) {
        System.out.printf("Running: %s on %s%n", presaleNotes.name(), testAiModel.getName());
        Gson gson = new GsonBuilder().disableHtmlEscaping().create();
        String requestPromptJson = gson.toJson(requestPrompt);

        AIModel aiModel = new AIModel();
        aiModel.setSummarizeUserRequirements(AiModels.CLAUDE_3_7);
        aiModel.setGenerateBacklog(AiModels.GPT_41);
        aiModel.setGetFigmaImageDescription(testAiModel);
        aiModel.setGetImageDescription(testAiModel);
        String aiModelJSON = new Gson().toJson(aiModel);

        FigmaModel figmaModel = new FigmaModel(new String[]{presaleNotes.getFigmaURL()}, iConfig.getFigmaToken());

        String agentResponseString = new RequestController().getFigmaImageDescription(aiModelJSON, requestPromptJson, false, figmaModel);
        FileHelper.saveFigmaImageDescription(presaleNotes, testAiModel.getName(), agentResponseString);
    }
}
