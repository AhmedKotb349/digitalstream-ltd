package digitalstream_Ltd;

//--------------------------------------------------------------
// AUDIENCE SEGMENT CLASS
//--------------------------------------------------------------
class AudienceSegment {
    private String segmentCode;
    private String description;

    public AudienceSegment(String code, String desc) {
        this.segmentCode = code;
        this.description = desc;
    }

    public String getSegmentCode() {
        return segmentCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String d) {
        this.description = d;
    }
}
