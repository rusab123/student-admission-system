package decorator;

public class PDFReportDecorator extends ReportDecorator {

    public PDFReportDecorator(Report decoratedReport) {
        super(decoratedReport);
    }

    @Override
    public String generate() {
        return "📄 [PDF] " + super.generate() + "\n   [PDF Format Applied]";
    }
}