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
@Tag(TestTags.Tags.GENERATE_BACKLOG)
public class AiAgentGenerateBacklogTests extends BaseTest {

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Generate Backlog - Aegis")
    public void agentBacklogAegisTest(AiModels testAiModel) {
        generateBacklog(PresaleNotes.aegis, testAiModel, null, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Generate Backlog - Atos")
    public void agentBacklogAtosTest(AiModels testAiModel) {
        generateBacklog(PresaleNotes.atos, testAiModel, null, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Generate Backlog - Azur")
    public void agentBacklogAzurTest(AiModels testAiModel) {
        generateBacklog(PresaleNotes.azur, testAiModel, null, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Generate Backlog - ExpoCenter")
    public void agentBacklogExpoCenterTest(AiModels testAiModel) {
        generateBacklog(PresaleNotes.expocenter, testAiModel, null, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Generate Backlog - Serenity")
    public void agentBacklogSerenityTest(AiModels testAiModel) {
        generateBacklog(PresaleNotes.serenity, testAiModel, null, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Generate Backlog - SnowTurns")
    public void agentBacklogSnowTurnsTest(AiModels testAiModel) {
        generateBacklog(PresaleNotes.snowturns, testAiModel, null, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Generate Backlog - TechPlanet")
    public void agentBacklogTechPlanetTest(AiModels testAiModel) {
        generateBacklog(PresaleNotes.techplanet, testAiModel, null, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Generate Backlog - Tornike")
    public void agentBacklogTornikeTest(AiModels testAiModel) {
        generateBacklog(PresaleNotes.tornike, testAiModel, null, null);
    }

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Generate Backlog - Uniplus")
    public void agentBacklogUniplusTest(AiModels testAiModel) {
        generateBacklog(PresaleNotes.uniplus, testAiModel, null, null);
    }

    public void generateBacklog(PresaleNotes presaleNotes, AiModels testAiModel, KnowledgeBase knowledgeBase, FigmaModel figmaModel) {
        System.out.printf("Running: %s on %s%n", presaleNotes.name(), testAiModel.getName());
        Gson gson = new GsonBuilder().disableHtmlEscaping().create();
        String requestPromptJson = gson.toJson(requestPrompt);

        AIModel aiModel = new AIModel();
        aiModel.setGetFigmaImageDescription(AiModels.GPT_4O);
        aiModel.setGetImageDescription(AiModels.GPT_4O);
        aiModel.setDetectSoftwareParts(AiModels.CLAUDE_3_7);
        aiModel.setSummarizeUserRequirements(AiModels.CLAUDE_3_7);
        aiModel.setGenerateBacklog(testAiModel);
        String aiModelJSON = new Gson().toJson(aiModel);

        String agentResponseString;
        if (figmaModel == null) {
            agentResponseString = new RequestController().getBacklog(presaleNotes, aiModelJSON, requestPromptJson, false);
        } else {
            agentResponseString = new RequestController().getBacklog(presaleNotes, aiModelJSON, requestPromptJson, false, knowledgeBase, figmaModel);
        }

        FileHelper.saveBacklog(presaleNotes, testAiModel.getName(), agentResponseString);
    }
}
