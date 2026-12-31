public interface TenantRepository {

    void save(Tenant tenant);

    Tenant findById(int tenantId);
}
