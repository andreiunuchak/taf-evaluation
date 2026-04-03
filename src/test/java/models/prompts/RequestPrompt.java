
package models.prompts;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RequestPrompt {
    public RequestSystem system;
    public RequestHuman human;
}
