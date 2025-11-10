package K23CNT2.nvl.lesson03.entity;
//id, name, age, gender, address, phone, email
public class NvlStudent {
    long nvlId;
    String nvlName;
    int nvlAge;
    boolean nvlGender;
    String nvlAddress;
    String nvlPhone;
    String nvlEmail;

    public NvlStudent(long nvlId, String nvlName, int nvlAge, boolean nvlGender, String nvlAddress, String nvlPhone, String nvlEmail) {
        this.nvlId = nvlId;
        this.nvlName = nvlName;
        this.nvlAge = nvlAge;
        this.nvlGender = nvlGender;
        this.nvlAddress = nvlAddress;
        this.nvlPhone = nvlPhone;
        this.nvlEmail = nvlEmail;
    }

    public long getNvlId() {
        return nvlId;
    }

    public void setNvlId(long nvlId) {
        this.nvlId = nvlId;
    }

    public String getNvlName() {
        return nvlName;
    }

    public void setNvlName(String nvlName) {
        this.nvlName = nvlName;
    }

    public int getNvlAge() {
        return nvlAge;
    }

    public void setNvlAge(int nvlAge) {
        this.nvlAge = nvlAge;
    }

    public boolean isNvlGender() {
        return nvlGender;
    }

    public void setNvlGender(boolean nvlGender) {
        this.nvlGender = nvlGender;
    }

    public String getNvlAddress() {
        return nvlAddress;
    }

    public void setNvlAddress(String nvlAddress) {
        this.nvlAddress = nvlAddress;
    }

    public String getNvlPhone() {
        return nvlPhone;
    }

    public void setNvlPhone(String nvlPhone) {
        this.nvlPhone = nvlPhone;
    }

    public String getNvlEmail() {
        return nvlEmail;
    }

    public void setNvlEmail(String nvlEmail) {
        this.nvlEmail = nvlEmail;
    }

    public NvlStudent() {

    }
}
