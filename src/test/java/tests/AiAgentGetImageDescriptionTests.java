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
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

@Epic(TestTags.Epics.EPIC_API)
@Tag(TestTags.Tags.GET_IMAGE_DESCRIPTION)
public class AiAgentGetImageDescriptionTests extends BaseTest {

    @ParameterizedTest
    @MethodSource("helpers.ArgumentsHelper#provideAiAgents")
    @DisplayName("Get Image Description - Atos")
    @Disabled
    public void agentImageDescriptionTest(AiModels testAiModel) {
        System.out.printf("Running: Atos on %s%n", testAiModel.getName());
        Gson gson = new GsonBuilder().disableHtmlEscaping().create();
        String requestPromptJson = gson.toJson(requestPrompt);

        AIModel aiModel = new AIModel();
        aiModel.setGetFigmaImageDescription(testAiModel);
        aiModel.setGetImageDescription(testAiModel);
        String aiModelJSON = new Gson().toJson(aiModel);

        PresaleNotes presaleNotes = PresaleNotes.atos;

        String agentResponseString = new RequestController().getImageDescription(presaleNotes, aiModelJSON, requestPromptJson, false);
        FileHelper.saveImageDescription(presaleNotes, testAiModel.getName(), agentResponseString);
    }
}
