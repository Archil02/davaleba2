public class Main {

    public static void main(String[] args) {

        Device tv = new Tv();
        Device radio = new Radio();

        BasicRemote basicRemote = new BasicRemote(tv);
        AdvancedRemote advancedRemote = new AdvancedRemote(radio);

        basicRemote.volumeUp();
        basicRemote.channelUp();
        tv.printStatus();

        advancedRemote.volumeUp();
        advancedRemote.mute();
        radio.printStatus();
    }
}
