public abstract class Staff implements IStaff{

    private int StaffNumber;
    private String StaffLocation;

    public Staff(StaffModel model) {
        this.StaffNumber = model.StaffNumber;
        this.StaffLocation = model.StaffLocation;
    }

    @Override
    public int getStaffNumber() {
        return StaffNumber;
    }

    @Override
    public String getStaffLocation() {
        return StaffLocation;
    }

    @Override
    public String getStaffHiringProcess() {
        if (StaffNumber < 20) {
            return "YES";
        } else {
            return "NO";
        }
    }
}