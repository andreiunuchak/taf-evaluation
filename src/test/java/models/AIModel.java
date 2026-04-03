package models;

import enums.AiModels;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;

@Data
public class AIModel {
    @Getter(AccessLevel.NONE)
    private transient AiModels BASE_AI_MODEL = AiModels.GPT_4O_mini;

    private String getFigmaImageDescription;
    private String getImageDescription;
    private String detectSoftwareParts;
    private String summarizeUserRequirements;
    private String generateBacklog;
    private String estimateBacklog;
    private String searchAtInternet;
    private String overestimateBacklog;

    public AIModel(AiModels defModel){
        this.getFigmaImageDescription = defModel.getName();
        this.getImageDescription = defModel.getName();
        this.detectSoftwareParts = defModel.getName();
        this.summarizeUserRequirements = defModel.getName();
        this.generateBacklog = defModel.getName();
        this.estimateBacklog = defModel.getName();
        this.searchAtInternet = defModel.getName();
        this.overestimateBacklog = defModel.getName();
    }

    public AIModel(){
        this.getFigmaImageDescription = BASE_AI_MODEL.getName();
        this.getImageDescription = BASE_AI_MODEL.getName();
        this.detectSoftwareParts = BASE_AI_MODEL.getName();
        this.summarizeUserRequirements = BASE_AI_MODEL.getName();
        this.generateBacklog = BASE_AI_MODEL.getName();
        this.estimateBacklog = BASE_AI_MODEL.getName();
        this.searchAtInternet = BASE_AI_MODEL.getName();
        this.overestimateBacklog = BASE_AI_MODEL.getName();
    }

    public AIModel setGetFigmaImageDescription(AiModels aiModel) {
        this.getFigmaImageDescription = aiModel.getName();
        return this;
    }

    public AIModel setGetImageDescription(AiModels aiModel) {
        this.getImageDescription = aiModel.getName();
        return this;
    }

    public AIModel setDetectSoftwareParts(AiModels aiModel) {
        this.detectSoftwareParts = aiModel.getName();
        return this;
    }

    public AIModel setSummarizeUserRequirements(AiModels aiModel) {
        this.summarizeUserRequirements = aiModel.getName();
        return this;
    }

    public AIModel setGenerateBacklog(AiModels aiModel) {
        this.generateBacklog = aiModel.getName();
        return this;
    }

    public AIModel setEstimateBacklog(AiModels aiModel) {
        this.estimateBacklog = aiModel.getName();
        return this;
    }

    public AIModel setSearchAtInternet(AiModels aiModel) {
        this.searchAtInternet = aiModel.getName();
        return this;
    }

    public AIModel setOverestimateBacklog(AiModels aiModel) {
        this.overestimateBacklog = aiModel.getName();
        return this;
    }
}
