package firstclub.com.example.membership.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data
@Document(collection = "user_order_stats")
public class UserOrderStatsEntity {
    @Id
    private String id;
    @Indexed(unique = true)
    private String userId;
    private int orderCount;
    private BigDecimal monthlyOrderValue;
    private List<String> cohortIds;
    private Instant updatedAt;
}
