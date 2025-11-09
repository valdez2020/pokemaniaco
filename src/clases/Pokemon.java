package clases;

public abstract class Pokemon {

  protected int num_pokedex;
  protected String nombre;
  protected double peso;
  protected char sexo;
  protected int temporada;
  protected String tipo;


  public abstract void atacarPlacaje();
  public abstract void atacarAraniazo();
  public abstract void atacarMordisco();

}
