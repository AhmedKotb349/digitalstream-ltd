package digitalstream_ltd;

//--------------------------------------------------------------
// ASSIGNMENT LOGGER (OBSERVER IMPLEMENTATION)
//--------------------------------------------------------------
class AssignmentLogger implements SegmentObserver {

    @Override
    public void update(String message) {
        System.out.println("[LOG] " + message);
    }
}
