package university.model;

public class Student extends Person  {



    public Student(int id, String name) {
        super(id, name);

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}