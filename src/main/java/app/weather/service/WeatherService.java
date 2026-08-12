package app.weather.service;

import app.weather.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService {

    @Value("${openweather.api.key}")
    private String apiKey;

    @Value("${openweather.api.url}")
    private String apiUrl;

    private final RestClient restClient;

    public WeatherService(RestClient restClient) {
        this.restClient = restClient;
    }

    public WeatherResponse buscarCidade(String cidade) {

        String url = apiUrl +
                "?q=" + cidade +
                "&appid=" + apiKey +
                "&units=metric" +
                "&lang=pt_br";

        System.out.println(url);

        return restClient
                .get()
                .uri(url)
                .retrieve()
                .body(WeatherResponse.class);
    }

}
