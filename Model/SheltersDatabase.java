package Model;

import java.util.ArrayList;

public class SheltersDatabase {
    private String shelterCode;
    public int maxCapacity;
    public int currentCapacity;
    private RiskLevel riskLevel; 
    public static ArrayList<SheltersDatabase> shelters = new ArrayList<>();

    public SheltersDatabase() {

    }
    public SheltersDatabase(String code, int max, RiskLevel rLevel) {
        shelterCode = code;
        this.maxCapacity = max;
        this.currentCapacity = 0;
        riskLevel = rLevel;
    }

    public void insertData() {
        shelters.add(new SheltersDatabase("A0001",10, riskLevel.H));
        shelters.add(new SheltersDatabase("A0002",5, riskLevel.L));
        shelters.add(new SheltersDatabase("A0003",20, riskLevel.L));
        shelters.add(new SheltersDatabase("A0004",30, riskLevel.M));
        shelters.add(new SheltersDatabase("A0005",15, riskLevel.L));
    }

    public String getCode() {
        return this.shelterCode;
    }

    public RiskLevel getRisk() {
        return this.riskLevel;
    }
}
