import GLOOP.GLKamera;
import GLOOP.GLKugel;
import GLOOP.GLLicht;
import com.jogamp.opengl.GLProfile;

public class Main {
    public static void main(String[] args) {
        GLProfile.initSingleton();

        GLKamera kamera = new GLKamera(1024, 768);
        kamera.setzePosition(0, 80, 240);
        kamera.setzeBlickpunkt(0, 0, 0);

        new GLLicht();

        GLKugel planet = new GLKugel(0, 0, 0, 45);
        planet.setzeFarbe(0.15, 0.45, 0.9);

        GLKugel mond = new GLKugel(80, 0, 0, 12);
        mond.setzeFarbe(0.8, 0.8, 0.8);

        for (;;) {
            mond.rotiere(0, 0, 0, 0.5, 0, 1, 0);
            kamera.erstelleEinzelbild();
        }
    }
}
