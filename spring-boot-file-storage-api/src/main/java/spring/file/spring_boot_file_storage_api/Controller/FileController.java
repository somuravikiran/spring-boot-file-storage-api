package spring.file.spring_boot_file_storage_api.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import spring.file.spring_boot_file_storage_api.DTO.UploadFileResponse;
import spring.file.spring_boot_file_storage_api.Service.FileStorageService;


@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileStorageService fileStorageService;

    public FileController(FileStorageService fileStorageService){
        this.fileStorageService=fileStorageService;
    }

    @PostMapping("/upload")
    public UploadFileResponse uploadFile(@RequestParam("file") MultipartFile file){
        String fileName=fileStorageService.storeFile(file);
        String downloadUri= ServletUriComponentsBuilder.fromCurrentContextPath().path("/api/files").path(fileName).toUriString();
        return new UploadFileResponse(
                fileName,
                downloadUri,
                file.getContentType(),
                file.getSize()
        );
    }

    @GetMapping("/{fileName:.+}")
    public ResponseEntity<Resource>downloadFile(@PathVariable String fileName, HttpServletRequest request){
        Resource resource=fileStorageService.loadFile(fileName);

        String contentType;
        try{
            contentType=request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
        }
        catch (IOException ex){
            contentType ="application/octet-stream";
        }
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=\""+resource.getFilename()+"\"").body(resource);
    }
}
