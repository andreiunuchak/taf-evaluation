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
@Tag(TestTags.Tags.GET_SHORT_SUMMARY)
public class AiAgentSummarizeUserRequirementsTests extends BaseTest {

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Get Short Summary - Azur")
    public void agentSummaryAzurTest(AiModels testAiModel) {
        generateShortSummary(PresaleNotes.azur, testAiModel, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Get Short Summary - TechPlanet")
    public void agentSummaryTechPlanetTest(AiModels testAiModel) {
        generateShortSummary(PresaleNotes.techplanet, testAiModel, null);
    }

    public void generateShortSummary(PresaleNotes presaleNotes, AiModels testAiModel, FigmaModel figmaModel) {
        System.out.printf("Running: %s on %s%n", presaleNotes.name(), testAiModel.getName());
        Gson gson = new GsonBuilder().disableHtmlEscaping().create();
        String requestPromptJson = gson.toJson(requestPrompt);

        AIModel aiModel = new AIModel();
        aiModel.setGetFigmaImageDescription(AiModels.GPT_4O);
        aiModel.setGetImageDescription(AiModels.GPT_4O);
        aiModel.setDetectSoftwareParts(AiModels.CLAUDE_3_7);
        aiModel.setSummarizeUserRequirements(testAiModel);
        String aiModelJSON = new Gson().toJson(aiModel);

        String agentResponseString;
        if (figmaModel == null){
            agentResponseString = new RequestController().getSummary(presaleNotes, aiModelJSON, requestPromptJson, false);
        }else{
            agentResponseString = new RequestController().getSummary(presaleNotes, aiModelJSON, requestPromptJson, false, figmaModel);
        }

        FileHelper.saveSummary(presaleNotes, testAiModel.getName(), agentResponseString);
    }
}
