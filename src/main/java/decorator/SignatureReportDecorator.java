package decorator;

public class SignatureReportDecorator extends ReportDecorator {
    private String signatory;

    public SignatureReportDecorator(Report decoratedReport, String signatory) {
        super(decoratedReport);
        this.signatory = signatory;
    }

    @Override
    public String generate() {
        return "✍️ [SIGNED] " + super.generate() + "\n   [Signed by: " + signatory + "]";
    }
}