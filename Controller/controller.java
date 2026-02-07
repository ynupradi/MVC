package Controller;

import Model.CitizensDatabase;
import Model.CitizensType;
import Model.RiskLevel;
import Model.SheltersDatabase;

public class controller {
    public void allocateShelter() {
        // 1. เรียงลำดับ: เด็ก (<=12) และ ผู้สูงอายุ (>=60) ต้องได้ก่อน (Priority)
        CitizensDatabase.citizensList.sort((c1, c2) -> {
            boolean p1 = c1.getAge() <= 12 || c1.getAge() >= 60;
            boolean p2 = c2.getAge() <= 12 || c2.getAge() >= 60;
            return Boolean.compare(p2, p1); // เอากลุ่ม Priority ขึ้นก่อน
        });

        // 2. วนลูปจัดสรรที่พัก
        for (CitizensDatabase citizen : CitizensDatabase.citizensList) {
            for (SheltersDatabase shelter : SheltersDatabase.shelters) {
                // กฎ: ศูนย์ไม่เต็ม
                if (shelter.currentCapacity < shelter.maxCapacity) {
                    // กฎ: ผู้มีความเสี่ยงสุขภาพ (RISK) ต้องอยู่ศูนย์เสี่ยงต่ำ (L)
                    if (citizen.getType() == CitizensType.RISK && shelter.getRisk()!= RiskLevel.L) {
                        continue; 
                    }
                    
                    // ทำการจัดสรร
                    citizen.assignedShelter = shelter.getCode();
                    shelter.currentCapacity++;
                    break; // ได้ที่พักแล้ว ข้ามไปหาคนถัดไป
                }
            }
        }
    }
    
}
