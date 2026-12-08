public interface Schedulable{
    boolean book(int slot, String customer, Service service);
    boolean cancel(int slot);
}