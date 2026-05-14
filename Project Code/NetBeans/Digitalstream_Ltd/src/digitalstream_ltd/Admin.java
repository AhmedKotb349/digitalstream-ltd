package digitalstream_ltd;

//--------------------------------------------------------------
// ADMIN CLASS (AS IN YOUR CLASS DIAGRAM, SLIGHTLY FIXED)
//--------------------------------------------------------------
class Admin {
    private String adminId;
    private String name;
    private String password;

    public Admin(String adminId, String name, String password) {
        this.adminId = adminId;
        this.name = name;
        this.password = password;
    }

    public String getAdminId() {
        return adminId;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public boolean login(String id, String pass) {
        return this.adminId.equals(id) && this.password.equals(pass);
    }
}
