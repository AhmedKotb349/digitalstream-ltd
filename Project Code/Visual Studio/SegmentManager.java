package digitalstream_Ltd;

import java.util.*;

//--------------------------------------------------------------
// SINGLETON: SEGMENT MANAGER
//--------------------------------------------------------------
class SegmentManager {

    private static SegmentManager instance;

    private SegmentService service;
    private List<SegmentObserver> observers = new ArrayList<>();

    private SegmentManager(SegmentService s) {
        this.service = s;
    }

    public static SegmentManager getInstance(SegmentService s) {
        if (instance == null) {
            instance = new SegmentManager(s);
        }
        return instance;
    }

    public void registerObserver(SegmentObserver o) {
        observers.add(o);
    }

    private void notifyAllObservers(String msg) {
        for (SegmentObserver o : observers)
            o.update(msg);
    }

    public void createSegment(String code, String desc) {
        AudienceSegment seg = new AudienceSegment(code, desc);
        service.saveSegment(seg);
        notifyAllObservers("New segment created: " + code);
    }

    public void assignUserToSegment(User u, String segmentCode) {
        AudienceSegment seg = service.findSegment(segmentCode);
        if (seg == null) {
            System.out.println("Segment does not exist.");
            return;
        }
        u.setSegmentCode(segmentCode);
        notifyAllObservers("User " + u.getName() + " assigned to segment " + segmentCode);
    }

    public void editSegmentDescription(String code, String newDesc) {
        AudienceSegment seg = service.findSegment(code);
        if (seg == null) {
            System.out.println("Segment does not exist.");
            return;
        }
        seg.setDescription(newDesc);
        notifyAllObservers("Segment " + code + " description updated.");
    }
}
