package qrcodeapi;

import com.google.zxing.EncodeHintType;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;


@Service
public class QRCodeService {

    public byte[] createImage(String correction,String contents, int size, String type) throws IOException, WriterException {
        /**BufferedImage image = new BufferedImage(size,size, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, size, size);
        //g.setColor(Color.RED);
        //g.fillRect(50, 50, 100, 100);
        g.dispose();**/
        QRCodeWriter writer = new QRCodeWriter();
        Map<EncodeHintType, ?> hints = Map.of(
                EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.valueOf(correction));
        BitMatrix bitMatrix = writer.encode(contents, BarcodeFormat.QR_CODE, size, size, hints);
        BufferedImage image = MatrixToImageWriter.toBufferedImage(bitMatrix);

        try (var baos = new ByteArrayOutputStream()) {
            ImageIO.write(image, type, baos);
            return baos.toByteArray();
        }
    }
}
