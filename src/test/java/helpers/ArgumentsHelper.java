package helpers;

import enums.AiModels;
import enums.PresaleNotes;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

public abstract class ArgumentsHelper {
    public static Stream<Arguments> provideAiAgents() {
        return Stream.of(
                Arguments.of(AiModels.GPT_41),
                Arguments.of(AiModels.GPT_4O),
                Arguments.of(AiModels.GPT_4O_mini),
                Arguments.of(AiModels.GPT_O3_mini),
                Arguments.of(AiModels.GPT_O1),
                Arguments.of(AiModels.GPT_OSS),
                Arguments.of(AiModels.GPT_5),
                Arguments.of(AiModels.GPT_5_minimal),
                Arguments.of(AiModels.GPT_5_low),
                Arguments.of(AiModels.GPT_5_medium),
                Arguments.of(AiModels.GPT_5_high),
                Arguments.of(AiModels.GPT_5_mini),
                Arguments.of(AiModels.GPT_5_nano),
                Arguments.of(AiModels.LLAMA_3_3),
                Arguments.of(AiModels.GEMINI_2_0),
                Arguments.of(AiModels.GEMINI_2_5),
                Arguments.of(AiModels.CLAUDE_3_5),
                Arguments.of(AiModels.CLAUDE_3_7),
                Arguments.of(AiModels.CLAUDE_4),
                Arguments.of(AiModels.MISTRAL_SMALL_3_1),
                Arguments.of(AiModels.MISTRAL_SMALL_3_2),
                Arguments.of(AiModels.MISTRAL_DEVSTRAL_SMALL),
                Arguments.of(AiModels.MISTRAL_MAGISTRAL_SMALL),
                Arguments.of(AiModels.GEMMA_3_IT),
                Arguments.of(AiModels.GEMMA_3_IT_QAT),
                Arguments.of(AiModels.GEMMA_3N),
                Arguments.of(AiModels.QWEN_3),
                Arguments.of(AiModels.QWEN_3_A3B),
                Arguments.of(AiModels.QWEN_3_VL_30B_A3B_INSTRUCT),
                Arguments.of(AiModels.QWEN_3_VL_30B_A3B_THINKING),
                Arguments.of(AiModels.PHI_4)
        );
    }

    public static Stream<Arguments> providePresaleNotes() {
        return Stream.of(
                Arguments.of(PresaleNotes.aegis),
                Arguments.of(PresaleNotes.atos),
                Arguments.of(PresaleNotes.azur),
                Arguments.of(PresaleNotes.expocenter),
                Arguments.of(PresaleNotes.serenity),
                Arguments.of(PresaleNotes.snowturns),
                Arguments.of(PresaleNotes.techplanet),
                Arguments.of(PresaleNotes.tornike),
                Arguments.of(PresaleNotes.uniplus)
        );
    }
}
