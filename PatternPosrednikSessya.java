interface Mediator {
    void notify(Component sender, String event);
}

abstract class Component {
    protected Mediator mediator;
    public Component(Mediator mediator) {
        this.mediator = mediator;
    }
    public void send(String event) {
        mediator.notify(this, event);
    }
}

class TicketModule extends Component {
    public TicketModule(Mediator mediator) {
        super(mediator);
    }
    public void createTicket() {
        System.out.println("Заявка создана.");
        send("ticketCreated");
    }
}

class TimeTrackingModule extends Component {
    public TimeTrackingModule(Mediator mediator) {
        super(mediator);
    }
    public void logTime() {
        System.out.println("Учёт времени выполнен.");
    }
}

class NotificationModule extends Component {
    public NotificationModule(Mediator mediator) {
        super(mediator);
    }
    public void sendNotification(String message) {
        System.out.println("Уведомление: " + message);
    }
}

class ReportModule extends Component {
    public ReportModule(Mediator mediator) {
        super(mediator);
    }
    public void generateReport() {
        System.out.println("Отчёт сформирован.");
    }
}

class ProjectMediator implements Mediator {
    private TicketModule ticketModule;
    private TimeTrackingModule timeTrackingModule;
    private NotificationModule notificationModule;
    private ReportModule reportModule;

    public void setModules(TicketModule t, TimeTrackingModule tt, NotificationModule n, ReportModule r) {
        this.ticketModule = t;
        this.timeTrackingModule = tt;
        this.notificationModule = n;
        this.reportModule = r;
    }

    @Override
    public void notify(Component sender, String event) {
        if (event.equals("ticketCreated")) {
            timeTrackingModule.logTime();
            notificationModule.sendNotification("Новая задача создана!");
            reportModule.generateReport();
        }
    }
}
public class Main {
    public static void main(String[] args) {
        ProjectMediator mediator = new ProjectMediator();
        TicketModule ticket = new TicketModule(mediator);
        TimeTrackingModule timeTracking = new TimeTrackingModule(mediator);
        NotificationModule notification = new NotificationModule(mediator);
        ReportModule report = new ReportModule(mediator);
        mediator.setModules(ticket, timeTracking, notification, report);
        
        ticket.createTicket();
    }
}
