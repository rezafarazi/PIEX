package com.sorapp.jowncms.jowncms.Service.ImageProccess;

import com.sorapp.jowncms.jowncms.Models.file_tbl;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class ImageProccess_Service
{
    /**
     * Resizes an image and replaces the original file
     * @param imagePath Full path to the image file
     * @param targetWidth Desired width for resizing
     * @param targetHeight Desired height for resizing
     * @return true if operation successful, false otherwise
     */
    public boolean resizeAndReplaceImage(String imagePath, int targetWidth, int targetHeight) {
        try {
            // Read image from the given path
            File inputFile = new File(imagePath);
            BufferedImage originalImage = ImageIO.read(inputFile);

            if (originalImage == null) {
                System.err.println("Image file not found or invalid format: " + imagePath);
                return false;
            }

            // Create new image with desired dimensions
            BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);

            // Resize the image
            Graphics2D graphics2D = resizedImage.createGraphics();
            graphics2D.drawImage(originalImage, 0, 0, targetWidth, targetHeight, null);
            graphics2D.dispose();

            // Get file format from extension
            String formatName = getFileExtension(imagePath);

            // Delete original file
            if (!inputFile.delete()) {
                System.err.println("Error deleting original file: " + imagePath);
                return false;
            }

            // Save resized image with same name and path
            File outputFile = new File(imagePath);
            boolean result = ImageIO.write(resizedImage, formatName, outputFile);

            if (!result) {
                System.err.println("Error saving resized image");
                return false;
            }

            System.out.println("Image successfully resized and replaced: " + imagePath);
            return true;

        } catch (IOException e) {
            System.err.println("Error processing image: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Resizes image while maintaining aspect ratio
     * @param imagePath Full path to the image file
     * @param maxWidth Maximum desired width
     * @param maxHeight Maximum desired height
     * @return true if operation successful, false otherwise
     */
    public boolean resizeWithAspectRatio(String imagePath, int maxWidth, int maxHeight) {
        try {
            File inputFile = new File(imagePath);
            BufferedImage originalImage = ImageIO.read(inputFile);

            if (originalImage == null) {
                return false;
            }

            // Calculate new dimensions while maintaining aspect ratio
            int originalWidth = originalImage.getWidth();
            int originalHeight = originalImage.getHeight();

            double widthRatio = (double) maxWidth / originalWidth;
            double heightRatio = (double) maxHeight / originalHeight;
            double ratio = Math.min(widthRatio, heightRatio);

            int newWidth = (int) (originalWidth * ratio);
            int newHeight = (int) (originalHeight * ratio);

            // Use main resize function
            return resizeAndReplaceImage(imagePath, newWidth, newHeight);

        } catch (IOException e) {
            System.err.println("Error processing image: " + e.getMessage());
            return false;
        }
    }

    /**
     * Main convenience method for easy use
     * @param imagePath Image file path
     * @return Operation result
     */
    public boolean processImage(String imagePath) {
        // Default resize values
        return resizeWithAspectRatio(imagePath, 800, 600);
    }

    /**
     * Calculates SHA-256 hash of an image and saves it with hash as filename
     * @param imagePath Full path to the image file
     * @return SHA-256 hash string if successful, null otherwise
     */
    public String calculateImageHashAndSave(String imagePath) {
        try {
            File imageFile = new File(imagePath);

            if (!imageFile.exists()) {
                System.err.println("Image file not found: " + imagePath);
                return null;
            }

            // Calculate SHA-256 hash of the image file
            String sha256Hash = calculateSHA256(imageFile);

            if (sha256Hash == null) {
                System.err.println("Failed to calculate hash for: " + imagePath);
                return null;
            }

            // Get file extension and directory
            String extension = getFileExtension(imagePath);
            File directory = imageFile.getParentFile();

            // Create new file with hash as name
            String newFileName = sha256Hash + "." + extension;
            File newFile = new File(directory, newFileName);

            // Copy using try-with-resources
            try (FileInputStream fis = new FileInputStream(imageFile);
                 FileOutputStream fos = new FileOutputStream(newFile)) {

                byte[] buffer = new byte[1024];
                int length;
                while ((length = fis.read(buffer)) > 0) {
                    fos.write(buffer, 0, length);
                }
            }

            System.out.println("Image saved with hash name: " + newFile.getAbsolutePath());
            return sha256Hash;

        } catch (Exception e) {
            System.err.println("Error processing image hash: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Processes image and returns file_tbl object
     * @param imagePath Full path to the image file
     * @param uploadPath Base upload path for server storage
     * @return file_tbl object or null if failed
     */
    public file_tbl processImageAndGetFileTbl(String imagePath, String uploadPath) {
        try {
            File imageFile = new File(imagePath);

            if (!imageFile.exists()) {
                System.err.println("Image file not found: " + imagePath);
                return null;
            }

            // Calculate hash
            String fileHash = calculateSHA256(imageFile);
            if (fileHash == null) {
                return null;
            }

            // Get file info
            String fileExtension = getFileExtension(imagePath);
            String fileSize = String.valueOf(imageFile.length());
            String currentTime = getCurrentDateTime();

            // Create new filename with hash
            String newFileName = fileHash + "." + fileExtension;
            String serverFilePath = uploadPath + "/" + newFileName;

            // Copy file to upload path
            File serverFile = new File(serverFilePath);
            try (FileInputStream fis = new FileInputStream(imageFile);
                 FileOutputStream fos = new FileOutputStream(serverFile)) {

                byte[] buffer = new byte[1024];
                int length;
                while ((length = fis.read(buffer)) > 0) {
                    fos.write(buffer, 0, length);
                }
            }

            // Create and return file_tbl object
            return new file_tbl(
                    newFileName,              // file_name
                    imagePath,                // file_address (original path)
                    serverFilePath,           // file_address_server
                    "image",                  // file_type
                    fileExtension,            // file_extention
                    fileSize,                 // file_size
                    fileHash,                 // file_hash
                    currentTime               // file_date_time
            );

        } catch (Exception e) {
            System.err.println("Error processing image for file_tbl: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Resizes image and returns file_tbl object
     * @param imagePath Full path to the image file
     * @param uploadPath Base upload path for server storage
     * @param maxWidth Maximum width for resizing
     * @param maxHeight Maximum height for resizing
     * @return file_tbl object or null if failed
     */
    public file_tbl resizeImageAndGetFileTbl(String imagePath, String uploadPath, int maxWidth, int maxHeight) {
        try {
            // First resize the image
            boolean resizeSuccess = resizeWithAspectRatio(imagePath, maxWidth, maxHeight);
            if (!resizeSuccess) {
                return null;
            }

            // Then process and get file_tbl
            return processImageAndGetFileTbl(imagePath, uploadPath);

        } catch (Exception e) {
            System.err.println("Error resizing image for file_tbl: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Processes image with default resize and returns file_tbl object
     * @param imagePath Full path to the image file
     * @param uploadPath Base upload path for server storage
     * @return file_tbl object or null if failed
     */
    public file_tbl processImageWithDefaultResize(String imagePath, String uploadPath) {
        return resizeImageAndGetFileTbl(imagePath, uploadPath, 800, 600);
    }

    /**
     * Alternative method that returns both hash and file path
     * @param imagePath Full path to the image file
     * @return Array containing [hash, newFilePath] or null if failed
     */
    public String[] getImageHashAndPath(String imagePath) {
        try {
            File imageFile = new File(imagePath);

            if (!imageFile.exists()) {
                System.err.println("Image file not found: " + imagePath);
                return null;
            }

            String sha256Hash = calculateSHA256(imageFile);

            if (sha256Hash == null) {
                return null;
            }

            String extension = getFileExtension(imagePath);
            File directory = imageFile.getParentFile();
            String newFileName = sha256Hash + "." + extension;
            File newFile = new File(directory, newFileName);

            return new String[]{sha256Hash, newFile.getAbsolutePath()};

        } catch (Exception e) {
            System.err.println("Error getting image hash and path: " + e.getMessage());
            return null;
        }
    }

    /**
     * Calculates SHA-256 hash of a file
     * @param file File to calculate hash for
     * @return SHA-256 hash string
     */
    private String calculateSHA256(File file) {
        try (FileInputStream fis = new FileInputStream(file)) {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] byteArray = new byte[1024];
            int bytesCount;

            while ((bytesCount = fis.read(byteArray)) != -1) {
                digest.update(byteArray, 0, bytesCount);
            }

            byte[] hashBytes = digest.digest();

            // Convert byte array to hexadecimal string
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            System.err.println("SHA-256 algorithm not available: " + e.getMessage());
            return null;
        } catch (IOException e) {
            System.err.println("Error reading file for hash calculation: " + e.getMessage());
            return null;
        }
    }

    /**
     * Helper method to extract file extension
     * @param fileName File name
     * @return File extension
     */
    private String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex > 0) {
            return fileName.substring(lastDotIndex + 1).toLowerCase();
        }
        return "jpg"; // Default format
    }

    /**
     * Helper method to get current date time as string
     * @return Current date time string
     */
    private String getCurrentDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.now().format(formatter);
    }
}