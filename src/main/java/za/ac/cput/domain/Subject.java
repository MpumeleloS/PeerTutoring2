package za.ac.cput.domain;

import java.util.Objects;

public class Subject {
    private final Long subjectId;
    private final String code;
    private final String name;
    private final String description;
    private final int creditHours;
    private final String department;

    private Subject(Builder builder) {
        this.subjectId = builder.subjectId;
        this.code = builder.code;
        this.name = builder.name;
        this.description = builder.description;
        this.creditHours = builder.creditHours;
        this.department = builder.department;
    }

    public Long getSubjectId() { return subjectId; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getCreditHours() { return creditHours; }
    public String getDepartment() { return department; }

    public static class Builder {
        private Long subjectId;
        private String code;
        private String name;
        private String description;
        private int creditHours;
        private String department;

        public Builder setSubjectId(Long subjectId) {
            this.subjectId = subjectId;
            return this;
        }

        public Builder setCode(String code) {
            this.code = code;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setDescription(String description) {
            this.description = description;
            return this;
        }

        public Builder setCreditHours(int creditHours) {
            this.creditHours = creditHours;
            return this;
        }

        public Builder setDepartment(String department) {
            this.department = department;
            return this;
        }

        public Subject build() {
            if (subjectId == null) throw new IllegalArgumentException("Subject ID required");
            if (code == null || code.isBlank()) throw new IllegalArgumentException("Subject code required");
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Subject name required");
            if (creditHours <= 0) throw new IllegalArgumentException("Credit hours must be positive");
            return new Subject(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Subject subject = (Subject) o;
        return Objects.equals(subjectId, subject.subjectId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subjectId);
    }

    @Override
    public String toString() {
        return "Subject{" +
                "subjectId=" + subjectId +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", creditHours=" + creditHours +
                ", department='" + department + '\'' +
                '}';
    }
}