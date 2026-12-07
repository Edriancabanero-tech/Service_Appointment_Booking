public class DaySchedule implements Schedulable{
private TimeSlot []slots;
public DaySchedule(Timeslot[]slots){
    this.slots = slots;
}
public int getSlotcount(){
    return.slots.length;
}
public boolean isValidSlot(int slotNumber){
    return slotNumber>= 1 && slotNumber <=slots.length;
}
public TimeSlot getSlot(int slotNumber){
    return slot[slotNumber-1];
}
    public void DisplaySlots(){
        for(int i = 0; 1<= slots.length;i++){
            System.out.println((i+1) "." + slots  [ i ].getTime() + " - " + slotsp[i].getStatus());
        }

}

