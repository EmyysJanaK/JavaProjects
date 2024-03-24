package CodeSandboxExecutor;

public class SandboxSecurityManager extends SecurityManager {
    @Override
    public void checkPermission(java.security.Permission perm) {
        // Allow basic permissions
    }

    @Override
    public void checkExit(int status) {
        throw new SecurityException("System exit not allowed.");
    }

    @Override
    public void checkRead(String file) {
        throw new SecurityException("File read not allowed.");
    }

    @Override
    public void checkWrite(String file) {
        throw new SecurityException("File write not allowed.");
    }

    @Override
    public void checkDelete(String file) {
        throw new SecurityException("File delete not allowed.");
    }

    @Override
    public void checkConnect(String host, int port) {
        throw new SecurityException("Network not allowed.");
    }

    @Override
    public void checkAccept(String host, int port) {
        throw new SecurityException("Network accept not allowed.");
    }

    @Override
    public void checkPropertiesAccess() {
        throw new SecurityException("System properties access not allowed.");
    }

    @Override
    public void checkPackageAccess(String pkg) {
        throw new SecurityException("Package access not allowed.");
    }

    @Override
    public void checkPackageDefinition(String pkg) {
        throw new SecurityException("Package definition not allowed.");
    }
}