public class PrisonTest {
    public static void main(String[] args) {
        //==============================
        //LATIHAN 1 BAGIAN 1
        //==============================
        Prisoner bubba = new Prisoner();
        bubba.name = "Rohman";
        bubba.age = 40;
        bubba.height = 1.8;
        bubba.sentence = 5; // in years
        Prisoner twitch = new Prisoner();
        twitch.name = "Grisli";
        twitch.age = 25;
        twitch.height = 1.65;
        twitch.sentence = 3; // in years

        System.out.println("Prisoner 1: " + bubba.name + ", Age: " + bubba.age + ", Height: " + bubba.height + " m, Sentence: " + bubba.sentence + " years,"+" Alamat memori: "+bubba);//prisontest.Prisoner@15db9742
        System.out.println("Prisoner 2: " + twitch.name + ", Age: " + twitch.age + ", Height: " + twitch.height + " m, Sentence: " + twitch.sentence + " years,"+" Alamat memori: "+twitch);//prisontest.Prisoner@6d06d69c
        //==============================
        //LATIHAN 1 BAGIAN 2
        //==============================
        System.out.println("==============================");
        //pertanyaan bubba ke twitch
        System.out.println("Apakah Rohman dan Grisli satu sel? "+(bubba == twitch));
        //pertanyaan twitch ke bubba

        twitch.name = "Rohman";
        twitch.age = 40;
        twitch.height = 2.05;
        twitch.sentence = 5; // in years
        System.out.println("Apakah Rohman dan Grisli satu sel? "+(bubba == twitch));
        //==============================
        //LATIHAN 2 
        System.out.println("==============================");

        Prisoner bubba2 = new Prisoner();
        bubba2.name = "Rohman";
        bubba2.age = 40;
        bubba2.height = 1.8;
        bubba2.sentence = 5; // in years

        Prisoner twitch2 = new Prisoner();
        twitch2.name = "Grisli";
        twitch2.age = 25;
        twitch2.height = 1.65;
        twitch2.sentence = 3; // in years

        System.out.println("bubba2 == twitch2?"+ (bubba2 == twitch2) ); //false
         
        //mengubah preferensi
        bubba2 = twitch2; // sekarang bubba2 mengarah ke objek yang sama dengan twitch2
        System.out.println("bubba2 == twitch2?"+ (bubba2  == twitch2) ); //true
        System.out.println("bubba2.name: "+bubba2.name); //rohman

        System.out.println();

        //Camera

        Camera remote1 = new Camera();
        Camera remote2 = new Camera();

        remote1.play();
        remote2.play();
    
        Camera remote3 = new Camera();
        Camera remote4 = new Camera();

        remote3.play();
        remote4.stop();

        Camera remote5 = remote4;
        Camera remote6 = remote5;

        remote5.play();
        remote6.menu();

        //TV

        TV tv1 = new TV();
        tv1.on();
        tv1.menu();

        TV tv2 = new TV();
        tv2.on();
        tv2.off();

        System.out.println();

        //Bubba
        bubba.think();
    }
}