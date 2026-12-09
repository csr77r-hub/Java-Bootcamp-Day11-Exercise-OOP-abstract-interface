//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    MovablePoint movablePoint = new MovablePoint(10, 20, 15, 25);
    MovablePoint movablePoint2 = new MovablePoint(5, 15, 20, 30);
    MovablePoint movablePoint3 = new MovablePoint(40, 20, 50, 60);

    System.out.println("x= "+movablePoint.getX()+
            "\ny= "+movablePoint.getY()+
            "\nxSpeed= "+movablePoint.getxSpeed()+
            "\nySpeed= "+movablePoint.getySpeed());
    System.out.println("\nAfter move1:-------------------------------------------------------\n ");
    movablePoint.moveUp();
    movablePoint.moveDown();
    movablePoint.moveLeft();
    movablePoint.moveRight();
    System.out.println("\n-------------------------------------------------------------------\n ");

    System.out.println("x= "+movablePoint2.getX()+
            "\ny= "+movablePoint2.getY()+
            "\nxSpeed= "+movablePoint2.getxSpeed()+
            "\nySpeed= "+movablePoint2.getySpeed());
    System.out.println("\nAfter move2:-------------------------------------------------------\n ");
    movablePoint2.moveUp();
    movablePoint2.moveDown();
    movablePoint2.moveLeft();
    movablePoint2.moveRight();
    System.out.println("\n-------------------------------------------------------------------\n ");

    System.out.println("x= "+movablePoint3.getX()+
            "\ny= "+movablePoint3.getY()+
            "\nxSpeed= "+movablePoint3.getxSpeed()+
            "\nySpeed= "+movablePoint3.getySpeed());
    System.out.println("\nAfter move3:-------------------------------------------------------\n ");
    movablePoint3.moveUp();
    movablePoint3.moveDown();
    movablePoint3.moveLeft();
    movablePoint3.moveRight();


}
