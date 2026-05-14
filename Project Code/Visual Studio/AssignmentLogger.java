package digitalstream_Ltd;

//--------------------------------------------------------------
// LOG OBSERVER
//--------------------------------------------------------------
class AssignmentLogger implements SegmentObserver {
    @Override
    public void update(String msg) {
        System.out.println("[OBSERVER] " + msg);
    }
}
