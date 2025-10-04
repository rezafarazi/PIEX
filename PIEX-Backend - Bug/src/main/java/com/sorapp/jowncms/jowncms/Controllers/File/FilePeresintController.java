package com.sorapp.jowncms.jowncms.Controllers.File;

import com.sorapp.jowncms.jowncms.Service.File.File_Service;
//import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

@RequestMapping("/Files")
@Controller
public class FilePeresintController
{


    @Autowired
    File_Service Files_Service;



    //Display file start
    @RequestMapping(value = "/{file_hash}")
    public ResponseEntity<Resource> FileResponse(@PathVariable String file_hash) throws FileNotFoundException
    {
        File file = new File(Files_Service.GetFileByHash(file_hash).getFile_address_server());

        InputStreamResource resource = new InputStreamResource(new FileInputStream(file.getAbsoluteFile()));

        return ResponseEntity.ok()
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
    //Display file end


    @RequestMapping(value = "/s/{file_hash}")
    public ResponseEntity<Resource> ShowFileResponse(@PathVariable String file_hash) throws FileNotFoundException, java.io.IOException
    {
        File file = new File(Files_Service.GetFileByHash(file_hash).getFile_address_server());

        // Get the file name to detect extension
        String fileName = file.getName();
        String fileExtension = getFileExtension(fileName);

        // Detect content type
        MediaType mediaType = detectMediaType(fileExtension);

        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

        return ResponseEntity.ok()
                .contentLength(file.length())
                .contentType(mediaType)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"") // ← CRITICAL: Use "inline" not "attachment"
                .body(resource);
    }

    private String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex > 0) {
            return fileName.substring(lastDotIndex + 1).toLowerCase();
        }
        return "";
    }

    private MediaType detectMediaType(String fileExtension) {
        switch (fileExtension) {
            case "pdf":
                return MediaType.APPLICATION_PDF;
            case "jpg":
            case "jpeg":
                return MediaType.IMAGE_JPEG;
            case "png":
                return MediaType.IMAGE_PNG;
            case "gif":
                return MediaType.IMAGE_GIF;
            case "txt":
                return MediaType.TEXT_PLAIN;
            case "html":
            case "htm":
                return MediaType.TEXT_HTML;
            case "xml":
                return MediaType.APPLICATION_XML;
            case "json":
                return MediaType.APPLICATION_JSON;
            default:
                return MediaType.APPLICATION_OCTET_STREAM;
        }
    }

}
