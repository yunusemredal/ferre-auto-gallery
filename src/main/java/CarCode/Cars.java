package CarCode;

public class Cars extends  databaseProcesses{
    public String araba_id,  Marka,Model, Yakıt, Vites, Kasa,Cekis,Renk, Plaka,Durum;
    public int Yıl, KM,Garanti,MotorHacmi,MotorGucu;
    

    public String getDurum() {
        return Durum;
    }
    public void setDurum(String durum) {
        Durum = durum;
    }



    public int getKM() {
        return KM;
    }

    public void setKM(int KM) {
        this.KM = KM;
    }

    public String getAraba_id() {
        return araba_id;
    }

    public void setAraba_id(String araba_id) {
        this.araba_id = araba_id;
    }

    public String getMarka() {
        return Marka;
    }

    public void setMarka(String marka) {
        Marka = marka;
    }

    public String getModel() {
        return Model;
    }

    public void setModel(String model) {
        Model = model;
    }

    public int getYıl() {
        return Yıl;
    }

    public void setYıl(int yıl) {
        Yıl = yıl;
    }

    public String getYakıt() {
        return Yakıt;
    }

    public void setYakıt(String yakıt) {
        Yakıt = yakıt;
    }

    public String getVites() {
        return Vites;
    }

    public void setVites(String vites) {
        Vites = vites;
    }

    public String getKasa() {
        return Kasa;
    }

    public void setKasa(String kasa) {
        Kasa = kasa;
    }

    public int getMotorGucu() {
        return MotorGucu;
    }

    public void setMotorGucu(int motorGucu) {
        MotorGucu = motorGucu;
    }

    public int getMotorHacmi() {
        return MotorHacmi;
    }

    public void setMotorHacmi(int motorHacmi) {
        MotorHacmi = motorHacmi;
    }

    public String getCekis() {
        return Cekis;
    }

    public void setCekis(String cekis) {
        Cekis = cekis;
    }

    public String getRenk() {
        return Renk;
    }

    public void setRenk(String renk) {
        Renk = renk;
    }

    public int getGaranti() {
        return Garanti;
    }

    public void setGaranti(int garanti) {
        Garanti = garanti;
    }

    public String getPlaka() {
        return Plaka;
    }

    public void setPlaka(String plaka) {
        Plaka = plaka;
    }
}


