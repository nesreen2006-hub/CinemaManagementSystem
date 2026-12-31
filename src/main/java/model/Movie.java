package model;
public class Movie {
 private final String code,title,genre,showTime; private final int duration; private final double price; private final String category;
 public Movie(String code,String title,String genre,int duration,String showTime,double price,String category){this.code=code;this.title=title;this.genre=genre;this.duration=duration;this.showTime=showTime;this.price=price;this.category=category;}
 public String getCode(){return code;} public String getTitle(){return title;} public String getGenre(){return genre;} public int getDuration(){return duration;} public String getShowTime(){return showTime;} public double getPrice(){return price;} public String getCategory(){return category;}
 public String displayName(){return title+" ("+genre+")";}
}
