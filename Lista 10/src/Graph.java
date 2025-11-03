import java.util.*;

public class Graph<T> {
    HashMap<T, HashMap<T, Integer>> hashMap;
    public Graph(){
       hashMap = new HashMap<>();
    }

    public void addVertex(T value){
        hashMap.putIfAbsent(value, new HashMap<>());
    }

    public void addEdge(T start, T destination, Integer weight){
        if(hashMap.containsKey(start) && hashMap.containsKey(destination)){

            if(!hashMap.get(destination).containsKey(start)){
                if(weight > 0) {
                    hashMap.get(start).put(destination, weight);
                }
                else{
                    throw new IllegalArgumentException("Waga musi byc wieksza niz zero!");
                }
            }
            else{
                throw new IllegalStateException("W takiej konfiguracji wystapi cykl");
            }
        }
        else{
            throw new NoSuchElementException("Brak takich wierzcholkow w grafie");
        }
    }


   public void printGraph(){
       for (Map.Entry<T, HashMap<T, Integer>> entry : hashMap.entrySet()) {
           if(!entry.getValue().isEmpty()) {
               System.out.println(entry.getKey());
               System.out.println(entry.getValue());
               System.out.println();
           }
       }
   }
}
