package digitalstream_ltd;

//--------------------------------------------------------------
// PROXY WRAPPER
//--------------------------------------------------------------
class SegmentProxy implements SegmentService {

    private RealSegmentService realService;

    public SegmentProxy(RealSegmentService rs) {
        this.realService = rs;
    }

    @Override
    public void saveSegment(AudienceSegment s) {
        System.out.println("[PROXY] Validating before saving segment...");
        realService.saveSegment(s);
    }

    @Override
    public AudienceSegment findSegment(String code) {
        System.out.println("[PROXY] Checking segment...");
        return realService.findSegment(code);
    }
}
