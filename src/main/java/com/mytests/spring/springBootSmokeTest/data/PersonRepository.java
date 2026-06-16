package com.mytests.spring.springBootSmokeTest.data;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface PersonRepository extends CrudRepository<Person, Integer>
{

    List<Person> findAll();

    @Query("select e from Person e where e.lastname = :lname")
    List<Person> customByNameQuery(@Param("lname") String arg);

    List<Person> findByAgeGreaterThan(int age);

    @Query("""
            select e
            from Person e
            where e.age < :age
            and e.lastname = :lname""")
    List<Person> findByAgeLessThanAndLastName(@Param("age") int ageIsLessThan, @Param("lname") String lname);

    @Query("select e from Person e " + "where e.firstname = 'john' " + "and e.lastname = 'doe'")
    List<Person> findDD();

    List<Person> getPersonByLastnameAndFirstname(String lastname, String firstname, Sort sort);
    // named native with conventional name
    List<Person> findByAge(int age);
    // named jpa with non-conventional name
    List<Person> myNamedQuery(String ln);

    @Query(value = "select * from person where lastname = 'doe'", nativeQuery = true)
    List<Person> someNativeQuery();
}
