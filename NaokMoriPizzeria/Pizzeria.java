import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Pizzeria here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Pizzeria extends World
{
    
    public Basil baseBasil;
    public Cheese baseCheese;
    public Dough baseDough;
    public Mushrooms baseMushrooms;
    public Olives baseOlives;
    public Pepperoni basePepperoni;
    public SAWCE baseSAWCE;
    public Sausage baseSausage;
    public RollingPin baseRoller;
    
    
    public Pizzeria()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1); 
        setPaintOrder(RollingPin.class, Basil.class, Olives.class, Mushrooms.class, Sausage.class, 
        Pepperoni.class, Cheese.class, SAWCE.class, Dough.class );
        prepare();
    }
    
    public void prepare(){
        baseBasil = new Basil();
        baseCheese = new Cheese(); 
        baseDough = new Dough();
        baseMushrooms = new Mushrooms();
        baseOlives = new Olives();
        basePepperoni = new Pepperoni();
        baseSAWCE = new SAWCE();
        baseSausage = new Sausage();
        baseRoller = new RollingPin();
        
        
        addObject(basePepperoni, 527, 105);
        addObject(baseSausage, 572, 105);
        addObject(baseOlives, 527, 155);
        addObject(baseMushrooms, 572, 155);
        addObject(baseBasil, 550, 205);
        addObject(baseSAWCE, 550, 300);
        addObject(baseCheese, 45, 160);
        addObject(baseDough, 45, 300);
        addObject(baseRoller, 400, 85);
        
    }
}
