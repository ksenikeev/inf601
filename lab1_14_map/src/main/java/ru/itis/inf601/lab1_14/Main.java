package ru.itis.inf601.lab1_14;

public class Main {
    public static void main (String[] args){
        IMap map = new MapImpl();
        map.put (1,"1");
        map.put (2,"2");
        map.put (3,"3");
        map.put (1,"4");
        try {
            //map.remove(5);
            System.out.println(map.get(5));
        }catch (EmptyMapException | KeyNotFoundException e){
            System.out.println(e);
        }
        System.out.println(map);
        for(int k: map.keys()){
            System.out.println(k);
        }
        for(String v: map.values()){
            System.out.println(v);
        }
    }
}
