public class Agent {
    private int Agent_id;
    private static int id_gen = 1;
    private String name;
    private String surname;
    public String getname() {return name;}
    public void setname(String name) {this.name = name;}
    public String getsurname() {return surname;}
    public void setsurname(String surname) {this.surname = surname;}
    Agent() {
        Agent_id = id_gen++;
    }
    Agent(String name, String surname){
        this();
        setname(name);
        setsurname(surname);
    }
    public String introduce(){
        return Agent_id + " " + name + " " + surname;
    }
}


