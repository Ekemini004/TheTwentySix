import java.util.HashMap;
import java.util.Map;

public class TenantRepositoryImpl implements TenantRepository {

    private Map<Integer, Tenant> tenants = new HashMap<>();

    @Override
    public void save(Tenant tenant) {

        int tenantId = tenant.getTenantId();

        if (tenants.containsKey(tenantId)) {
            throw new IllegalArgumentException(
                    "Tenant ID already exists"
            );
        }

        tenants.put(tenantId, tenant);
    }

    @Override
    public Tenant findById(int tenantId) {
        return tenants.get(tenantId);
    }
}
