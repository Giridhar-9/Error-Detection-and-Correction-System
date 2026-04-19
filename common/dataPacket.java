package common;

import java.io.Serializable;

public class dataPacket implements Serializable {

    private int dataType; // 0 = exit; 1 = data 
    private String originalData;
    private String encodedData;
    private String protocolType;
    private String status;          // "No Error" / "Error Detected"
    private String correctedData;   // after correction (if any)

    // Constructor
    public dataPacket(int dataType,String originalData, String encodedData, String protocolType) {
        this.dataType = dataType;
        this.originalData = originalData;
        this.encodedData = encodedData;
        this.protocolType = protocolType;
    }

    public dataPacket(int dataType){
        this.dataType = dataType;
    }

    public int getDatatype(){
        return dataType;
    }

    public String getOriginalData() {
        return originalData;
    }

    public String getEncodedData() {
        return encodedData;
    }

    public String getProtocolType() {
        return protocolType;
    }

    public String getStatus() {
        return status;
    }

    public String getCorrectedData() {
        return correctedData;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCorrectedData(String correctedData) {
        this.correctedData = correctedData;
    }
}