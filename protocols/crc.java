package protocols;

public class crc implements errorProtocol {

    private String divisor = "1011"; // generator polynomial

    @Override
    public String encode(String data) {
        String appended = data + "000"; // (divisor length - 1)
        String remainder = divide(appended, divisor);
        return data + remainder;
    }

    @Override
    public boolean detect(String receivedData) {
        String remainder = divide(receivedData, divisor);
        return isZero(remainder);
    }

    @Override
    public String correct(String receivedData) {
        // CRC cannot correct, only detect
        return receivedData;
    }

    @Override
    public boolean canCorrect() {
        return false;
    }

    public String getRemainderPublic(String data) {
        return divide(data, divisor);
    }
    // ---------------- Helper Methods ----------------

    private String divide(String dividend, String divisor) {
        String temp = dividend.substring(0, divisor.length());

        for (int i = divisor.length(); i < dividend.length(); i++) {
            if (temp.charAt(0) == '1') {
                temp = xor(temp, divisor) + dividend.charAt(i);
            } else {
                temp = xor(temp, "0000") + dividend.charAt(i);
            }
        }

        if (temp.charAt(0) == '1') {
            temp = xor(temp, divisor);
        } else {
            temp = xor(temp, "0000");
        }

        return temp.substring(1);
    }

    private String xor(String a, String b) {
        String result = "";

        for (int i = 1; i < a.length(); i++) {
            result += (a.charAt(i) == b.charAt(i)) ? '0' : '1';
        }

        return result;
    }

    private boolean isZero(String str) {
        for (char c : str.toCharArray()) {
            if (c != '0')
                return false;
        }
        return true;
    }
}