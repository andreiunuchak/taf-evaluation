package helpers;

import enums.PresaleNotes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.Instant;

public class FileHelper {

    private static final String FILE_NAME_SUMMARY = "SummarizeRequirements - %s_%s_%s.json";
    private static final String FILE_NAME_BACKLOG = "Backlog - %s_%s_%s.json";
    private static final String FILE_NAME_IMAGE_DESCRIPTION = "ImageDescription - %s_%s_%s.json";
    private static final String FILE_NAME_FIGMA_IMAGE_DESCRIPTION = "FigmaImage - %s_%s_%s.json";
    private static final String FILE_NAME_SOFTWARE_PARTS = "SoftwareParts - %s_%s_%s.json";
    private static final String FILE_NAME_ESTIMATION = "Estimate - %s_%s_estimation_%s.xlsx";

    private static final String FILE_PATH_SUMMARY = "src/test/resources/output/summarize_user_requirements/%s/";
    private static final String FILE_PATH_BACKLOG = "src/test/resources/output/generate_backlog/%s/";
    private static final String FILE_PATH_IMAGE_DESCRIPTION = "src/test/resources/output/image_description/%s/";
    private static final String FILE_PATH_FIGMA_IMAGE_DESCRIPTION = "src/test/resources/output/figma_image_description/%s/";
    private static final String FILE_PATH_SOFTWARE_PARTS = "src/test/resources/output/detect_software_parts/%s/";
    private static final String FILE_PATH_ESTIMATION = "src/test/resources/output/estimation/%s/";

    private static void createFolder(String absolutePath) {
        Path folderPath = Paths.get(absolutePath);

        try {
            if (!Files.exists(folderPath)) {
                Files.createDirectories(folderPath);
                System.out.println("Folder created successfully!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private static void saveTextToFile(String path, String fileName, String textToSave) {
        createFolder(path);
        try {
            Files.write(Path.of(path + fileName), textToSave.getBytes(), StandardOpenOption.CREATE);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void saveTextToFile(String path, String fileName, byte[] byteArrayToSave) {
        createFolder(path);
        try {
            Files.write(Path.of(path + fileName), byteArrayToSave, StandardOpenOption.CREATE);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void saveSummary(PresaleNotes presaleNotes, String modelName, String agentResponseString) {
        String path = String.format(FILE_PATH_SUMMARY, presaleNotes.name());
        String outputResponseDocName = String.format(FILE_NAME_SUMMARY, presaleNotes.name(), modelName.replaceAll("/", ""), getCurrentTime(false));
        FileHelper.saveTextToFile(path, outputResponseDocName, agentResponseString);
    }

    public static void saveBacklog(PresaleNotes presaleNotes, String modelName, String agentResponseString) {
        String path = String.format(FILE_PATH_BACKLOG, presaleNotes.name());
        String outputResponseDocName = String.format(FILE_NAME_BACKLOG, presaleNotes.name(), modelName.replaceAll("/", ""), getCurrentTime(false));
        FileHelper.saveTextToFile(path, outputResponseDocName, agentResponseString);
    }

    public static void saveImageDescription(PresaleNotes presaleNotes, String modelName, String agentResponseString) {
        String path = String.format(FILE_PATH_IMAGE_DESCRIPTION, presaleNotes.name());
        String outputResponseDocName = String.format(FILE_NAME_IMAGE_DESCRIPTION, presaleNotes.name(), modelName.replaceAll("/", ""), getCurrentTime(false));
        FileHelper.saveTextToFile(path, outputResponseDocName, agentResponseString);
    }

    public static void saveFigmaImageDescription(PresaleNotes presaleNotes, String modelName, String agentResponseString) {
        String path = String.format(FILE_PATH_FIGMA_IMAGE_DESCRIPTION, presaleNotes.name());
        String outputResponseDocName = String.format(FILE_NAME_FIGMA_IMAGE_DESCRIPTION, presaleNotes.name(), modelName.replaceAll("/", ""), getCurrentTime(false));
        FileHelper.saveTextToFile(path, outputResponseDocName, agentResponseString);
    }

    public static void saveSoftwareParts(PresaleNotes presaleNotes, String modelName, String agentResponseString) {
        String path = String.format(FILE_PATH_SOFTWARE_PARTS, presaleNotes.name());
        String outputResponseDocName = String.format(FILE_NAME_SOFTWARE_PARTS, presaleNotes.name(), modelName.replaceAll("/", ""), getCurrentTime(false));
        FileHelper.saveTextToFile(path, outputResponseDocName, agentResponseString);
    }

    public static void saveEstimation(PresaleNotes presaleNotes, String modelName, byte[] agentResponse) {
        String path = String.format(FILE_PATH_ESTIMATION, presaleNotes.name());
        String outputResponseDocName = String.format(FILE_NAME_ESTIMATION, presaleNotes.name(), modelName.replaceAll("/", ""), getCurrentTime(false));
        FileHelper.saveTextToFile(path, outputResponseDocName, agentResponse);
    }

    public static String getMimeType(PresaleNotes docName) {
        return switch (docName.getExtension()) {
            case ".docx" -> "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case ".pdf" -> "application/pdf";
            case null, default -> "text/plain";
        };
    }

    private static String getCurrentTime(boolean inEpoch) {
        return inEpoch ? String.valueOf(Instant.now().toEpochMilli()) : Instant.now().toString().replaceAll(":", "-").split("\\.")[0];
    }
}
