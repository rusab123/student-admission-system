package decorator;

public class FooterDecorator extends ReportDecorator {
    private String footerText;

    public FooterDecorator(Report decoratedReport, String footerText) {
        super(decoratedReport);
        this.footerText = footerText;
    }

    @Override
    public String generate() {
        return super.generate() + "\n   [Footer: " + footerText + "]";
    }
}