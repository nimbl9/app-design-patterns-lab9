public class Cinema {
    public static void main(String[] args) {
        AudioSystem a = new AudioSystem();
        VideoProjector v = new VideoProjector();
        LightingSystem l = new LightingSystem();

        HomeTheaterFacade kino = new HomeTheaterFacade(a, v, l);

        kino.startMovie();
        System.out.println();
        kino.endMovie();
    }
}

class AudioSystem {
    public void turnOn() {
        System.out.println("=========================");
        System.out.println("аудиосистема включена");
    }

    public void setVolume(int lvl) {
        System.out.println("громкость установлена на " + lvl);
    }

    public void turnOff() {
        System.out.println("аудиосистема выключена");
        System.out.println("=========================");
    }
}

class VideoProjector {
    public void turnOn() {
        System.out.println("=========================");
        System.out.println("видеопроектор включён");
    }

    public void setResolution(String res) {
        System.out.println("разрешение установлено: " + res);
    }

    public void turnOff() {
        System.out.println("видеопроектор выключен");
        System.out.println("=========================");
    }
}

class LightingSystem {
    public void turnOn() {
        System.out.println("=========================");
        System.out.println("освещение включено");
    }

    public void setBrightness(int lvl) {
        System.out.println("яркость установлена на " + lvl);
    }

    public void turnOff() {
        System.out.println("освещение выключено");
        System.out.println("=========================");
    }
}

class HomeTheaterFacade {
    private AudioSystem a;
    private VideoProjector v;
    private LightingSystem l;

    public HomeTheaterFacade(AudioSystem a, VideoProjector v, LightingSystem l) {
        this.a = a;
        this.v = v;
        this.l = l;
    }

    public void startMovie() {
        System.out.println("=========================");
        System.out.println("подготовка к началу фильма...");
        l.turnOn();
        l.setBrightness(5);
        a.turnOn();
        a.setVolume(8);
        v.turnOn();
        v.setResolution("HD");
        System.out.println("фильм запущен");
        System.out.println("=========================");
    }

    public void endMovie() {
        System.out.println("=========================");
        System.out.println("завершение просмотра...");
        v.turnOff();
        a.turnOff();
        l.turnOff();
        System.out.println("фильм завершён");
        System.out.println("=========================");
    }
}