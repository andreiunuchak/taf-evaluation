package constants;

public abstract class TestTags {

    public abstract static class Tags{
        public static final String DETECT_SOFTWARE_PARTS = "software";
        public static final String ESTIMATE_BACKLOG = "estimate";
        public static final String GENERATE_BACKLOG = "generate";
        public static final String GET_FIGMA_IMAGE_DESCRIPTION = "figma";
        public static final String GET_IMAGE_DESCRIPTION = "image";
        public static final String GET_SHORT_SUMMARY = "summary";
    }

    public abstract static class Epics{
        public static final String EPIC_API = "API";
        public static final String EPIC_UI = "UI";
    }
}
