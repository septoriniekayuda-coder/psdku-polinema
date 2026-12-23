package ac.id.polinema.organisasi_backend.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@Service
public class FileStorageService {

    private final Path root;

    public FileStorageService(@Value("${app.upload-dir:uploads}") String uploadDir) {
        this.root = Paths.get(uploadDir).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.root);
        } catch (IOException e) {
            throw new IllegalStateException("Tidak dapat membuat direktori upload: " + this.root, e);
        }
    }

    public Path getRoot() {
        return root;
    }

    public String storeImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(BAD_REQUEST, "File tidak boleh kosong");
        }
        String contentType = file.getContentType();
        if (contentType == null || (!contentType.equals("image/png") && !contentType.equals("image/jpeg"))) {
            throw new ResponseStatusException(BAD_REQUEST, "Hanya file PNG dan JPG yang diperbolehkan");
        }
        long maxBytes = 5L * 1024 * 1024;
        if (file.getSize() > maxBytes) {
            throw new ResponseStatusException(BAD_REQUEST, "Ukuran file maksimal 5MB");
        }
        String originalFileName = StringUtils.cleanPath(file.getOriginalFilename());
        String extension = "";
        int dot = originalFileName.lastIndexOf('.');
        if (dot > 0 && dot < originalFileName.length() - 1) {
            extension = originalFileName.substring(dot);
        }
        String storedName = UUID.randomUUID().toString() + extension;
        Path target = this.root.resolve(storedName).normalize();
        try {
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new ResponseStatusException(BAD_REQUEST, "Gagal menyimpan file: " + e.getMessage());
        }
        return storedName;
    }

    public void delete(Path filePath) {
        try {
            Files.deleteIfExists(filePath);
        } catch (IOException ignored) {}
    }
}
