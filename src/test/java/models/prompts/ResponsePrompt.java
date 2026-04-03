
package models.prompts;

public class ResponsePrompt {
    public ResponseSystem system;
    public Human human;


    private RequestPrompt convertToRequestPromptProd(){
        return RequestPrompt.builder()
                .system(
                        RequestSystem.builder()
                                .getFigmaImageDescription(this.system.getFigmaImageDescription)
                                .getImageDescription(this.system.getImageDescription)
                                .detectSoftwareParts(this.system.detectSoftwareParts)
                                .summarizeUserRequirements(this.system.summarizeUserRequirements)
                                .generateBacklog(
                                        RequestGenerateBacklog.builder()
                                                .mobile(this.system.generateBacklog.mobile.withoutKnowledgeBase)
                                                .frontend(this.system.generateBacklog.frontend.withoutKnowledgeBase)
                                                .backend(this.system.generateBacklog.backend.withoutKnowledgeBase)
                                                .frontendAdministrationPanel(this.system.generateBacklog.frontendAdministrationPanel.withoutKnowledgeBase)
                                                .backendAdministrationPanel(this.system.generateBacklog.backendAdministrationPanel.withoutKnowledgeBase)
                                                .build()
                                )
                                .synchronizeQuestionsAssumptionsAndNotes(this.system.synchronizeQuestionsAssumptionsAndNotes)
                                .synchronizeFeatures(this.system.synchronizeFeatures)
                                .estimateBacklog(
                                        EstimateBacklog.builder()
                                                .mobile(this.system.estimateBacklog.mobile)
                                                .frontend(this.system.estimateBacklog.frontend)
                                                .backend(this.system.estimateBacklog.backend)
                                                .frontendAdministrationPanel(this.system.estimateBacklog.frontendAdministrationPanel)
                                                .backendAdministrationPanel(this.system.estimateBacklog.backendAdministrationPanel)
                                                .build()
                                )
                                .searchAtInternet(this.system.searchAtInternet)
                                .overestimateBacklog(this.system.overestimateBacklog)
                                .build()
                )
                .human(RequestHuman.builder()
                        .getFigmaImageDescription(this.human.getFigmaImageDescription)
                        .getImageDescription(this.human.getImageDescription)
                        .detectSoftwareParts(this.human.detectSoftwareParts)
                        .summarizeUserRequirements(this.human.summarizeUserRequirements)
                        .generateBacklog(
                                RequestGenerateBacklog.builder()
                                        .mobile(this.human.generateBacklog.mobile.withoutKnowledgeBase)
                                        .frontend(this.human.generateBacklog.frontend.withoutKnowledgeBase)
                                        .backend(this.human.generateBacklog.backend.withoutKnowledgeBase)
                                        .frontendAdministrationPanel(this.human.generateBacklog.frontendAdministrationPanel.withoutKnowledgeBase)
                                        .backendAdministrationPanel(this.human.generateBacklog.backendAdministrationPanel.withoutKnowledgeBase)
                                        .build()
                        )
                        .synchronizeQuestionsAssumptionsAndNotes(this.human.synchronizeQuestionsAssumptionsAndNotes)
                        .synchronizeFeatures(this.human.synchronizeFeatures)
                        .estimateBacklog(
                                EstimateBacklog.builder()
                                        .mobile(this.human.estimateBacklog.mobile)
                                        .frontend(this.human.estimateBacklog.frontend)
                                        .backend(this.human.estimateBacklog.backend)
                                        .frontendAdministrationPanel(this.human.estimateBacklog.frontendAdministrationPanel)
                                        .backendAdministrationPanel(this.human.estimateBacklog.backendAdministrationPanel)
                                        .build()
                        )
                        .searchAtInternet(this.human.searchAtInternet)
                        .overestimateBacklog(this.human.overestimateBacklog.oneExample)
                        .build())
                .build();
    }

    public RequestPrompt convertToRequestPromptDev(){
        return RequestPrompt.builder()
                .system(
                        RequestSystem.builder()
                                .getFigmaImageDescription(this.system.getFigmaImageDescription)
                                .getImageDescription(this.system.getImageDescription)
                                .detectSoftwareParts(this.system.detectSoftwareParts)
                                .summarizeUserRequirements(this.system.summarizeUserRequirements)
                                .generateBacklog(
                                        RequestGenerateBacklog.builder()
                                                .frontendForAdministrationPanel(this.system.generateBacklog.frontendForAdministrationPanel.withoutKnowledgeBase)
                                                .frontend(this.system.generateBacklog.frontend.withoutKnowledgeBase)
                                                .mobile(this.system.generateBacklog.mobile.withoutKnowledgeBase)
                                                .build()
                                )
                                .synchronizeQuestionsAssumptionsAndNotes(this.system.synchronizeQuestionsAssumptionsAndNotes)
                                .synchronizeFeatures(this.system.synchronizeFeatures)
                                .estimateBacklog(
                                        EstimateBacklog.builder()
                                                .mobile(this.system.estimateBacklog.mobile)
                                                .backendForMobile(this.system.estimateBacklog.backendForMobile)
                                                .frontend(this.system.estimateBacklog.frontend)
                                                .backendForFrontend(this.system.estimateBacklog.backendForFrontend)
                                                .frontendForAdministrationPanel(this.system.estimateBacklog.frontendForAdministrationPanel)
                                                .backendForAdministrationPanel(this.system.estimateBacklog.backendForAdministrationPanel)
                                                .build()
                                )
                                .searchAtInternet(this.system.searchAtInternet)
                                .overestimateBacklog(this.system.overestimateBacklog)
                                .build()
                )
                .human(RequestHuman.builder()
                        .getFigmaImageDescription(this.human.getFigmaImageDescription)
                        .getImageDescription(this.human.getImageDescription)
                        .detectSoftwareParts(this.human.detectSoftwareParts)
                        .summarizeUserRequirements(this.human.summarizeUserRequirements)
                        .generateBacklog(
                                RequestGenerateBacklog.builder()
                                        .frontendForAdministrationPanel(this.human.generateBacklog.frontendForAdministrationPanel.withoutKnowledgeBase)
                                        .frontend(this.human.generateBacklog.frontend.withoutKnowledgeBase)
                                        .mobile(this.human.generateBacklog.mobile.withoutKnowledgeBase)
                                        .build()
                        )
                        .synchronizeQuestionsAssumptionsAndNotes(this.human.synchronizeQuestionsAssumptionsAndNotes)
                        .synchronizeFeatures(this.human.synchronizeFeatures)
                        .estimateBacklog(
                                EstimateBacklog.builder()
                                        .mobile(this.human.estimateBacklog.mobile)
                                        .backendForMobile(this.human.estimateBacklog.backendForMobile)
                                        .frontend(this.human.estimateBacklog.frontend)
                                        .backendForFrontend(this.human.estimateBacklog.backendForFrontend)
                                        .frontendForAdministrationPanel(this.human.estimateBacklog.frontendForAdministrationPanel)
                                        .backendForAdministrationPanel(this.human.estimateBacklog.backendForAdministrationPanel)
                                        .build()
                        )
                        .searchAtInternet(this.human.searchAtInternet)
                        .overestimateBacklog(this.human.overestimateBacklog.oneExample)
                        .build())
                .build();
    }

}
