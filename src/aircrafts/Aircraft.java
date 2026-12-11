import src.coordinates.Coordinates;

public abstract class Aircraft {
    protected long id;
    protected String name;
    protected Coordinates coordinates;
    
    Aircraft(long p_id, String p_name, Coordinates p_coordinates) {
        this.name = p_name;
        this.coordinates = p_coordinates;
    }
}