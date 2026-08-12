void main() {

    Scanner input = new Scanner(System.in);

    System.out.print("Enter the current staff number: ");
    int staffNumber = input.nextInt();
    input.nextLine();

    System.out.print("Enter the staff hiring location: ");
    String staffLocation = input.nextLine();

    System.out.println();

    StaffModel model = new StaffModel();
    model.StaffNumber = staffNumber;
    model.StaffLocation = staffLocation;

    StaffHiring staffHiring = new StaffHiring(model);
    staffHiring.printStaffHiring();
}