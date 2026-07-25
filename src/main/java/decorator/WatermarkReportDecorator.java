package decorator;

public class WatermarkReportDecorator extends ReportDecorator {
    private String watermarkText;

    public WatermarkReportDecorator(Report decoratedReport, String watermarkText) {
        super(decoratedReport);
        this.watermarkText = watermarkText;
    }

    @Override
    public String generate() {
        return "💧 [WATERMARK] " + super.generate() + "\n   [Watermark: " + watermarkText + "]";
    }
}