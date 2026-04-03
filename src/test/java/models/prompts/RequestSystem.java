
package models.prompts;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RequestSystem {
    public String getFigmaImageDescription;
    public String getImageDescription;
    public String detectSoftwareParts;
    public String summarizeUserRequirements;
    public RequestGenerateBacklog generateBacklog;
    public String synchronizeQuestionsAssumptionsAndNotes;
    public String synchronizeFeatures;
    public EstimateBacklog estimateBacklog;
    public String searchAtInternet;
    public String overestimateBacklog;
}
