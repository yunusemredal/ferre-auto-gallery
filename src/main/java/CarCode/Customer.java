package CarCode;
public class Customer extends databaseProcesses {
    public String customerName, customerSurname,customerPhone, araba_id;
    public int CustomerId;
    public String getAraba_id() {
        return araba_id;
    }

    public void setAraba_id(String araba_id) {
        this.araba_id = araba_id;
    }
    public void getCustomerName(String customerName){
        this.customerName = customerName;
    }
   public String getCustomerName(){
        return customerName;
   }
   public String getCustomerSurname(){
        return customerSurname;
   }
   public String getCustomerPhone(){
        return customerPhone;
   }
   public int getCustomerId(){
        return CustomerId;
   }
   public void setCustomerName(String customerName){
        this.customerName = customerName;
   }
   public void setCustomerSurname(String customerSurname){
        this.customerSurname = customerSurname;
   }
    public  void setCustomerPhone(String customerPhone){
        this.customerPhone=customerPhone;
    }
    public void setCustomerId(int   CustomerId){
        this.CustomerId= CustomerId;
    }

}