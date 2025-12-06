import java.net.*;
import java.util.*;

public class client {

    public static void main(String[] args) {
        try {
            
            WriteThreadApp w = new WriteThreadApp(2001);
            ReadThreadApp r = new ReadThreadApp(2000);
            w.start();
            r.start();

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}