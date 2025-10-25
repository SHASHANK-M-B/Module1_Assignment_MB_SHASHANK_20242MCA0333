import java.lang.annotation.*;
import java.lang.reflect.*;


@Retention(RetentionPolicy.RUNTIME)
@interface LogExecutionTime {}

public class LogTest {

  @LogExecutionTime
  public void processData() throws InterruptedException {
    Thread.sleep(1000); 
  }

  public static void main(String[] args) throws Exception {
    LogTest obj = new LogTest();
    Method m = obj.getClass().getMethod("processData");

    if (m.isAnnotationPresent(LogExecutionTime.class)) {
      long start = System.currentTimeMillis();
      m.invoke(obj);
      long end = System.currentTimeMillis();
      System.out.println("Method " + m.getName() + " executed in " + (end - start) + " ms");
    }
  }
}
