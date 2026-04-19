package protocols;

public interface errorProtocol {

    String encode(String data);

    boolean detect(String data);

    String correct(String data);

    boolean canCorrect();   // does this protocol support correction?
}