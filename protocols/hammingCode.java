package protocols;

public class hammingCode implements errorProtocol {

    @Override
    public String encode(String data) {

        int m = data.length();
        int r = 0;

        // Calculate number of parity bits
        while (Math.pow(2, r) < (m + r + 1)) {
            r++;
        }

        char[] hamming = new char[m + r + 1];

        // Fill data bits
        for (int i = 1, j = 0; i < hamming.length; i++) {
            if (isPowerOfTwo(i)) {
                hamming[i] = '0'; // placeholder for parity
            } else {
                hamming[i] = data.charAt(j++);
            }
        }

        // Calculate parity bits
        for (int i = 0; i < r; i++) {
            int pos = (int) Math.pow(2, i);
            int count = 0;

            for (int j = 1; j < hamming.length; j++) {
                if (((j >> i) & 1) == 1) {
                    if (hamming[j] == '1')
                        count++;
                }
            }

            hamming[pos] = (count % 2 == 0) ? '0' : '1';
        }

        // Convert to string
        String result = "";
        for (int i = 1; i < hamming.length; i++) {
            result += hamming[i];
        }

        return result;
    }

    @Override
    public boolean detect(String receivedData) {
        return getErrorPosition(receivedData) == 0;
    }

    @Override
    public String correct(String receivedData) {

        int errorPos = getErrorPosition(receivedData);

        if (errorPos == 0) {
            return receivedData; // no error
        }

        char[] data = receivedData.toCharArray();

        // Flip the bit
        data[errorPos - 1] = (data[errorPos - 1] == '0') ? '1' : '0';

        return new String(data);
    }

    @Override
    public boolean canCorrect() {
        return true;
    }

    public int getErrorPositionPublic(String data) {
        return getErrorPosition(data);
    }
    // -------- Helper Methods --------

    private int getErrorPosition(String data) {

        int r = (int) (Math.log(data.length()) / Math.log(2)) + 1;
        int errorPos = 0;

        for (int i = 0; i < r; i++) {
            int pos = (int) Math.pow(2, i);
            int count = 0;

            for (int j = 1; j <= data.length(); j++) {
                if (((j >> i) & 1) == 1) {
                    if (data.charAt(j - 1) == '1')
                        count++;
                }
            }

            if (count % 2 != 0) {
                errorPos += pos;
            }
        }

        return errorPos;
    }

    private boolean isPowerOfTwo(int x) {
        return (x & (x - 1)) == 0;
    }
}