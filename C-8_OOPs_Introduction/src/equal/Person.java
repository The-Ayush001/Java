package equal;

import java.util.Objects;

public class Person {
    private String name;
    private int age;
    private String id;

    //constructure
    Person(String name, int age, String id){
        this.name = name;
        this.age = age;
        this.id = id;
    }

    // check the equal
    @Override
    public boolean equals(Object obj) {   // {person1.equals (person2)} --> obj = person2
        if(!(obj instanceof Person)){  // instanceof :- check whether an object belongs to a particular class or not.
            return false;
        }
        Person per = (Person) obj;
        return  per.name.equals(name) &&
                per.age == age &&
                per.id.equals(id);
    }

    // Hashcode
    @Override
    public int hashCode() {
        return Objects.hash(name, age, id);
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return this.age;
    }
    public void setId(String id){
        this.id = id;
    }
    public String getId(){
        return this.id;
    }
    // toString method
    public String toString(){
        StringBuilder st = new StringBuilder("Person {");
        st.append("Name:'").append(name).append('\'');
        st.append(", Age:").append(age);
        st.append(", Id:'").append(id).append('\'');
        st.append('}');
        return st.toString();
    }
}
