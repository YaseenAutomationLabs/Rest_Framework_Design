package POJOS;

public class Payloads {
   public String name;
    public  String Job;

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Payloads{" +
                "name='" + name + '\'' +
                ", Job='" + Job + '\'' +
                '}';
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJob() {
        return Job;
    }

    public void setJob(String job) {
        Job = job;
    }
}
