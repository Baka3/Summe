public class Adition {
private int summand_A;
private int summand_B;
private boolean wurde_Vereandert_A;
private boolean wurde_Vereandert_B;
private int summe;
public Adition (){
    this.summand_A = 0;
    this.summand_B = 0;
    this.summe = 0;
}
    /*public Adition (int Summand_A, int Summand_B){
        this.summand_A = Summand_A;
        this.summand_B = Summand_B;
        this.summe = summand_A + summand_B;
    }*/
    public int getSummand_A(){
        return summand_A;
    }
    public int getSummand_B(){
        return summand_B;
    }
    public void setSummand_A (int eingabe_A){
        if (this.summand_A == eingabe_A){
            this.wurde_Vereandert_A = false;
        }
        else {
            this.summand_A = eingabe_A;
            this.wurde_Vereandert_A = true;
        }
    }
    public void setSummand_B (int eingabe_B){
        if (this.summand_B == eingabe_B){
            this.wurde_Vereandert_B = false;
        }
        else {
            this.summand_B = eingabe_B;
            this.wurde_Vereandert_B = true;
        }
    }
       public int berechne () {
        if (wurde_Vereandert_A || wurde_Vereandert_B){
            this.summe = this.summand_A + this.summand_B;
            this.wurde_Vereandert_A = false;
            this.wurde_Vereandert_B = false;
        }
        return this.summe;
       }
}