package com.uchith.logistics.data.interceptor;

import com.uchith.logistics.data.entity.Address;
import com.uchith.logistics.data.entity.Shipment;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;

import java.util.ArrayList;
import java.util.Random;

public class SuggestionInterceptor {
    @AroundInvoke
    public Object intercept(InvocationContext context) throws Exception {
        String suggestion = suggestions(context.getContextData().get("weather").toString());
        context.getContextData().put("suggestion",suggestion);
        return context.proceed();
    }
    private String suggestions(String route){
        ArrayList<String> routes = new ArrayList<>();
        routes.add("New York, NY to Los Angeles, CA");
        routes.add("San Francisco, CA to Seattle, WA");
        routes.add("Chicago, IL to Miami, FL");
        routes.add("Boston, MA to Washington, D.C.");
        routes.add("Houston, TX to Denver, CO");
        routes.add("Atlanta, GA to New Orleans, LA");
        routes.add("Dallas, TX to Phoenix, AZ");
        routes.add("San Diego, CA to Las Vegas, NV");
        routes.add("Philadelphia, PA to Pittsburgh, PA");
        routes.add("Orlando, FL to Tampa, FL");
        routes.add("Minneapolis, MN to Chicago, IL");
        routes.add("St. Louis, MO to Kansas City, MO");
        routes.add("Detroit, MI to Cleveland, OH");
        routes.add("Indianapolis, IN to Columbus, OH");
        routes.add("Nashville, TN to Memphis, TN");
        routes.add("Salt Lake City, UT to Boise, ID");
        routes.add("Portland, OR to Sacramento, CA");
        routes.add("Charlotte, NC to Raleigh, NC");
        routes.add("Miami, FL to Key West, FL");
        routes.add("Baltimore, MD to Richmond, VA");
        routes.add("Cincinnati, OH to Louisville, KY");
        routes.add("Omaha, NE to Des Moines, IA");
        routes.add("Tucson, AZ to El Paso, TX");
        routes.add("Las Vegas, NV to Reno, NV");
        routes.add("Austin, TX to San Antonio, TX");
        routes.add("Jacksonville, FL to Savannah, GA");
        routes.add("Buffalo, NY to Toronto, Canada");
        routes.add("Montreal, Canada to Boston, MA");
        routes.add("Los Angeles, CA to San Francisco, CA");
        routes.add("Seattle, WA to Vancouver, Canada");
        routes.add("Denver, CO to Salt Lake City, UT");
        routes.add("Kansas City, MO to Oklahoma City, OK");
        routes.add("San Jose, CA to Fresno, CA");
        routes.add("Honolulu, HI to Maui, HI");
        routes.add("Anchorage, AK to Fairbanks, AK");
        routes.add("Las Vegas, NV to Phoenix, AZ");
        routes.add("Orlando, FL to Jacksonville, FL");
        routes.add("Washington, D.C. to New York, NY");
        routes.add("San Diego, CA to Tijuana, Mexico");
        routes.add("Miami, FL to Los Angeles, CA");
        routes.add("Las Vegas, NV to Dallas, TX");
        routes.add("Phoenix, AZ to San Francisco, CA");
        routes.add("Seattle, WA to Chicago, IL");
        routes.add("New York, NY to Boston, MA");
        routes.add("Miami, FL to Houston, TX");
        routes.add("Dallas, TX to Denver, CO");
        routes.add("San Francisco, CA to Portland, OR");
        routes.add("Los Angeles, CA to Chicago, IL");
        routes.add("Atlanta, GA to Orlando, FL");
        routes.add("Washington, D.C. to Philadelphia, PA");
        routes.add("Houston, TX to New Orleans, LA");
        routes.add("Boston, MA to Chicago, IL");
        routes.add("Seattle, WA to Los Angeles, CA");
        routes.add("San Diego, CA to San Francisco, CA");
        routes.add("Miami, FL to Atlanta, GA");
        routes.add("Los Angeles, CA to New York, NY");
        routes.add("Chicago, IL to Las Vegas, NV");
        routes.add("Phoenix, AZ to Los Angeles, CA");
        routes.add("Dallas, TX to New York, NY");
        routes.add("San Francisco, CA to Denver, CO");
        routes.add("Seattle, WA to Houston, TX");
        routes.add("New York, NY to Orlando, FL");
        routes.add("Boston, MA to Miami, FL");
        routes.add("Houston, TX to Chicago, IL");
        routes.add("Atlanta, GA to Washington, D.C.");
        routes.add("Los Angeles, CA to Boston, MA");
        routes.add("San Diego, CA to Seattle, WA");
        routes.add("Dallas, TX to Miami, FL");
        routes.add("San Francisco, CA to Chicago, IL");
        routes.add("Phoenix, AZ to Atlanta, GA");
        routes.add("Seattle, WA to New York, NY");
        routes.add("Washington, D.C. to Miami, FL");
        routes.add("Houston, TX to Orlando, FL");
        routes.add("Chicago, IL to Dallas, TX");
        routes.add("San Francisco, CA to Los Angeles, CA");
        routes.add("Atlanta, GA to Houston, TX");
        routes.add("Los Angeles, CA to Seattle, WA");
        routes.add("New York, NY to Chicago, IL");
        routes.add("Miami, FL to San Francisco, CA");
        routes.add("Dallas, TX to Phoenix, AZ");
        routes.add("San Diego, CA to Houston, TX");
        routes.add("San Francisco, CA to Las Vegas, NV");
        routes.add("Seattle, WA to Boston, MA");
        routes.add("Chicago, IL to Orlando, FL");
        routes.add("New York, NY to Atlanta, GA");
        routes.add("Los Angeles, CA to Phoenix, AZ");
        routes.add("Miami, FL to Washington, D.C.");
        routes.add("Dallas, TX to San Francisco, CA");
        routes.add("San Francisco, CA to New York, NY");
        routes.add("Seattle, WA to San Diego, CA");

        String suggestion = "";
        String s = routes.get(new Random().nextInt(routes.size()));
        while (!route.equals(s)){
            suggestion = s;
            break;
        }
        return suggestion;
    }

}
