package hct.matos.guando.eloy.service;


import hct.matos.guando.eloy.model.Shipping;
import hct.matos.guando.eloy.repository.ShippingRepository;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ShippingFileService {
    private final ShippingRepository repository;

    public ShippingFileService(ShippingRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public int importCsv(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El archivo está vacío");
        }
        List<Shipping> shippings = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String header = reader.readLine();
            if (header == null || !header.replace("\uFEFF", "").trim().equalsIgnoreCase("product_id,trackingCode, senderName,recipientName,recipientDoc,contactNumber,packageWeight,serviceType,ubiEntrega,deliveryAddress,shipmentStatus,registrationDate,registrationStatus")) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cabecera esperada: product_id,trackingCode, senderName,recipientName,recipientDoc,contactNumber,packageWeight,serviceType,ubiEntrega,deliveryAddress,shipmentStatus,registrationDate,registrationStatus");
            }
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank())
                    continue;
                String[] columns = line.split(",", -1);
                if (columns.length != 13 || columns[0].isBlank()
                        || columns[0].trim().length() > 120 || columns[1].trim().length() > 300) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fila CSV inválida: " + line);
                }
                Shipping shipping = new Shipping();
                shipping.setShipping_id(null);
                shipping.setActive(true);
                shippings.add(shipping);
            }
        }
        if (shippings.size() < 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El CSV debe contener al menos 10 envíos");
        }
        repository.saveAll(shippings);
        return shippings.size();
    }

    public byte[] exportPdf() {
        List<Shipping> shippings = repository.findAll(Sort.by("id"));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, output);
            document.open();
            document.add(new Paragraph("Reporte de envíos"));
            PdfPTable table = new PdfPTable(4);
            for (String heading : List.of("Product ID", "Código de Seguimiento", "Dirección de Entrega", "Activo"))
                table.addCell(heading);
            for (Shipping shipping : shippings) {
                table.addCell(shipping.getShipping_id().toString());
                table.addCell(shipping.getTrackingCode());
                table.addCell(shipping.getDeliveryAddress() == null ? "" : shipping.getDeliveryAddress());
                table.addCell(shipping.isActive() ? "Si" : "No");
            }
            document.add(table);
        } catch (DocumentException exception) {
            throw new IllegalStateException("No se pudo crear el PDF", exception);
        } finally {
            document.close();
        }
        return output.toByteArray();
    }

    public byte[] exportExcel() throws IOException {
        List<Shipping> shippings = repository.findAll(Sort.by("id"));
        try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Envíos");
            Row header = sheet.createRow(0);
            String[] headings = { "ID", "Código de Seguimiento", "Dirección de Entrega", "Activo" };
            for (int column = 0; column < headings.length; column++) {
                header.createCell(column).setCellValue(headings[column]);
            }
            for (int index = 0; index < shippings.size(); index++) {
                Shipping shipping = shippings.get(index);
                Row row = sheet.createRow(index + 1);
                row.createCell(0).setCellValue(shipping.getShipping_id());
                row.createCell(1).setCellValue(shipping.getTrackingCode());
                row.createCell(2).setCellValue(shipping.getDeliveryAddress() == null ? "" : shipping.getDeliveryAddress());
                row.createCell(3).setCellValue(shipping.isActive() ? "Sí" : "No");
                row.createCell(4).setCellValue(shipping.getRegistrationDate() == null ? "" : shipping.getRegistrationDate().toString());
                row.createCell(5).setCellValue(shipping.getRegistrationStatus() == null ? "" : shipping.getRegistrationStatus());
                row.createCell(6).setCellValue(shipping.getShipmentStatus() == null ? "" : shipping.getShipmentStatus());
                row.createCell(7).setCellValue(shipping.getServiceType() == null ? "" : shipping.getServiceType());
                row.createCell(8).setCellValue(shipping.getUbiEntrega() == null ? "" : shipping.getUbiEntrega());
                row.createCell(9).setCellValue(shipping.getSenderName() == null ? "" : shipping.getSenderName());
                row.createCell(10).setCellValue(shipping.getRecipientName() == null ? "" : shipping.getRecipientName());
                row.createCell(11).setCellValue(shipping.getRecipientDoc() == null ? "" : shipping.getRecipientDoc().toString());
                row.createCell(12).setCellValue(shipping.getContactNumber() == null ? "" : shipping.getContactNumber().toString());
                row.createCell(13).setCellValue(shipping.getPackageWeight() == null ? "" : shipping.getPackageWeight().toString());
                row.createCell(14).setCellValue(shipping.getProduct_id() == null ? "" : shipping.getProduct_id().toString());
            }
            for (int column = 0; column < headings.length; column++)
                sheet.autoSizeColumn(column);
            workbook.write(output);
            return output.toByteArray();
        }
    }
}
