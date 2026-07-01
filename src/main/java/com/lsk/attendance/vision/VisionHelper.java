package com.lsk.attendance.vision;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class VisionHelper {
    @Resource
    private FaceRecLibInterface nativeLib;

    public List<float[]> extractFeatures(BufferedImage imageIn) {
        BufferedImage img;
        int width = imageIn.getWidth();
        int height = imageIn.getHeight();
        if (imageIn.getType() == BufferedImage.TYPE_3BYTE_BGR) {
            img = imageIn;
        } else {
            img = new BufferedImage(width, height, BufferedImage.TYPE_3BYTE_BGR);
            img.getGraphics().drawImage(imageIn, 0, 0, null);
        }
        byte[] data = ((DataBufferByte) img.getRaster().getDataBuffer()).getData();
        float[][] features = nativeLib.extract_features(data, width, height);
        return Arrays.asList(features);
    }
}
