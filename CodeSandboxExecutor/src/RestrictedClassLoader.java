package CodeSandboxExecutor.src;

import java.io.*;

public class RestrictedClassLoader extends ClassLoader {
    private final String basePath;

    public RestrictedClassLoader(String basePath) {
        this.basePath = basePath;
    }

    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        try {
            File file = new File(basePath + "/" + name.replace('.', '/') + ".class");
            byte[] bytes = loadClassBytes(file);
            return defineClass(name, bytes, 0, bytes.length);
        } catch (IOException e) {
            throw new ClassNotFoundException(name);
        }
    }

    private byte[] loadClassBytes(File file) throws IOException {
        try (InputStream is = new FileInputStream(file)) {
            return is.readAllBytes();
        }
    }
}
