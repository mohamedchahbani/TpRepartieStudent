public class server {
    public static void main(String[] args) {
        try {
            
            WriteThreadApp w = new WriteThreadApp(2000);
            ReadThreadApp r = new ReadThreadApp(2001);
            w.start();
            r.start();

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
