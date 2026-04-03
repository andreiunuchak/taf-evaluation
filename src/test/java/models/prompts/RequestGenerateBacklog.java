
package models.prompts;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RequestGenerateBacklog {
    public String frontendForAdministrationPanel;
    public String frontend;
    public String mobile;
    public String backend;
    public String frontendAdministrationPanel;
    public String backendAdministrationPanel;

}
