package kmc.expenseservice.ExpenseCategory;

import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name="booking.expense_categories")
public class Expense {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private String description;
        private int sort_order;
        private OffsetDateTime inserted_at;
        private OffsetDateTime updated_at;

    public Expense() {
    }

    public Expense(Long id, String name, String description, int sort_order, OffsetDateTime inserted_at, OffsetDateTime updated_at) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.sort_order = sort_order;
            this.inserted_at = inserted_at;
            this.updated_at = updated_at;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public int getSort_order() {
            return sort_order;
        }

        public void setSort_order(int sort_order) {
            this.sort_order = sort_order;
        }

        public OffsetDateTime getInserted_at() {
            return inserted_at;
        }

        public void setInserted_at(OffsetDateTime inserted_at) {
            this.inserted_at = inserted_at;
        }

        public OffsetDateTime getUpdated_at() {
            return updated_at;
        }

        public void setUpdated_at(OffsetDateTime updated_at) {
            this.updated_at = updated_at;
        }
    }


