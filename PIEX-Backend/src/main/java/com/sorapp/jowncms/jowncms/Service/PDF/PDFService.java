package com.sorapp.jowncms.jowncms.Service.PDF;

import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.ByteArrayOutputStream;
import java.util.Map;
import java.util.UUID;

@Service
public class PDFService {
    private final TemplateEngine templateEngine;

    public PDFService(TemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public byte[] generatePdfFromHtmlTemplate(String templateName, Map<String, Object> variables) {
        try {
//            System.out.println("Step 1: Starting PDF generation for template: " + templateName);

            // Render HTML from template
            Context context = new Context();
            context.setVariables(variables);
//            System.out.println("Step 2: Context created with variables: " + variables.keySet());

            String htmlContent = templateEngine.process(templateName, context);
//            System.out.println("Step 3: HTML content generated, length: " + htmlContent.length());

            // Clean and fix HTML for Flying Saucer
            String cleanHtml = cleanHtmlForFlyingSaucer(htmlContent);
//            System.out.println("Step 4: HTML cleaned and prepared");

            // Generate PDF using Flying Saucer
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
//            System.out.println("Step 5: ByteArrayOutputStream created");

            ITextRenderer renderer = new ITextRenderer();
//            System.out.println("Step 6: ITextRenderer created");

            renderer.setDocumentFromString(cleanHtml);
//            System.out.println("Step 7: Document set from string");

            renderer.layout();
//            System.out.println("Step 8: Layout completed");

            renderer.createPDF(baos);
//            System.out.println("Step 9: PDF created");

            renderer.finishPDF();
//            System.out.println("Step 10: PDF finished, size: " + baos.size() + " bytes");

            return baos.toByteArray();

        } catch (Exception e) {
            System.err.println("Error details: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error generating PDF: " + e.getMessage(), e);
        }
    }

    private String cleanHtmlForFlyingSaucer(String html) {
        // Remove existing DOCTYPE if present
        html = html.replaceAll("<!DOCTYPE[^>]*>\\s*", "");

        // Remove Thymeleaf namespace (but keep xmlns for XHTML)
        html = html.replaceAll("xmlns:th=\"[^\"]*\"\\s*", "");

        // Process Thymeleaf attributes (keep content, remove th: attributes)
        html = html.replaceAll("th:text=\"[^\"]*\"", "");

        // Ensure proper XHTML structure
        if (!html.contains("xmlns=\"http://www.w3.org/1999/xhtml\"")) {
            html = html.replaceAll("<html([^>]*)>", "<html xmlns=\"http://www.w3.org/1999/xhtml\"$1>");
        }

        // Add proper XHTML DOCTYPE
        String properDoctype = "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" " +
                "\"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\">\n";

        return properDoctype + html;
    }

    public String generateOneTimeToken() {
        return UUID.randomUUID().toString();
    }
}