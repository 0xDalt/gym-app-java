package model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;

public final class GymClass {

    private final List<String>days;
    private final String name;
    private final LocalTime startTime;


    public GymClass( String name, final List<String> days, LocalTime startTime){
        this.name = name;
        this.days = new ArrayList<String>(days);
        this.startTime = startTime;
    }

    public List<String> getDays() {
        return new ArrayList<>(days);
    }

    public String getName(){
        return name;
    }

    public LocalTime getStartTime(){
        return  startTime;
    }

    @Override
    public String toString(){
        return "The class is "+name+" and is on "+days+" at "+startTime;
    }
}
