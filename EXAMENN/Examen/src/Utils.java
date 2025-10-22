import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public class Utils { 
    List<Ticket> tickets;
    Queue<Ticket> highQ;  
    Queue<Ticket> normalQ;
    Deque<Ticket> served; 

    public Utils() { 
        this.tickets = new ArrayList<>();
        this.highQ = new ArrayDeque<>();
        this.normalQ = new ArrayDeque<>();
        this.served = new ArrayDeque<>();
    }

    public Utils(List<Ticket> tickets, Queue<Ticket> highQ, Queue<Ticket> normalQ, Deque<Ticket> served) {
        this.tickets = tickets;
        this.highQ = highQ;
        this.normalQ = normalQ;
        this.served = served;
    }
    
    //recursividad
     public void classifyRec(List<Ticket> list, int idx, Queue<Ticket> highQ, Queue<Ticket> normalQ){
        if (idx == list.size()) { //caso base
            return;
        }
        //Paso recursivo:
        //- Sacar un elemento con poll().
        //- Mostrar el ticket atendido.
        //- Agregarlo al Stack served.
        //- Llamar nuevamente al método hasta vaciar la cola.
        //variable temporal
        Ticket actual = list.get(idx); 
        if ("HIGH".equals(actual.getLevel())) { 
            highQ.offer(actual);
        }else{
            normalQ.offer(actual);
        }
        classifyRec(list, idx+1, highQ, normalQ); 

     }
      public void attendQueueRec(Queue<Ticket> q, Queue<Ticket> served){ //
        if (q.isEmpty()) {
            return;
        }
        //paso recursivo
        // Ticket q 
         Ticket actual = q.poll(); 
            
        System.out.println("Atendiendo  "+actual);

        getServed().push(actual); 
        attendQueueRec(q, served);
    }

     public List<Ticket> getTickets() {
         return tickets;
     }

     public void setTickets(List<Ticket> tickets) {
         this.tickets = tickets;
     }

     public Queue<Ticket> getHighQ() {
         return highQ;
     }

     public void setHighQ(Queue<Ticket> highQ) {
         this.highQ = highQ;
     }

     public Queue<Ticket> getNormalQ() {
         return normalQ;
     }

     public void setNormalQ(Queue<Ticket> normalQ) {
         this.normalQ = normalQ;
     }

     public Deque<Ticket> getServed() {
         return served;
     }

     public void setServed(Deque<Ticket> served) {
         this.served = served;
     }
}