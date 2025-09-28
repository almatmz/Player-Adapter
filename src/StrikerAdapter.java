public class StrikerAdapter implements Player {
    private final OldStriker oldStriker;

    public StrikerAdapter(OldStriker oldStriker) {
        this.oldStriker = oldStriker;
    }

    @Override
    public void attack() {
        oldStriker.runForward();
        oldStriker.shootGoal();
    }

    @Override
    public void defend() {
        System.out.println(oldStriker.getName() + " stays up front, ready for a counterattack.");
    }

    @Override
    public void passBall() {
        System.out.println(oldStriker.getName() + " makes a pass to a teammate.");
    }

    @Override
    public void pressure() {
        System.out.println(oldStriker.getName() + " presses the opponent");
    }
}
