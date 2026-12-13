import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Ingredients here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ingredients extends Actor
{
    /**
     * Act - do whatever the Ingredients wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */

    public void act()
    {
       if (Greenfoot.mouseDragged(this)){
        MouseInfo userMouse = Greenfoot.getMouseInfo();
        setLocation(userMouse.getX(), userMouse.getY());
        }
    }
    public void use(Class clss){
        Actor actor = getOneObjectAtOffset(0,0,clss);
        if(actor != null){
        getWorld().removeObject(actor);
    }
}
}
