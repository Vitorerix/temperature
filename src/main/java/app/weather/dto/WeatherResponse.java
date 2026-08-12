package app.weather.dto;

import lombok.Data;

@Data
public class WeatherResponse {

    private Main main;
    private String name;

    @Data
    public static class Main {

        private Double temp;
        private Integer humidity;
    }
}
