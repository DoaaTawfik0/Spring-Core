package com.doaatawfik.repo;

import com.doaatawfik.utility.StudentUtility;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
    private final StudentUtility utility;

    public StudentRepository(StudentUtility utility) {
        this.utility = utility;
    }

    public StudentUtility getUtility() {
        return utility;
    }
}
