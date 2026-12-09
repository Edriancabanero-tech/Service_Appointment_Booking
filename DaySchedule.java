public class DaySchedule implements Schedulable{

private TimeSlot[] slots;

    public DaySchedule(TimeSlot[]slots){
        this.slots = slots;
    }

    public int getSlotcount(){
        return slots.length;
    }

    public boolean isValidSlot(int slotNumber){
        return slotNumber>= 1 && slotNumber <=slots.length;
    }

    public TimeSlot getSlot(int slotNumber){
        return slots[slotNumber-1];
    }

    public void displaySlots(){
        for(int i = 0; i < slots.length; i++){
            System.out.println((i + 1) + ". " + slots[i].getTime() + " - " + slots[i].getStatus());
        }

    }

    @Override 
    public boolean book(int slot, String customer, Service service){
        if(!isValidSlot(slot)){
            return false;
        }
        if(slots[slot -1].isTaken()) {
            return false;
        }

        slots[slot -1].markTaken(customer, service);
        return true;
    }

    @Override 
    public boolean cancel(int slot){
        if(!isValidSlot(slot)){
            return false;
        }

        if(!slots[slot - 1].isTaken()){
            return false;
        }

        slots[slot - 1].markOpen();
        return true;
    }

}

