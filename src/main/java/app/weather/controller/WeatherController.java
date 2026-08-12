package app.weather.controller;

import app.weather.dto.WeatherResponse;
import app.weather.service.WeatherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clima")

public class WeatherController {

    public final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/{cidade}")
    public WeatherResponse buscar(@PathVariable String cidade) {

        System.out.println("Buscando "+cidade);
        return weatherService.buscarCidade(cidade);
    }
}
