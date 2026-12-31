import java.util.ArrayList;
import java.util.List;

public class TenantRepositoryImpl implements TenantRepository {

    private List<Tenant> tenants = new ArrayList<>();

    @Override
    public void save(Tenant tenant) {
        tenants.add(tenant);
    }

    @Override
    public Tenant findById(int tenantId) {

        for (Tenant tenant : tenants) {

            if (tenant.getTenantId() == tenantId) {
                return tenant;
            }
        }

        return null;
    }
}
