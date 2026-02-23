package org.powersa.camel;

import org.apache.camel.main.Main;

public final class EsbRouter {

  private EsbRouter() {
  }

  public static void main(String[] args) throws Exception {
      // use Camels Main class
      Main main = new Main(EsbRouter.class);
      // now keep the application running until the JVM is terminated (ctrl + c or sigterm)
      main.run(args);
  }
}
