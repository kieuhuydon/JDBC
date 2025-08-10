package module;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "tb1_Person")
public class Person {
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    private Date dateOfBirth;

    public Person getSpouse() {
        return spouse;
    }

    public void setSpouse(Person spouse) {
        this.spouse = spouse;
    }

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "spouse_id")

    private Person spouse;
    public Person(){

    }

    public Person(String name, Date dateOfBirth, Person spouse){
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.spouse = spouse;
    }

}
