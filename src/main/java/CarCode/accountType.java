package CarCode;


public class accountType extends databaseProcesses{
	public String employeName, employeSurname,employePassword,adminName;
    public int id ;
    public int AdminId;
    /** admin_tip = 1 */
    public boolean isAdmin;
    public String getEmployeName(){
        return  employeName;
    }
    public String getEmployePassword(){
        return employePassword;

    }
    public String getemployeSurname() {
    	return employeSurname;
    }
    public String getAdminName(){
        return adminName;
    }

    public int getAdminId(){
        return AdminId;
    }
  
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setAdminid(int AdminId) {
    	this.AdminId= AdminId;
    }
    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }
    public void setEmployeSurname(String employeSurname) {
    	this.employeSurname = employeSurname;
    }


    public void setEmployeName(String employeName) {
        this.employeName = employeName;
    }

    public void setEmployePassword(String employePassword) {
        this.employePassword = employePassword;
    }
}

