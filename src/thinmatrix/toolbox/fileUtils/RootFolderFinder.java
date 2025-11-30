package thinmatrix.toolbox.fileUtils;

import thinmatrix.toolbox.errors.ErrorManager;
import thinmatrix.toolbox.errors.ProgramError;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Fail-safe way to find the root folder of the game, where the resources are located. Tests multiple different ways until the folder is found.
 */
public class RootFolderFinder {

    public static File getRootFolder(String exampleFile) {
        List<Exception> exceptions = new ArrayList<>();
        try {
            return getFolderWithResource(exampleFile);
        } catch (Exception e) {
            exceptions.add(e);
        }
        try {
            return getFolderWithProtectionDomain(exampleFile);
        } catch (Exception e) {
            exceptions.add(e);
        }
        try {
            return getFolderResourceComplex(exampleFile);
        } catch (Exception e) {
            exceptions.add(e);
        }
        try {
            return getFolderBasic(exampleFile);
        } catch (Exception e) {
            exceptions.add(e);
        }
        ErrorManager.crashWithUserAlert("Failed to find root folder", "The game was unable to find where the game's root folder is. Please send the below error message to thinmatrix@gmail.com", convertExceptionsToString(exceptions));
        return null;
    }

    private static File getFolderWithProtectionDomain(String exampleFile) throws Exception {
        File folder = new File(RootFolderFinder.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getParentFile();
        if (isCorrectFolder(folder, exampleFile))
            return folder;
        throw new ProgramError("Failed to get root folder - protection domain. Folder: " + folder.getAbsolutePath());
    }

    private static File getFolderWithResource(String exampleFile) throws Exception {
        File folder = new File(ClassLoader.getSystemClassLoader().getResource(".").toURI());
        if (isCorrectFolder(folder, exampleFile))
            return folder;
        throw new ProgramError("Failed to get root folder - class loader. Folder: " + folder.getAbsolutePath());
    }

    private static File getFolderResourceComplex(String exampleFile) throws Exception {
        Class<RootFolderFinder> clazz = RootFolderFinder.class;
        URL classResource = clazz.getResource(clazz.getSimpleName() + ".class");
        if (classResource == null) {
            throw new ProgramError("Failed to get root folder - class resource: class resource is null");
        }
        String path = classResource.toString();
        if(path.startsWith("jar:file:")) {
            path = path.replaceAll("^jar:(file:.*[.]jar)!/.*", "$1");
        }
        File folder = new File(new URL(path).toURI().getPath()).getParentFile();
        if (isCorrectFolder(folder, exampleFile))
            return folder;
        throw new ProgramError("Failed to get root folder - class resource. Folder: " + folder.getAbsolutePath());
    }

    private static File getFolderBasic(String exampleFile) throws Exception {
        File folder = new File(".");
        if (isCorrectFolder(folder, exampleFile))
            return folder;
        throw new ProgramError("Failed to get root folder - class loader. Folder: " + folder.getAbsolutePath());
    }

    private static boolean isCorrectFolder(File folder, String exampleFile) {
        return new File(folder, exampleFile).exists();
    }

    private static String convertExceptionsToString(List<Exception> exceptions) {
        StringBuilder sb = new StringBuilder();
        for (Exception e : exceptions) {
            sb.append(System.lineSeparator());
            sb.append(e.getMessage());
            sb.append(System.lineSeparator());
        }
        return sb.toString();
    }

}
