package za.co.kmc.expensetracker.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "expense_periods")
public class ExpensePeriod extends BaseEntity {

    @Column(nullable = false, length = 100)
    private String label;

    @Column(name = "start_date", nullable = false)
    private OffsetDateTime startDate;

    @Column(name = "end_date", nullable = false)
    private OffsetDateTime endDate;

    @Column(name = "is_closed", nullable = false)
    private Boolean isClosed = false;
}