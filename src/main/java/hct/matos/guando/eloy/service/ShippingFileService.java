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
import java.math.BigDecimal;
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
    private static final String HEADER = "trackingCode,senderName,recipientName,recipientDoc,contactNumber,packageWeight,serviceType,department,province,district,deliveryAddress,shipmentStatus";

    public ShippingFileService(ShippingRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public int importCsv(MultipartFile file) throws IOException {
        if (file.isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El archivo está vacío");
        List<Shipping> shippings = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String header = reader.readLine();
            if (header == null || !header.replace("\uFEFF", "").trim().equalsIgnoreCase(HEADER))
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cabecera esperada: " + HEADER);
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] columns = line.split(",", -1);
                if (columns.length != 12) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fila CSV inválida: " + line);
                try {
                    Shipping shipping = new Shipping();
                    shipping.setTrackingCode(columns[0].trim());
                    shipping.setSenderName(columns[1].trim());
                    shipping.setRecipientName(columns[2].trim());
                    shipping.setRecipientDoc(columns[3].trim());
                    shipping.setContactNumber(columns[4].trim());
                    shipping.setPackageWeight(new BigDecimal(columns[5].trim()));
                    shipping.setServiceType(columns[6].trim());
                    shipping.setDepartment(columns[7].trim());
                    shipping.setProvince(columns[8].trim());
                    shipping.setDistrict(columns[9].trim());
                    shipping.setDeliveryAddress(columns[10].trim());
                    shipping.setShipmentStatus(columns[11].trim());
                    shippings.add(shipping);
                } catch (NumberFormatException exception) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Número inválido en fila CSV: " + line);
                }
            }
        }
        if (shippings.size() < 10) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El CSV debe contener al menos 10 envíos");
        repository.saveAll(shippings);
        return shippings.size();
    }

    public byte[] exportPdf() {
        List<Shipping> shippings = repository.findAll(Sort.by(Sort.Direction.DESC, "registrationDate"));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, output);
            document.open();
            Paragraph title = new Paragraph("Reporte de envíos");
            title.setSpacingAfter(16f);
            document.add(title);
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.getDefaultCell().setPadding(5f);
            for (String heading : List.of("ID", "Seguimiento", "Destinatario", "Estado")) table.addCell(heading);
            for (Shipping shipping : shippings) {
                table.addCell(shipping.getId().toString());
                table.addCell(shipping.getTrackingCode());
                table.addCell(shipping.getRecipientName());
                table.addCell(shipping.getShipmentStatus());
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
        List<Shipping> shippings = repository.findAll(Sort.by(Sort.Direction.DESC, "registrationDate"));
        try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Envíos");
            String[] headings = { "ID", "Seguimiento", "Remitente", "Destinatario", "Documento", "Teléfono", "Peso kg", "Servicio", "Departamento", "Provincia", "Distrito", "Dirección", "Estado", "Registro", "Activo" };
            Row header = sheet.createRow(0);
            for (int i = 0; i < headings.length; i++) header.createCell(i).setCellValue(headings[i]);
            for (int index = 0; index < shippings.size(); index++) {
                Shipping s = shippings.get(index);
                Row row = sheet.createRow(index + 1);
                String[] values = { String.valueOf(s.getId()), s.getTrackingCode(), s.getSenderName(),
                    s.getRecipientName(), s.getRecipientDoc(), s.getContactNumber(),
                    s.getPackageWeight().toString(), s.getServiceType(), s.getDepartment(),
                    s.getProvince(), s.getDistrict(),
                    s.getDeliveryAddress(), s.getShipmentStatus(), s.getRegistrationDate().toString(),
                    s.isActive() ? "Sí" : "No" };
                for (int i = 0; i < values.length; i++) row.createCell(i).setCellValue(values[i]);
            }
            for (int i = 0; i < headings.length; i++) sheet.autoSizeColumn(i);
            workbook.write(output);
            return output.toByteArray();
        }
    }
}
