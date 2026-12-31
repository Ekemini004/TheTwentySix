public class Tenant {

    private int tenantId;
    private String name;
    private String email;

    public Tenant(int tenantId, String name, String email) {
        this.tenantId = tenantId;
        this.name = name;
        this.email = email;
    }

    public int getTenantId() {
        return tenantId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
