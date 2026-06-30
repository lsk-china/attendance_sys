package com.lsk.attendance.vision;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

@Slf4j
@Component
public class FaceRecLibInterface {

    private static final String[] LIBRARIES = {
            "libtennis",
            "libSeetaAuthorize",
            "libSeetaFaceDetector600",
            "libSeetaFaceLandmarker600",
            "libSeetaFaceRecognizer610",
            "libattendance_fr_lib",
    };

    @Value("${app.model-path}")
    private String modelPath;

    @PostConstruct
    public void init() {
        for (String library : LIBRARIES) {
            try {
                InputStream is = getClass().getClassLoader().getResourceAsStream("/native/" + library + ".so");
                if (is == null) {
                    throw new RuntimeException("Library not found: " + library);
                }

                File tmpFile = File.createTempFile(library, ".so");
                tmpFile.deleteOnExit();
                Files.copy(is, tmpFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                is.close();

                System.load(tmpFile.getAbsolutePath());
                log.info("Loaded library: {}", library);
            } catch (Exception e) {
                log.error("Cannot load library: {}", library, e);
            }
        }
        int ret = initialize(modelPath);
        if (ret != 0) {
            log.error("Cannot initialize native recognizer: {}", ret);
        }
    }

    @PreDestroy
    public void cleanup() {
        destroy();
    }

    private native int initialize(String modelPath);
    private native void destroy();
    public native float[][] extract_features(byte[] image, int width, int height);
}
