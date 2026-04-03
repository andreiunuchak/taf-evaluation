package enums;

public enum KnowledgeBase {
    ATOS("atos-project"),
    AEGIS("aegis-progect"),
    PETER_PAYER("peter-payer-project"),
    SERENITY("serenity-project"),
    TORNIKE("tornike-project"),
    THERMIDAS("thermidas-project"),
    UNIPLUS("uniplus-project"),
    UPVAS("upvas-project");

    private final String payloadName;

    KnowledgeBase(String jsonName) {
        this.payloadName = jsonName;
    }

    public String getName() {
        return payloadName;
    }
}
