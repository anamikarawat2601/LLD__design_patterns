package strategy_design_pattern;

//--Strategy Interface for Walk;
abstract class WalkableRobot{
 public abstract void  walk();
  
};

//-- concrete Strategies for walk;
class NormalWalk extends WalkableRobot{
    @Override
    public void walk(){
        System.out.println("walking normally...");

    }
};

class NoWalk extends WalkableRobot{
     @Override
    public void walk(){
        System.out.println("cannot walk...");

    }
};


//Strategy interface for talk;
abstract class TalkableRobot{
    public abstract  void talk();

};

class NormalTalk extends TalkableRobot{
  @Override
    public void talk(){
        System.out.println("normally talking...");

    }
};
class NoTalk extends TalkableRobot{
    @Override
    public void talk(){
        System.out.println("no talk..");

    }
};



 abstract class FlyableRobot{
 public abstract void  fly();
 }

 class NormalFly extends FlyableRobot{
  @Override
    public void fly(){
        System.out.println("normally flying...");

    }
};
class NoFly extends FlyableRobot{
    @Override
    public void fly(){
        System.out.println("no fl..");

    }
};

//Robot base class 
abstract class Robot{
    WalkableRobot walkBehavior;
    TalkableRobot talkBehavior;
    FlyableRobot flyBehavior;
    public Robot(WalkableRobot w,TalkableRobot t,FlyableRobot f){
        this.walkBehavior=w;
        this.talkBehavior=t;
        this.flyBehavior=f;

    }
    //dumb functions
    void walk(){
        walkBehavior.walk();

    }
    void talk(){
        talkBehavior.talk();
    }
    void fly(){
        flyBehavior.fly();
    }

   public  abstract void projection();
};

class CompanionRobot extends Robot {
    public CompanionRobot(WalkableRobot w, TalkableRobot t, FlyableRobot f) {
        super(w, t, f);
    }

    @Override
    public void projection() {
        System.out.println("I am a companion robot! I help humans socially.");
    }
};

class WorkerRobot extends Robot {
    public WorkerRobot(WalkableRobot w, TalkableRobot t, FlyableRobot f) {
        super(w, t, f);
    }

    @Override
    public void projection() {
        System.out.println("I am a worker robot! I help with tasks and labor.");
    }
};

public class StrategyDesignPattern {
  public static void main(String[] args) {
        // Companion robot that can walk, talk, but cannot fly
        Robot companion = new CompanionRobot(new NormalWalk(), new NormalTalk(), new NoFly());
        companion.projection();
        companion.walk();
        companion.talk();
        companion.fly();

        System.out.println("-----");

        // Worker robot that can walk but cannot talk or fly
        Robot worker = new WorkerRobot(new NormalWalk(), new NoTalk(), new NoFly());
        worker.projection();
        worker.walk();
        worker.talk();
        worker.fly();

        System.out.println("-----");

        // Change strategy at runtime (upgrade worker robot to fly!)
        worker.flyBehavior = new NormalFly();
        System.out.println("Upgrading Worker Robot with flying ability...");
        worker.fly();
    }   
}
