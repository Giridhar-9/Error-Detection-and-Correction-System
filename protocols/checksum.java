package protocols;

public class checksum implements errorProtocol {

    private int blockSize = 4; // you can change

    @Override
    public String encode(String data) {

        // pad data if needed
        while (data.length() % blockSize != 0) {
            data = "0" + data;
        }

        String sum = "0000";

        for (int i = 0; i < data.length(); i += blockSize) {
            String block = data.substring(i, i + blockSize);
            sum = binaryAdd(sum, block);
        }

        // take 1's complement
        String checksum = onesComplement(sum);

        return data + checksum;
    }

    @Override
    public boolean detect(String receivedData) {

        String sum = "0000";

        for (int i = 0; i < receivedData.length(); i += blockSize) {
            String block = receivedData.substring(i, i + blockSize);
            sum = binaryAdd(sum, block);
        }

        // if all bits are 1 → no error
        return isAllOnes(sum);
    }

    @Override
    public String correct(String receivedData) {
        // checksum cannot correct
        return receivedData;
    }
    @Override
public boolean canCorrect() {
    return false;
}

    // -------- Helper Methods --------

    private String binaryAdd(String a, String b) {
        int sum = Integer.parseInt(a, 2) + Integer.parseInt(b, 2);

        if (sum >= (1 << blockSize)) {
            sum = (sum % (1 << blockSize)) + 1; // carry wrap-around
        }

        String result = Integer.toBinaryString(sum);

        // pad to block size
        while (result.length() < blockSize) {
            result = "0" + result;
        }

        return result;
    }

    private String onesComplement(String str) {
        String result = "";
        for (char c : str.toCharArray()) {
            result += (c == '0') ? '1' : '0';
        }
        return result;
    }

    private boolean isAllOnes(String str) {
        for (char c : str.toCharArray()) {
            if (c != '1') return false;
        }
        return true;
    }
}