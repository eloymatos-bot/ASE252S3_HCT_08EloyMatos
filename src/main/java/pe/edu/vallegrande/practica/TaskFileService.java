package pe.edu.vallegrande.practica;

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
public class TaskFileService {
    private final TaskRepository repository;

    public TaskFileService(TaskRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public int importCsv(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El archivo está vacío");
        }
        List<Task> tasks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String header = reader.readLine();
            if (header == null || !header.replace("\uFEFF", "").trim().equalsIgnoreCase("title,description")) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cabecera esperada: title,description");
            }
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] columns = line.split(",", -1);
                if (columns.length != 2 || columns[0].isBlank()
                        || columns[0].trim().length() > 120 || columns[1].trim().length() > 300) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fila CSV inválida: " + line);
                }
                Task task = new Task();
                task.setTitle(columns[0].trim());
                task.setDescription(columns[1].trim());
                tasks.add(task);
            }
        }
        if (tasks.size() < 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El CSV debe contener al menos 10 tareas");
        }
        repository.saveAll(tasks);
        return tasks.size();
    }

    public byte[] exportPdf() {
        List<Task> tasks = repository.findAll(Sort.by("id"));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, output);
            document.open();
            document.add(new Paragraph("Reporte de tareas"));
            PdfPTable table = new PdfPTable(4);
            for (String heading : List.of("ID", "Titulo", "Descripcion", "Activo")) table.addCell(heading);
            for (Task task : tasks) {
                table.addCell(task.getId().toString());
                table.addCell(task.getTitle());
                table.addCell(task.getDescription() == null ? "" : task.getDescription());
                table.addCell(task.isActive() ? "Si" : "No");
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
        List<Task> tasks = repository.findAll(Sort.by("id"));
        try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Tareas");
            Row header = sheet.createRow(0);
            String[] headings = {"ID", "Título", "Descripción", "Activo"};
            for (int column = 0; column < headings.length; column++) {
                header.createCell(column).setCellValue(headings[column]);
            }
            for (int index = 0; index < tasks.size(); index++) {
                Task task = tasks.get(index);
                Row row = sheet.createRow(index + 1);
                row.createCell(0).setCellValue(task.getId());
                row.createCell(1).setCellValue(task.getTitle());
                row.createCell(2).setCellValue(task.getDescription() == null ? "" : task.getDescription());
                row.createCell(3).setCellValue(task.isActive() ? "Sí" : "No");
            }
            for (int column = 0; column < headings.length; column++) sheet.autoSizeColumn(column);
            workbook.write(output);
            return output.toByteArray();
        }
    }
}
