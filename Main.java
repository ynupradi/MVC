import Model.CitizensDatabase;
import Model.SheltersDatabase;
import View.*;
import Controller.*;
public class Main {
    public static void main(String[] args) {
        CitizensDatabase citiz = new CitizensDatabase();
        citiz.insertData(); 
        SheltersDatabase shelter = new SheltersDatabase();
        shelter.insertData(); // สร้างศูนย์พักพิง 5 แห่ง

        controller control = new controller();
        control.allocateShelter();
        new MainView();
    }
}
