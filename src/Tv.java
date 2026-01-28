public class Tv implements Device {

    private boolean onOff;
    private int volume;
    private int channel;

    public Tv() {
        onOff = false;
        volume = 20;
        channel = 1;
    }

    @Override
    public boolean isEnabled() {
        return onOff;
    }

    @Override
    public void disable() {
        onOff = false;
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public void setVolume(int percent) {
        if (percent >= 0 && percent <= 100) {
            volume = percent;
        }
    }

    @Override
    public int getChannel() {
        return channel;
    }

    @Override
    public void setChannel(int channel) {
        this.channel = channel;
    }

    @Override
    public void printStatus() {
        System.out.println("TV");
        System.out.println("On: " + onOff);
        System.out.println("Volume: " + volume);
        System.out.println("Channel: " + channel);
        System.out.println("-------------------");
    }
}
