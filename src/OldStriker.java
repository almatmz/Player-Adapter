public class OldStriker {
    private final String name;

    public OldStriker(String name) {
        this.name = name;
    }

    public void shootGoal() {
        System.out.println(name + " shoots towards the goal!");
    }

    public void runForward() {
        System.out.println(name + " runs forward aggressively!");
    }


    public String getName() {
        return name;
    }
}
