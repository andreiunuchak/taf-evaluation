package enums;

import lombok.Getter;

@Getter
public enum StopSteps {
    GET_FIGMA_IMAGE_DESCRIPTION("getFigmaImageDescription"),
    GET_IMAGE_DESCRIPTION("getImageDescription"),
    DETECT_SOFTWARE_PARTS("detectSoftwareParts"),
    SUMMARIZE_USER_REQUIREMENTS("summarizeUserRequirements"),
    GENERATE_BACKLOG("generateBacklog"),
    ESTIMATE_BACKLOG("estimateBacklog")
    ;

    private final String stopAtEdge;

    StopSteps(String stopAtEdge) {
        this.stopAtEdge = stopAtEdge;
    }

}
