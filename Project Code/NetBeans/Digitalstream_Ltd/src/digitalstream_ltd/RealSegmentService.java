package digitalstream_ltd;

import java.util.*;

//--------------------------------------------------------------
// REAL SERVICE (BACKEND)
//--------------------------------------------------------------
class RealSegmentService implements SegmentService {

    private Map<String, AudienceSegment> storage = new HashMap<>();

    @Override
    public void saveSegment(AudienceSegment s) {
        storage.put(s.getSegmentCode(), s);
    }

    @Override
    public AudienceSegment findSegment(String code) {
        return storage.get(code);
    }
}
