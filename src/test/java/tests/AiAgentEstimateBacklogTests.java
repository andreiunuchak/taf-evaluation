package tests;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import constants.TestTags;
import controllers.RequestController;
import enums.AiModels;
import enums.KnowledgeBase;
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
@Tag(TestTags.Tags.ESTIMATE_BACKLOG)
public class AiAgentEstimateBacklogTests extends BaseTest {

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Estimate Backlog - Azur")
    public void agentEstimateAzurTest(AiModels testAiModel) {
        agentEstimateTest(testAiModel, PresaleNotes.azur, KnowledgeBase.ATOS, null);
    }

        @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Estimate Backlog - SnowTurns")
    public void agentEstimateSnowTurnsTest(AiModels testAiModel) {
        agentEstimateTest(testAiModel, PresaleNotes.snowturns, KnowledgeBase.UPVAS, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Estimate Backlog - TechPlanet")
    public void agentEstimateTechPlanetTest(AiModels testAiModel) {
        agentEstimateTest(testAiModel, PresaleNotes.techplanet, KnowledgeBase.ATOS, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Estimate Backlog - ExpoCenter")
    public void agentEstimateExpoCenterTest(AiModels testAiModel) {
        agentEstimateTest(testAiModel, PresaleNotes.expocenter, KnowledgeBase.ATOS, null);
    }

    public void agentEstimateTest(AiModels testAiModel, PresaleNotes presaleNotes, KnowledgeBase knowledgeBase, FigmaModel figmaModel) {
        System.out.printf("Running: %s on %s%n", presaleNotes.name(), testAiModel.getName());
        Gson gson = new GsonBuilder().disableHtmlEscaping().create();
        String requestPromptJson = gson.toJson(requestPrompt);

        AIModel aiModel = new AIModel();
        aiModel.setGetFigmaImageDescription(AiModels.GPT_4O);
        aiModel.setGetImageDescription(AiModels.GPT_4O);
        aiModel.setDetectSoftwareParts(AiModels.CLAUDE_3_7);
        aiModel.setSummarizeUserRequirements(AiModels.CLAUDE_3_7);
        aiModel.setGenerateBacklog(AiModels.GPT_41);
        aiModel.setEstimateBacklog(testAiModel);
        aiModel.setSearchAtInternet(AiModels.GPT_4O);
        aiModel.setOverestimateBacklog(testAiModel);
        String aiModelJSON = new Gson().toJson(aiModel);

        byte[] responseFile;
        if (figmaModel == null){
            responseFile = new RequestController().getEstimation(presaleNotes, aiModelJSON, requestPromptJson, false, knowledgeBase);
        }else{
            responseFile = new RequestController().getEstimation(presaleNotes, aiModelJSON, requestPromptJson, false, knowledgeBase, figmaModel);
        }

        FileHelper.saveEstimation(presaleNotes, testAiModel.getName(), responseFile);
    }
}
