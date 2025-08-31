package com.uchith.logistics.data.interceptor;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;

import java.util.ArrayList;
import java.util.Random;

public class WeatherInterceptor {
    @AroundInvoke
    public Object intercept(InvocationContext context){
        String weather = getWeather(context.getContextData().get("route").toString());
        try {
            if (!weather.contains("Bad")) {
                context.getContextData().put("weather",weather);
            }
            return context.proceed();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    private String getWeather(String route){
        ArrayList<String> weatherStatements = new ArrayList<>();
        weatherStatements.add("Sunny and clear skies - Good");
        weatherStatements.add("Heavy rain with thunderstorms - Bad");
        weatherStatements.add("Mild temperatures with light breeze - Good");
        weatherStatements.add("Snowstorm with blizzard conditions - Bad");
        weatherStatements.add("Overcast but dry - Neutral");
        weatherStatements.add("High humidity with scattered showers - Bad");
        weatherStatements.add("Cool and partly cloudy - Good");
        weatherStatements.add("Intense heatwave with temperatures over 100°F - Bad");
        weatherStatements.add("Clear night with a gentle breeze - Good");
        weatherStatements.add("Foggy with limited visibility - Bad");
        weatherStatements.add("Crisp fall day with colorful leaves - Good");
        weatherStatements.add("Heavy snowfall causing road closures - Bad");
        weatherStatements.add("Warm with occasional sun - Good");
        weatherStatements.add("Drizzling and gloomy - Bad");
        weatherStatements.add("Pleasant spring day with blooming flowers - Good");
        weatherStatements.add("Thunderstorms expected all day - Bad");
        weatherStatements.add("Clear skies perfect for stargazing - Good");
        weatherStatements.add("Windy with gusts up to 50 mph - Bad");
        weatherStatements.add("Gentle rain ideal for a cozy day inside - Neutral");
        weatherStatements.add("Hot and humid with potential for heat stroke - Bad");
        weatherStatements.add("Bright and sunny with no clouds in sight - Good");
        weatherStatements.add("Icy roads and freezing temperatures - Bad");
        weatherStatements.add("Mild and sunny with perfect outdoor conditions - Good");
        weatherStatements.add("Severe weather warning for tornadoes - Bad");
        weatherStatements.add("Light snow with picturesque scenery - Good");

        return "In the "+route+" route has "+weatherStatements.get(new Random().nextInt(weatherStatements.size()));


    }
}
