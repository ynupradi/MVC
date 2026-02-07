package Model;

import java.util.ArrayList;
public class CitizensDatabase {
    private String citizenID;
    private int ages;
    private HealthCondisions healthStatus;
    private String registerDate;
    private CitizensType citizenType;
    public String assignedShelter = null;
    public static ArrayList<CitizensDatabase> citizensList = new ArrayList<>();

    public CitizensDatabase() {}
    public CitizensDatabase(String id, int ages, HealthCondisions health, String date, CitizensType type) {
        citizenID = id;
        this.ages = ages;
        healthStatus = health;
        registerDate = date;
        citizenType = type;
    }

    public void insertData() {
        citizensList.add(new CitizensDatabase("1100000000000",13,healthStatus.PHY,"7-2-2026",citizenType.RISK));
        citizensList.add(new CitizensDatabase("1100000000001",13,healthStatus.MENT,"7-2-2026",citizenType.VIP));
        citizensList.add(new CitizensDatabase("1400010000000",21,healthStatus.SOC,"7-2-2026",citizenType.NORMAL));
        citizensList.add(new CitizensDatabase("1500030010001",50,healthStatus.PHY,"7-2-2026",citizenType.NORMAL));
        citizensList.add(new CitizensDatabase("1500030011001",40,healthStatus.PHY,"7-2-2026",citizenType.NORMAL));

        citizensList.add(new CitizensDatabase("1209900123456", 75, HealthCondisions.PHY, "7-2-2026", CitizensType.RISK));  // ผู้สูงอายุ/กลุ่มเสี่ยง
        citizensList.add(new CitizensDatabase("1301100987654", 28, HealthCondisions.PHY, "7-2-2026", CitizensType.NORMAL));
        citizensList.add(new CitizensDatabase("1600200334455", 35, HealthCondisions.MENT, "7-2-2026", CitizensType.VIP)); // VIP สภาวะจิตใจ
        citizensList.add(new CitizensDatabase("1700500112233", 19, HealthCondisions.SOC, "7-2-2026", CitizensType.NORMAL));
        citizensList.add(new CitizensDatabase("1909800556677", 62, HealthCondisions.PHY, "7-2-2026", CitizensType.RISK));  // กลุ่มเสี่ยง

        citizensList.add(new CitizensDatabase("1919800556677", 67, HealthCondisions.PHY, null, CitizensType.RISK));  // กลุ่มเสี่ยง

        for(int i=3; i<=25; i++) {
            citizensList.add(new CitizensDatabase("11000000000"+i, 20+i, HealthCondisions.MENT, "2026-02-07", CitizensType.NORMAL));
        }
    }
    public String getID() {
        return this.citizenID;
    }

    public CitizensType getType() {
        return this.citizenType;
    }

    public int getAge() {
        return this.ages;
    }

    public HealthCondisions getHealth() {
        return this.healthStatus;
    }

    public String getRegdate() {
        return this.registerDate;
    }

}
