public class threading {
    public static void main(String[] args) {
        System.out.println("main thread id is: "+ Thread.currentThread().getId());
        new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("new thread is: "+ Thread.currentThread().getId());
            }
        }).start();
        try{
            Thread.sleep(3000);
        }catch(Exception e){
            System.out.println("exception came in threading");
        }
        System.out.println("main ends");
    }
}
