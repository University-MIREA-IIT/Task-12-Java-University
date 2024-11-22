import java.util.List;

class AppSettings {
    private String theme = "dark";
    private String language = "ru";
    private double fontSize = 12.0;

    private static AppSettings instance;

    private AppSettings() {}

    public static AppSettings getInstance() {
        if (instance == null) {
            instance = new AppSettings();
        }
        return instance;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public double getFontSize() {
        return fontSize;
    }

    public void setFontSize(double fontSize) {
        this.fontSize = fontSize;
    }
}

class AppThread extends Thread {
    @Override
    public void run() {
        AppSettings settings = AppSettings.getInstance();
        List<String> themes = List.of("dark", "light", "blue", "green");
        List<String> languages = List.of("ru", "en", "de", "fr");

        System.out.println("Theme: " + settings.getTheme());
        System.out.println("Language: " + settings.getLanguage());
        System.out.println("Font size: " + settings.getFontSize());

        try {
            Thread.sleep(1000 + (int) (Math.random() * 1500));
        } catch (InterruptedException error) {
            System.out.println(error.getMessage());
        }


        settings.setTheme(themes.get((int) (Math.random() * themes.size())));
        settings.setLanguage(languages.get((int) (Math.random() * languages.size())));
        settings.setFontSize(Math.random() * 10 + 12);

        System.out.println("Theme: " + settings.getTheme());
        System.out.println("Language: " + settings.getLanguage());
        System.out.println("Font size: " + settings.getFontSize());
    }
}

public class Main {
    public static void main(String[] args) {
        AppThread thread1 = new AppThread();
        AppThread thread2 = new AppThread();
        AppThread thread3 = new AppThread();
        thread1.start();
        thread2.start();
        thread3.start();
    }
}