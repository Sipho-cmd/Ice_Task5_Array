public class StaffHiring extends Staff{

    public StaffHiring(StaffModel model) {
        super(model);
    }

    public void printStaffHiring() {
        System.out.println("STAFF HIRING REPORT");
        System.out.println("*******************");
        System.out.println("LOCATION: " + getStaffLocation());
        System.out.println("STAFF NUMBER: " + getStaffNumber());
        System.out.println("HIRE STAFF: " + getStaffHiringProcess());
    }
}