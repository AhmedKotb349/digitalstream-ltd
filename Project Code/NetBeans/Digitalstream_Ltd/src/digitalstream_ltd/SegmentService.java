package digitalstream_ltd;

//--------------------------------------------------------------
// SEGMENT SERVICE INTERFACE
//--------------------------------------------------------------
interface SegmentService {
    void saveSegment(AudienceSegment s);
    AudienceSegment findSegment(String code);
}
