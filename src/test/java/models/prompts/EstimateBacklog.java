
package models.prompts;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EstimateBacklog {
    public String mobile;
    public String backendForMobile;
    public String frontend;
    public String backend;
    public String frontendAdministrationPanel;
    public String backendAdministrationPanel;
    public String backendForFrontend;
    public String frontendForAdministrationPanel;
    public String backendForAdministrationPanel;
}
