package protocols;

public class parityCheck implements errorProtocol {

    @Override
    public String encode(String data) {
        int count = 0;

        for (char c : data.toCharArray()) {
            if (c == '1') count++;
        }

        char parity = (count % 2 == 0) ? '0' : '1';

        return data + parity;
    }

    @Override
    public boolean detect(String receivedData) {
        int count = 0;

        for (char c : receivedData.toCharArray()) {
            if (c == '1') count++;
        }

        return count % 2 == 0; // true = no error
    }

    @Override
    public String correct(String receivedData) {
        // Parity cannot correct errors
        return receivedData;
    }
    @Override
public boolean canCorrect() {
    return false;
}
}