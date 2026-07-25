package decorator;

public class HeaderDecorator extends ReportDecorator {
    private String headerText;

    public HeaderDecorator(Report decoratedReport, String headerText) {
        super(decoratedReport);
        this.headerText = headerText;
    }

    @Override
    public String generate() {
        return "📌 HEADER: " + headerText + "\n" + super.generate();
    }
}