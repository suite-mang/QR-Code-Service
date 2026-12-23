package qrcodeapi;

import com.google.zxing.WriterException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
public class QRCodeController {
    private final QRCodeService qrCodeService;

    public QRCodeController(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping("/api/health")
    public ResponseEntity<?> health() {
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    /***@GetMapping("/api/qrcode")
    public ResponseEntity<byte[]> qrcode() throws IOException {
        return ResponseEntity
                .ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(qrCodeService.createImage());
    }**/
    @GetMapping("/api/qrcode")
    public ResponseEntity<?> getSize(
            @RequestParam(defaultValue = "L") String correction,
            @RequestParam String contents,
            @RequestParam(defaultValue = "250") Integer size,
            @RequestParam(defaultValue = "png") String type)throws IOException, WriterException {


        if(contents.isBlank()|| contents.isEmpty()){
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("error", "Contents cannot be null or blank"));
        }
        if(size  <150 || size > 350) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("error", "Image size must be between 150 and 350 pixels"));
        }
        if (!List.of("L", "M", "Q", "H").contains(correction)) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("error", "Permitted error correction levels are L, M, Q, H"));
        }
        if(!List.of("png", "jpeg", "gif").contains(type)){
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("error", "Only png, jpeg and gif image types are supported"));
        }
        return ResponseEntity
                .ok()
                .contentType(MediaType.parseMediaType("image/" + type))
                .body(qrCodeService.createImage( correction, contents, size, type));

    }

}
