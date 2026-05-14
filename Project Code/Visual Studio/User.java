package digitalstream_Ltd;

//--------------------------------------------------------------
// USER CLASS
//--------------------------------------------------------------
class User {
    private String userId;
    private String email;
    private String name;
    private String segmentCode;

    public User(String userId, String email, String name) {
        this.userId = userId;
        this.email = email;
        this.name = name;
        this.segmentCode = "NONE";
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setSegmentCode(String code) {
        this.segmentCode = code;
    }

    public String getSegmentCode() {
        return segmentCode;
    }
}
