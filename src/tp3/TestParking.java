package tp3;

public class TestParking{
    public static void main(String[] args){
        Vehicule[] v = new Vehicule[4];
        v[0]=new Voiture("A1","Dacia",4);
        v[1]=new Voiture("B2","Renault",5);
        v[2]=new Moto("C3","Yamaha",true);
        v[3]=new Camion("D4","Volvo",10000);
        for(Vehicule veh:v){
            veh.stationner();
            veh.afficher();
        }
        for(Vehicule veh : v){
            if(veh instanceof Voiture){
                veh.afficher();
            }
        }
    }
}