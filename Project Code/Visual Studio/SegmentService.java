package digitalstream_Ltd;

//--------------------------------------------------------------
// PROXY INTERFACE FOR SEGMENT PERSISTENCE
//--------------------------------------------------------------
interface SegmentService {
    void saveSegment(AudienceSegment s);
    AudienceSegment findSegment(String code);
}
