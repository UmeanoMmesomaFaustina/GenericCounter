public class CheckAnnotation {
    public static void main(String[] args) {

        Feature1 myFeature = new Feature1("AI personalisation");
        Feature2 myFeature2 = new Feature2("offline ");
        Feature3 myFeature3 = new Feature3("Dark Mode Toggle");

      if(  myFeature3.getClass().isAnnotationPresent(EnhancementRequest.class)){
          System.out.println("This has an Enhancement request annotation");

          EnhancementRequest request = myFeature3.getClass().getAnnotation(EnhancementRequest.class);

          System.out.println(" Enhancement Details:");
          System.out.println(" ID: " + request.id());
          System.out.println(" Synopsis: " + request.synopsis());
          System.out.println("Engineer: " + request.engineer());
          System.out.println("Date: " + request.date());

      } else {
          System.out.println("This does not have an Enhancement request annotation");
      }
    }
}

