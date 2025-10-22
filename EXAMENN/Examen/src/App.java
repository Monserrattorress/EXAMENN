public class App {
    public static void main(String[] args) throws Exception {
        Ticket t1 = new Ticket(1, "HIGH", "Falla crítica");
        Ticket t2 = new Ticket(2, "NORMAL", "Consulta general");
        Ticket t3 = new Ticket(3, "HIGH", "Corte del servicio");
        Ticket t4 = new Ticket(4, "NORMAL", "Solicitud de info");
        Ticket t5 = new Ticket(5, "NORMAL", "Duda de facturación");
        Ticket t6 = new Ticket(6, "HIGH", "Urgente de cliente VIP");

        Utils u = new Utils(); 
        u.getTickets().add(t1);
        u.getTickets().add(t2);
        u.getTickets().add(t3);
        u.getTickets().add(t4);
        u.getTickets().add(t5);
        u.getTickets().add(t6);

        //mandar a llamar mi recursividad
        
        System.out.println("LISTA ORIGINAL");
        for (Ticket a : u.getTickets()) {
            System.out.println(a);
            
        }
        System.out.println("--------------------------------------------------------------");
        System.out.println("Atendiendo HIGH");

       u.classifyRec(u.getTickets(), 0, u.getHighQ(), u.getNormalQ());

       u.attendQueueRec(u.getHighQ(), u.getServed()); 
       System.out.println("--------------------------------------------------------------");
       System.out.println("Atendiendo NORMAL");

       u.attendQueueRec(u.getNormalQ(), u.getServed());
        System.out.println("------------------------------------------------------------");
       while (!u.getServed().isEmpty()) { 
        System.out.println("Pila " + u.getServed().pop());
       } 
    }
}
