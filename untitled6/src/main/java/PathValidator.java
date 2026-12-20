import java.nio.file.InvalidPathException;
import java.nio.file.Path;


public class PathValidator {
    public static Path resolveSafe(Path baseDir, String relativeFile) {
        if (baseDir == null || relativeFile == null || relativeFile.isBlank()) {
            return null;
        }
        try {
            Path base = baseDir.toAbsolutePath().normalize();
            Path resolved = base.resolve(relativeFile).normalize();
            return resolved.startsWith(base) ? resolved : null;
        } catch (InvalidPathException e) {
            return null;
        }
    }

    public static void main(String[] args) {
        Path base = Path.of("workspace", "reports").toAbsolutePath().normalize();
        System.out.println(resolveSafe(base, "2026/q1.txt"));      // .../workspace/reports/2026/q1.txt
        System.out.println(resolveSafe(base, "../../etc/passwd")); // null
    }
}