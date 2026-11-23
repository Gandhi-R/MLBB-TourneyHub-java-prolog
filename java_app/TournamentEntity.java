
public class TournamentEntity {
    protected String id;
    protected String name;

    public TournamentEntity(String id, String name){
        this.id=id;
        this.name=name;
    }

    public String getId(){return id;}
    public String getName(){return name;}

    public abstract String getSummary();
    
}

















