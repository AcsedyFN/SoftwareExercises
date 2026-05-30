package javacheatsheet.patterns.observer;

public interface WeatherSubject extends Subject {
    float getTemperature();
    void setTemperature(float temperature);
}
