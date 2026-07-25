package decorator;

public class DecoratorDemo {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════");
        System.out.println("  DECORATOR PATTERN DEMO");
        System.out.println("═══════════════════════════════════════════\n");

        // Basic Report
        Report basicReport = new BasicReport("STU001", "John Doe");
        System.out.println("1. Basic Report:");
        System.out.println(basicReport.generate());
        System.out.println();

        // PDF Report
        Report pdfReport = new PDFReportDecorator(basicReport);
        System.out.println("2. PDF Report:");
        System.out.println(pdfReport.generate());
        System.out.println();

        // Watermarked Report
        Report watermarkedReport = new WatermarkReportDecorator(basicReport, "CONFIDENTIAL");
        System.out.println("3. Watermarked Report:");
        System.out.println(watermarkedReport.generate());
        System.out.println();

        // Signed Report
        Report signedReport = new SignatureReportDecorator(basicReport, "Dr. Principal");
        System.out.println("4. Signed Report:");
        System.out.println(signedReport.generate());
        System.out.println();

        // Full Report (Multiple Decorators)
        Report fullReport = new SignatureReportDecorator(
                new WatermarkReportDecorator(
                        new PDFReportDecorator(basicReport),
                        "ACADEMIC YEAR 2026"
                ),
                "Dr. Principal"
        );
        System.out.println("5. Full Report (PDF + Watermark + Signature):");
        System.out.println(fullReport.generate());

        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("  ✅ DECORATOR PATTERN DEMONSTRATED");
        System.out.println("═══════════════════════════════════════════");
    }
}