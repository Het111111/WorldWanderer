package flight;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FlightSearch {
    private String departureDate;
    private String departureAirportCode;
    private boolean emergencyRowSeating;
    private String returnDate;
    private String destinationAirportCode;
    private String seatingClass;
    private int adultPassengerCount;
    private int childPassengerCount;
    private int infantPassengerCount;

    private boolean isValidDate(String date) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        try {
            sdf.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    private boolean isBefore(String date1, String date2) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date d1 = sdf.parse(date1);
            Date d2 = sdf.parse(date2);
            return d1.before(d2) || d1.equals(d2);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean runFlightSearch(String departureDate, String returnDate,
                                   String departureAirportCode, String destinationAirportCode,
                                   boolean emergencyRowSeating, String seatingClass,
                                   int adultPassengerCount, int childPassengerCount, int infantPassengerCount) {

        boolean valid = true;
        int totalPassengers = adultPassengerCount + childPassengerCount + infantPassengerCount;
        if (totalPassengers < 1 || totalPassengers > 9) valid = false;
        if (childPassengerCount > 0 && (emergencyRowSeating || seatingClass.equals("first"))) valid = false;
        if (infantPassengerCount > 0 && (emergencyRowSeating || seatingClass.equals("business"))) valid = false;
        if (childPassengerCount > adultPassengerCount * 2) valid = false;
        if (infantPassengerCount > adultPassengerCount) valid = false;

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        try {
            Date depDate = sdf.parse(departureDate);
            if (depDate.before(new Date())) valid = false;
        } catch (ParseException e) {
            valid = false;
        }

        if (!isValidDate(departureDate) || !isValidDate(returnDate)) valid = false;
        if (!isBefore(departureDate, returnDate)) valid = false;

        String[] validClasses = {"economy", "premium economy", "business", "first"};
        boolean classOK = false;
        for (String c : validClasses) if (seatingClass.equals(c)) classOK = true;
        if (!classOK) valid = false;

        if (emergencyRowSeating && !seatingClass.equals("economy")) valid = false;

        String[] validAirports = {"syd", "mel", "lax", "cdg", "del", "pvg", "doh"};
        boolean depOK = false, destOK = false;
        for (String a : validAirports) {
            if (departureAirportCode.equals(a)) depOK = true;
            if (destinationAirportCode.equals(a)) destOK = true;
        }
        if (!depOK || !destOK || departureAirportCode.equals(destinationAirportCode)) valid = false;

        if (valid) {
            this.departureDate = departureDate;
            this.returnDate = returnDate;
            this.departureAirportCode = departureAirportCode;
            this.destinationAirportCode = destinationAirportCode;
            this.emergencyRowSeating = emergencyRowSeating;
            this.seatingClass = seatingClass;
            this.adultPassengerCount = adultPassengerCount;
            this.childPassengerCount = childPassengerCount;
            this.infantPassengerCount = infantPassengerCount;
        }

        return valid;
    }
}
