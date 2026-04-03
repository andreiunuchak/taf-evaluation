package enums;

import lombok.Getter;

@Getter
public enum AiModels {
    GPT_41("gpt-4.1-2025-04-14"),
    GPT_4O("gpt-4o-2024-11-20"),
    GPT_4O_mini("gpt-4o-mini"),
    GPT_O3_mini("o3-mini-2025-01-31"),
    GPT_O1("o1-2024-12-17"),
    GPT_OSS("openai/gpt-oss-20b"), //local
    GPT_5("gpt-5-2025-08-07"),
    GPT_5_minimal("gpt-5-2025-08-07-minimal"),
    GPT_5_low("gpt-5-2025-08-07-low"),
    GPT_5_medium("gpt-5-2025-08-07-medium"),
    GPT_5_high("gpt-5-2025-08-07-high"),
    GPT_5_mini("gpt-5-mini-2025-08-07"),
    GPT_5_nano("gpt-5-nano-2025-08-07"),
    LLAMA_3_3("llama-3.3-70b-versatile"),
    GEMINI_2_0("gemini-2.0-flash-exp"),
    GEMINI_2_5("gemini-2.5-pro-preview-05-06"),
    CLAUDE_3_5("claude-3-5-sonnet-20241022"),
    CLAUDE_3_7("claude-3-7-sonnet-20250219"),
    CLAUDE_4("claude-sonnet-4-20250514"),
    CLAUDE_4_5("claude-sonnet-4-5-20250929"),
    MISTRAL_SMALL_3_1("mistral-small-3.1-24b-instruct-2503"), //local
    MISTRAL_SMALL_3_2("mistralai/mistral-small-3.2"), //local
    MISTRAL_DEVSTRAL_SMALL("mistralai/devstral-small-2507"), //local
    MISTRAL_MAGISTRAL_SMALL("mistralai/magistral-small"), //local
    GEMMA_3_IT("gemma-3-27b-it"), //local
    GEMMA_3_IT_QAT("gemma-3-27b-it-qat"), //local
    GEMMA_3N("google/gemma-3n-e4b"), //local
    QWEN_3("qwen3-32b"), //local
    QWEN_3_A3B("qwen3-30b-a3b"), //local
    QWEN_3_VL_30B_A3B_INSTRUCT("qwen3-vl-30b-a3b-instruct"), //local
    QWEN_3_VL_30B_A3B_THINKING("qwen3-vl-30b-a3b-thinking"), //local
    PHI_4("microsoft/phi-4-reasoning-plus"); //local

    private final String name;

    AiModels(String name) {
        this.name = name;
    }

}
