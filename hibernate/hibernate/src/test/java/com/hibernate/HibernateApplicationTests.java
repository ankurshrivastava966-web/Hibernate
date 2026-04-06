package com.hibernate;

import com.hibernate.entity.Students;
import com.hibernate.repository.StudentsRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

@SpringBootTest
class HibernateApplicationTests {

    @Autowired
    private StudentsRepository studentsRepository;

    @Test
    void saveStudents() {
        Students stu = new Students();

        stu.setName("stallin");
        stu.setEmailId("stallin@gmail.com");
        stu.setMobile("9656471312");

        studentsRepository.save(stu);
    }

    @Test
    void getStudents() {
        Students stu = studentsRepository.findById(2L).get();
        System.out.println(stu.getId());
        System.out.println(stu.getName());
        System.out.println(stu.getEmailId());
        System.out.println(stu.getMobile());
    }

    @Test
    void count() {
        long count = studentsRepository.count();
        System.out.println(count);

    }

    @Test
    void deleteRecord() {
        studentsRepository.deleteById(3L);
    }

    @Test
    void findById() {
        Optional<Students> stu = studentsRepository.findById(1L);
        if (stu.isPresent()) {
            Students s = stu.get();
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        } else {
            System.out.println("no record found");
        }
    }

    @Test
    void findByEmailId() {
        Optional<Students> stu = studentsRepository.findByEmailId("adam@gmail.com");
        if (stu.isPresent()) {
            Students s = stu.get();
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        } else {
            System.out.println("no record found");
        }
    }

    @Test
    void findByMobile() {
        Optional<Students> stu = studentsRepository.findByMobile("6789969452");
        if (stu.isPresent()) {
            Students s = stu.get();
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        } else {
            System.out.println("no record found");
        }
    }

    @Test
    void existsEmail() {
        boolean result = studentsRepository.existsByEmailId("mike@gmail.com");
        System.out.println(result);
    }

    @Test
    void countByEmail() {
        long l = studentsRepository.countByEmailId("adam@gmail.com");
        System.out.println(l);
    }

    @Test
    void findByNameContaining() {
        List<Students> stu = studentsRepository.findByNameContaining("a");
        for (Students s : stu) {
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        }
    }

    @Test
    void findByNameStartingWith() {
        List<Students> stu = studentsRepository.findByNameStartingWith("m");
        for (Students s : stu) {
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        }
    }

    @Test
    void findByNameEndingWith() {
        List<Students> stu = studentsRepository.findByNameEndingWith("m");
        for (Students s : stu) {
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        }
    }

    @Test
    void searchByEmailId() {
        Optional<Students> stu = studentsRepository.searchByEmailId("mike@gmail.com");
        if (stu.isPresent()) {
            Students s = stu.get();
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        } else {
            System.out.println("no record found");
        }
    }

    @Test
    void searchByMobile() {
        Optional<Students> stu = studentsRepository.searchByMobile("0987654321");
        if (stu.isPresent()) {
            Students s = stu.get();
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        } else {
            System.out.println("no record found");
        }
    }

    @Test
    void searchByEmailIdAndMobile() {
        Optional<Students> stu = studentsRepository.searchByEmailIdAndMobile("adam@gmail.com", "6789969454");
        if (stu.isPresent()) {
            Students s = stu.get();
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        } else {
            System.out.println("no record found");
        }
    }

    @Test
    void searchByEmailIdOrMobile() {
        List<Students> stu = studentsRepository.searchByEmailIdOrMobile("adam@gmail.com", "9089565569");
        for (Students s : stu) {
            System.out.println(s.getName());
        }
    }


    @Test
    void findByEmailIdUsingSql() {
        Optional<Students> stu = studentsRepository.findByEmailIdUsingSql("mike@gmail.com");
        if (stu.isPresent()) {
            Students s = stu.get();
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        } else {
            System.out.println("no record found");
        }
    }

    @Test
    void findByMobileUsingSql() {
        Optional<Students> stu = studentsRepository.findByMobileUsingSql("6789969454");
        if (stu.isPresent()) {
            Students s = stu.get();
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        } else {
            System.out.println("no record found");
        }
    }

    @Test
    void findByEmailIdAndMobileUsingSql() {
        Optional<Students> stu = studentsRepository.findByEmailIdAndMobile("mike@gmail.com", "9089565569");
        if (stu.isPresent()) {
            Students s = stu.get();
            System.out.println(s.getId());
            System.out.println(s.getName());
            System.out.println(s.getEmailId());
            System.out.println(s.getMobile());
        } else {
            System.out.println("no record found");
        }
    }


}
