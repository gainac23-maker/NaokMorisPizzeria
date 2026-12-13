import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Dough here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Dough extends Ingredients
{       boolean rolled = false;
        boolean SAWCED = false;
        boolean cheesed = false;
    public void act(){
        super.act();
        // 0. Call getPlaced method:
        getPlaced();
        // 1. Call getRolled method:
        getRolled();
        // 2. Call getSAWCED method:
        getSAWCED();
        // 3. Call getCheesed method:
        getCheesed();
    
    }
    public Dough()
    {
        super();
        
    }
    public void getPlaced(){
        if (Greenfoot.mouseDragEnded(this) && this.getX() > 200 &&
        this.getX() < 400 && this.getY() > 150 && this.getY() < 300){
            
            this.setLocation(300, 225);
        }
    }
    public void getRolled(){
        Pizzeria world = (Pizzeria) getWorld();
        if (rolled == false && Math.abs(getX() - world.baseRoller.getX()) < 40 && 
        Math.abs(getY() - world.baseRoller.getY()) < 20){
            this.setImage("RolledDough.png");
            rolled = true;
        }
    }
    public void getSAWCED(){
        Pizzeria world = (Pizzeria) getWorld();
        if (rolled == true && SAWCED == false && cheesed == false && Math.abs(getX() - world.baseSAWCE.getX()) < 70 && 
        Math.abs(getY() - world.baseSAWCE.getY()) < 40){
            this.setImage("TomatoDough.png");
            SAWCED = true;
            use(SAWCE.class);
        }
    }
    public void getCheesed(){
        Pizzeria world = (Pizzeria) getWorld();
        if (rolled == true && SAWCED == true && cheesed ==false && Math.abs(getX() - world.baseCheese.getX()) < 70 && 
        Math.abs(getY() - world.baseCheese.getY()) < 40){
            this.setImage("ReadyDough.png");
            cheesed = true;
            use(Cheese.class);
        }
    }
}
