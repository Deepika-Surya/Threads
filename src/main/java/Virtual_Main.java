public class Virtual_Main {
    public static void main(String[] args) throws InterruptedException {

        for (int i = 1; i <= 20; i++) {
            GitHub_VirtualThread virtualThread = new GitHub_VirtualThread(i);
            Thread.startVirtualThread(virtualThread);
        }
        Thread.sleep(3000);

        System.out.println("Virtual threads completed");
    }
}
