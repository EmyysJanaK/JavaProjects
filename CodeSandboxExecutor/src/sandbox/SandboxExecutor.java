package sandbox;
import java.io.*;

public class SandboxExecutor {
    public static void main(String[] args) {
        System.setSecurityManager(new SandboxSecurityManager());

        RestrictedClassLoader classLoader = new RestrictedClassLoader("usercode");

        try {
            Class<?> userClass = classLoader.loadClass("UserProgram");
            userClass.getMethod("main", String[].class).invoke(null, (Object) new String[]{});
        } catch (Exception e) {
            System.out.println("Security Exception: " + e.getCause());
        } finally {
            System.setSecurityManager(null); // Reset
        }
    }
}
