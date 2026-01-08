package org.apache.commons.io;

import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.db2;
import com.oplus.aiunit.vision.fd3;
import com.oplus.aiunit.vision.gci;
import com.oplus.aiunit.vision.gfc;
import com.oplus.aiunit.vision.jfc;
import com.oplus.aiunit.vision.m4l;
import com.oplus.aiunit.vision.n64;
import com.oplus.aiunit.vision.o4b;
import com.oplus.aiunit.vision.pcc;
import com.oplus.aiunit.vision.pw7;
import com.oplus.aiunit.vision.qd1;
import com.oplus.aiunit.vision.qk2;
import com.oplus.aiunit.vision.rac;
import com.oplus.aiunit.vision.rw2;
import com.oplus.aiunit.vision.rw7;
import com.oplus.aiunit.vision.sj3;
import com.oplus.aiunit.vision.tec;
import com.oplus.aiunit.vision.vf9;
import com.oplus.aiunit.vision.ww7;
import com.oplus.aiunit.vision.yw7;
import com.oplus.aiunit.vision.zv7;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.math.BigInteger;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.time.chrono.ChronoLocalDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.Checksum;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.file.AccumulatorPathVisitor;
import org.apache.commons.io.file.Counters;
import org.apache.commons.io.file.PathUtils;
import org.apache.commons.io.file.StandardDeleteOption;
import org.apache.commons.io.filefilter.FileEqualsFileFilter;
import org.apache.commons.io.filefilter.FileFileFilter;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.SuffixFileFilter;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.Uncheck;

/* loaded from: classes3.dex */
public class FileUtils {
    public static final File[] EMPTY_FILE_ARRAY = new File[0];
    public static final long ONE_EB;
    public static final BigInteger ONE_EB_BI;
    public static final long ONE_GB;
    public static final BigInteger ONE_GB_BI;
    public static final long ONE_KB;
    public static final BigInteger ONE_KB_BI;
    public static final long ONE_MB;
    public static final BigInteger ONE_MB_BI;
    public static final long ONE_PB;
    public static final BigInteger ONE_PB_BI;
    public static final long ONE_TB;
    public static final BigInteger ONE_TB_BI;
    public static final BigInteger ONE_YB;
    public static final BigInteger ONE_ZB;

    static {
        BigInteger valueOf = BigInteger.valueOf(1024);
        ONE_KB_BI = valueOf;
        BigInteger multiply = valueOf.multiply(valueOf);
        ONE_MB_BI = multiply;
        BigInteger multiply2 = valueOf.multiply(multiply);
        ONE_GB_BI = multiply2;
        BigInteger multiply3 = valueOf.multiply(multiply2);
        ONE_TB_BI = multiply3;
        BigInteger multiply4 = valueOf.multiply(multiply3);
        ONE_PB_BI = multiply4;
        ONE_EB_BI = valueOf.multiply(multiply4);
        BigInteger multiply5 = BigInteger.valueOf(1024).multiply(BigInteger.valueOf(1152921504606846976L));
        ONE_ZB = multiply5;
        ONE_YB = valueOf.multiply(multiply5);
    }

    public static String byteCountToDisplaySize(BigInteger bigInteger) {
        Objects.requireNonNull(bigInteger, "size");
        BigInteger bigInteger2 = ONE_EB_BI;
        BigInteger divide = bigInteger.divide(bigInteger2);
        BigInteger bigInteger3 = BigInteger.ZERO;
        if (divide.compareTo(bigInteger3) > 0) {
            return bigInteger.divide(bigInteger2) + " EB";
        }
        BigInteger bigInteger4 = ONE_PB_BI;
        if (bigInteger.divide(bigInteger4).compareTo(bigInteger3) > 0) {
            return bigInteger.divide(bigInteger4) + " PB";
        }
        BigInteger bigInteger5 = ONE_TB_BI;
        if (bigInteger.divide(bigInteger5).compareTo(bigInteger3) > 0) {
            return bigInteger.divide(bigInteger5) + " TB";
        }
        BigInteger bigInteger6 = ONE_GB_BI;
        if (bigInteger.divide(bigInteger6).compareTo(bigInteger3) > 0) {
            return bigInteger.divide(bigInteger6) + " GB";
        }
        BigInteger bigInteger7 = ONE_MB_BI;
        if (bigInteger.divide(bigInteger7).compareTo(bigInteger3) > 0) {
            return bigInteger.divide(bigInteger7) + " MB";
        }
        BigInteger bigInteger8 = ONE_KB_BI;
        if (bigInteger.divide(bigInteger8).compareTo(bigInteger3) > 0) {
            return bigInteger.divide(bigInteger8) + " KB";
        }
        return bigInteger + " bytes";
    }

    private static void checkFileExists(File file, String str) {
        Objects.requireNonNull(file, str);
        if (file.isFile()) {
            return;
        }
        if (file.exists()) {
            throw new IllegalArgumentException("Parameter '" + str + "' is not a file: " + file);
        } else if (!Files.isSymbolicLink(file.toPath())) {
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
    }

    private static File checkIsFile(File file, String str) {
        if (file.isFile()) {
            return file;
        }
        throw new IllegalArgumentException(String.format("Parameter '%s' is not a file: %s", str, file));
    }

    public static Checksum checksum(File file, Checksum checksum) {
        checkFileExists(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Objects.requireNonNull(checksum, "checksum");
        CheckedInputStream checkedInputStream = new CheckedInputStream(Files.newInputStream(file.toPath(), new OpenOption[0]), checksum);
        try {
            IOUtils.consume(checkedInputStream);
            checkedInputStream.close();
            return checksum;
        } catch (Throwable th) {
            try {
                checkedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long checksumCRC32(File file) {
        return checksum(file, new CRC32()).getValue();
    }

    public static void cleanDirectory(File file) {
        IOConsumer.forAll(new pw7(), listFiles(file, null));
    }

    private static void cleanDirectoryOnExit(File file) {
        IOConsumer.forAll(new yw7(0), listFiles(file, null));
    }

    public static boolean contentEquals(File file, File file2) {
        boolean exists;
        if (file == null && file2 == null) {
            return true;
        }
        if (file == null || file2 == null || (exists = file.exists()) != file2.exists()) {
            return false;
        }
        if (!exists) {
            return true;
        }
        checkIsFile(file, "file1");
        checkIsFile(file2, "file2");
        if (file.length() != file2.length()) {
            return false;
        }
        if (file.getCanonicalFile().equals(file2.getCanonicalFile())) {
            return true;
        }
        return PathUtils.fileContentEquals(file.toPath(), file2.toPath());
    }

    public static boolean contentEqualsIgnoreEOL(File file, File file2, String str) {
        boolean exists;
        if (file == null && file2 == null) {
            return true;
        }
        if (file == null || file2 == null || (exists = file.exists()) != file2.exists()) {
            return false;
        }
        if (!exists) {
            return true;
        }
        checkFileExists(file, "file1");
        checkFileExists(file2, "file2");
        if (file.getCanonicalFile().equals(file2.getCanonicalFile())) {
            return true;
        }
        Charset charset = Charsets.toCharset(str);
        InputStreamReader inputStreamReader = new InputStreamReader(Files.newInputStream(file.toPath(), new OpenOption[0]), charset);
        try {
            InputStreamReader inputStreamReader2 = new InputStreamReader(Files.newInputStream(file2.toPath(), new OpenOption[0]), charset);
            boolean contentEqualsIgnoreEOL = IOUtils.contentEqualsIgnoreEOL(inputStreamReader, inputStreamReader2);
            inputStreamReader2.close();
            inputStreamReader.close();
            return contentEqualsIgnoreEOL;
        } catch (Throwable th) {
            try {
                inputStreamReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static File[] convertFileCollectionToFileArray(Collection<File> collection) {
        return (File[]) collection.toArray(EMPTY_FILE_ARRAY);
    }

    public static void copyDirectory(File file, File file2) {
        copyDirectory(file, file2, true);
    }

    public static void copyDirectoryToDirectory(File file, File file2) {
        Objects.requireNonNull(file, "sourceDir");
        requireDirectoryIfExists(file2, "destinationDir");
        copyDirectory(file, new File(file2, file.getName()), true);
    }

    public static void copyFile(File file, File file2) {
        copyFile(file, file2, StandardCopyOption.REPLACE_EXISTING);
    }

    public static void copyFileToDirectory(File file, File file2) {
        copyFileToDirectory(file, file2, true);
    }

    public static void copyInputStreamToFile(InputStream inputStream, File file) {
        try {
            copyToFile(inputStream, file);
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void copyToDirectory(File file, File file2) {
        Objects.requireNonNull(file, "sourceFile");
        if (file.isFile()) {
            copyFileToDirectory(file, file2);
        } else if (file.isDirectory()) {
            copyDirectoryToDirectory(file, file2);
        } else {
            throw new FileNotFoundException("The source " + file + " does not exist");
        }
    }

    public static void copyToFile(InputStream inputStream, File file) {
        OutputStream newOutputStream = newOutputStream(file, false);
        try {
            IOUtils.copy(inputStream, newOutputStream);
            if (newOutputStream != null) {
                newOutputStream.close();
            }
        } catch (Throwable th) {
            if (newOutputStream != null) {
                try {
                    newOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void copyURLToFile(URL url, File file) {
        Path path = file.toPath();
        PathUtils.createParentDirectories(path, new FileAttribute[0]);
        Objects.requireNonNull(url);
        PathUtils.copy(new qd1(url), path, StandardCopyOption.REPLACE_EXISTING);
    }

    public static File createParentDirectories(File file) {
        return mkdirs(getParentFile(file));
    }

    public static File current() {
        return PathUtils.current().toFile();
    }

    public static String decodeUrl(String str) {
        int i;
        if (str == null || str.indexOf(37) < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        ByteBuffer allocate = ByteBuffer.allocate(length);
        int i2 = 0;
        while (i2 < length) {
            if (str.charAt(i2) == '%') {
                while (true) {
                    i = i2 + 3;
                    try {
                        try {
                            allocate.put((byte) Integer.parseInt(str.substring(i2 + 1, i), 16));
                            if (i >= length) {
                                break;
                            }
                            try {
                                if (str.charAt(i) != '%') {
                                    break;
                                }
                                i2 = i;
                            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                i2 = i;
                                if (allocate.position() > 0) {
                                    allocate.flip();
                                    sb.append(StandardCharsets.UTF_8.decode(allocate).toString());
                                    allocate.clear();
                                }
                                sb.append(str.charAt(i2));
                                i2++;
                            }
                        } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                        }
                    } finally {
                        if (allocate.position() > 0) {
                            allocate.flip();
                            sb.append(StandardCharsets.UTF_8.decode(allocate).toString());
                            allocate.clear();
                        }
                    }
                }
                i2 = i;
            }
            sb.append(str.charAt(i2));
            i2++;
        }
        return sb.toString();
    }

    public static File delete(File file) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Files.delete(file.toPath());
        return file;
    }

    public static void deleteDirectory(File file) {
        Objects.requireNonNull(file, "directory");
        if (file.exists()) {
            if (!isSymlink(file)) {
                cleanDirectory(file);
            }
            delete(file);
        }
    }

    private static void deleteDirectoryOnExit(File file) {
        if (file.exists()) {
            file.deleteOnExit();
            if (!isSymlink(file)) {
                cleanDirectoryOnExit(file);
            }
        }
    }

    public static boolean deleteQuietly(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.isDirectory()) {
                cleanDirectory(file);
            }
        } catch (Exception unused) {
        }
        try {
            return file.delete();
        } catch (Exception unused2) {
            return false;
        }
    }

    public static boolean directoryContains(File file, File file2) {
        requireDirectoryExists(file, "directory");
        if (file2 == null || !file2.exists()) {
            return false;
        }
        return FilenameUtils.directoryContains(file.getCanonicalPath(), file2.getCanonicalPath());
    }

    private static void doCopyDirectory(File file, File file2, FileFilter fileFilter, List<String> list, boolean z, CopyOption... copyOptionArr) {
        File[] listFiles = listFiles(file, fileFilter);
        requireDirectoryIfExists(file2, "destDir");
        mkdirs(file2);
        for (File file3 : listFiles) {
            File file4 = new File(file2, file3.getName());
            if (list == null || !list.contains(file3.getCanonicalPath())) {
                if (file3.isDirectory()) {
                    doCopyDirectory(file3, file4, fileFilter, list, z, copyOptionArr);
                } else {
                    copyFile(file3, file4, z, copyOptionArr);
                }
            }
        }
        if (z) {
            setTimes(file, file2);
        }
    }

    public static void forceDelete(File file) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        try {
            Counters.PathCounters delete = PathUtils.delete(file.toPath(), PathUtils.EMPTY_LINK_OPTION_ARRAY, StandardDeleteOption.OVERRIDE_READ_ONLY);
            if (delete.getFileCounter().get() < 1 && delete.getDirectoryCounter().get() < 1) {
                throw new FileNotFoundException(zv7.a("File does not exist: ", file));
            }
        } catch (IOException e) {
            throw new IOException(zv7.a("Cannot delete file: ", file), e);
        }
    }

    public static void forceDeleteOnExit(File file) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        if (file.isDirectory()) {
            deleteDirectoryOnExit(file);
        } else {
            file.deleteOnExit();
        }
    }

    public static void forceMkdir(File file) {
        mkdirs(file);
    }

    public static void forceMkdirParent(File file) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        forceMkdir(getParentFile(file));
    }

    public static File getFile(File file, String... strArr) {
        Objects.requireNonNull(file, "directory");
        Objects.requireNonNull(strArr, "names");
        for (String str : strArr) {
            file = new File(file, str);
        }
        return file;
    }

    private static File getParentFile(File file) {
        if (file == null) {
            return null;
        }
        return file.getParentFile();
    }

    public static File getTempDirectory() {
        return new File(getTempDirectoryPath());
    }

    public static String getTempDirectoryPath() {
        return System.getProperty("java.io.tmpdir");
    }

    public static File getUserDirectory() {
        return new File(getUserDirectoryPath());
    }

    public static String getUserDirectoryPath() {
        return System.getProperty("user.home");
    }

    public static boolean isDirectory(File file, LinkOption... linkOptionArr) {
        if (file == null || !Files.isDirectory(file.toPath(), linkOptionArr)) {
            return false;
        }
        return true;
    }

    public static boolean isEmptyDirectory(File file) {
        return PathUtils.isEmptyDirectory(file.toPath());
    }

    public static boolean isFileNewer(File file, ChronoLocalDate chronoLocalDate) {
        return isFileNewer(file, chronoLocalDate, LocalTime.MAX);
    }

    public static boolean isFileOlder(File file, ChronoLocalDate chronoLocalDate) {
        return isFileOlder(file, chronoLocalDate, LocalTime.MAX);
    }

    public static boolean isRegularFile(File file, LinkOption... linkOptionArr) {
        if (file == null || !Files.isRegularFile(file.toPath(), linkOptionArr)) {
            return false;
        }
        return true;
    }

    public static boolean isSymlink(File file) {
        if (file == null || !Files.isSymbolicLink(file.toPath())) {
            return false;
        }
        return true;
    }

    public static Iterator<File> iterateFiles(File file, IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2) {
        return listFiles(file, iOFileFilter, iOFileFilter2).iterator();
    }

    public static Iterator<File> iterateFilesAndDirs(File file, IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2) {
        return listFilesAndDirs(file, iOFileFilter, iOFileFilter2).iterator();
    }

    public static /* synthetic */ Boolean lambda$isFileNewer$0(File file, ChronoZonedDateTime chronoZonedDateTime) {
        return Boolean.valueOf(PathUtils.isNewer(file.toPath(), chronoZonedDateTime, new LinkOption[0]));
    }

    public static /* synthetic */ Boolean lambda$isFileNewer$1(File file, File file2) {
        return Boolean.valueOf(PathUtils.isNewer(file.toPath(), file2.toPath()));
    }

    public static /* synthetic */ Boolean lambda$isFileNewer$2(File file, Instant instant) {
        return Boolean.valueOf(PathUtils.isNewer(file.toPath(), instant, new LinkOption[0]));
    }

    public static /* synthetic */ Boolean lambda$isFileNewer$3(File file, long j) {
        return Boolean.valueOf(PathUtils.isNewer(file.toPath(), j, new LinkOption[0]));
    }

    public static /* synthetic */ Boolean lambda$isFileOlder$4(File file, File file2) {
        return Boolean.valueOf(PathUtils.isOlder(file.toPath(), file2.toPath()));
    }

    public static /* synthetic */ Boolean lambda$isFileOlder$5(File file, Instant instant) {
        return Boolean.valueOf(PathUtils.isOlder(file.toPath(), instant, new LinkOption[0]));
    }

    public static /* synthetic */ Boolean lambda$isFileOlder$6(File file, long j) {
        return Boolean.valueOf(PathUtils.isOlder(file.toPath(), j, new LinkOption[0]));
    }

    public static /* synthetic */ AccumulatorPathVisitor lambda$listFiles$9(IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2, File file) {
        return listAccumulate(file, FileFileFilter.INSTANCE.and(iOFileFilter), iOFileFilter2, FileVisitOption.FOLLOW_LINKS);
    }

    public static /* synthetic */ AccumulatorPathVisitor lambda$listFilesAndDirs$11(IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2, File file) {
        return listAccumulate(file, iOFileFilter, iOFileFilter2, FileVisitOption.FOLLOW_LINKS);
    }

    public static /* synthetic */ InputStream lambda$readFileToString$12(File file) {
        return Files.newInputStream(file.toPath(), new OpenOption[0]);
    }

    public static /* synthetic */ Long lambda$sizeOf$13(File file) {
        return Long.valueOf(PathUtils.sizeOf(file.toPath()));
    }

    public static /* synthetic */ BigInteger lambda$sizeOfAsBigInteger$14(File file) {
        return PathUtils.sizeOfAsBigInteger(file.toPath());
    }

    public static /* synthetic */ Long lambda$sizeOfDirectory$15(File file) {
        return Long.valueOf(PathUtils.sizeOfDirectory(file.toPath()));
    }

    public static /* synthetic */ BigInteger lambda$sizeOfDirectoryAsBigInteger$16(File file) {
        return PathUtils.sizeOfDirectoryAsBigInteger(file.toPath());
    }

    public static /* synthetic */ String[] lambda$toSuffixes$18(int i) {
        return new String[i];
    }

    public static long lastModified(File file) {
        return lastModifiedFileTime(file).toMillis();
    }

    public static FileTime lastModifiedFileTime(File file) {
        Path path = file.toPath();
        Objects.requireNonNull(path, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return Files.getLastModifiedTime(path, new LinkOption[0]);
    }

    public static long lastModifiedUnchecked(File file) {
        return ((Long) Uncheck.apply(new gci(1), file)).longValue();
    }

    public static LineIterator lineIterator(File file) {
        return lineIterator(file, null);
    }

    private static AccumulatorPathVisitor listAccumulate(File file, IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2, FileVisitOption... fileVisitOptionArr) {
        boolean z;
        if (iOFileFilter2 != null) {
            z = true;
        } else {
            z = false;
        }
        IOFileFilter fileEqualsFileFilter = new FileEqualsFileFilter(file);
        if (z) {
            fileEqualsFileFilter = fileEqualsFileFilter.or(iOFileFilter2);
        }
        AccumulatorPathVisitor accumulatorPathVisitor = new AccumulatorPathVisitor(Counters.noopPathCounters(), iOFileFilter, fileEqualsFileFilter, new rw7());
        HashSet hashSet = new HashSet();
        if (fileVisitOptionArr != null) {
            Collections.addAll(hashSet, fileVisitOptionArr);
        }
        Files.walkFileTree(file.toPath(), hashSet, toMaxDepth(z), accumulatorPathVisitor);
        return accumulatorPathVisitor;
    }

    private static File[] listFiles(File file, FileFilter fileFilter) {
        requireDirectoryExists(file, "directory");
        File[] listFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        if (listFiles != null) {
            return listFiles;
        }
        throw new IOException(zv7.a("Unknown I/O error listing contents of directory: ", file));
    }

    public static Collection<File> listFilesAndDirs(File file, IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2) {
        AccumulatorPathVisitor accumulatorPathVisitor = (AccumulatorPathVisitor) Uncheck.apply(new db2(iOFileFilter, iOFileFilter2), file);
        List<Path> fileList = accumulatorPathVisitor.getFileList();
        fileList.addAll(accumulatorPathVisitor.getDirList());
        return toList(fileList.stream().map(new jfc(3)));
    }

    private static File mkdirs(File file) {
        if (file == null || file.mkdirs() || file.isDirectory()) {
            return file;
        }
        throw new IOException("Cannot create directory '" + file + "'.");
    }

    public static void moveDirectory(File file, File file2) {
        Objects.requireNonNull(file2, Downloads.Impl.COLUMN_DESTINATION);
        requireDirectoryExists(file, "srcDir");
        requireAbsent(file2, "destDir");
        if (!file.renameTo(file2)) {
            String canonicalPath = file2.getCanonicalPath();
            if (!canonicalPath.startsWith(file.getCanonicalPath() + File.separator)) {
                copyDirectory(file, file2);
                deleteDirectory(file);
                if (file.exists()) {
                    throw new IOException("Failed to delete original directory '" + file + "' after copy to '" + file2 + "'");
                }
                return;
            }
            throw new IOException("Cannot move directory: " + file + " to a subdirectory of itself: " + file2);
        }
    }

    public static void moveDirectoryToDirectory(File file, File file2, boolean z) {
        validateMoveParameters(file, file2);
        if (!file2.isDirectory()) {
            if (file2.exists()) {
                throw new IOException("Destination '" + file2 + "' is not a directory");
            } else if (z) {
                mkdirs(file2);
            } else {
                throw new FileNotFoundException("Destination directory '" + file2 + "' does not exist [createDestDir=false]");
            }
        }
        moveDirectory(file, new File(file2, file.getName()));
    }

    public static void moveFile(File file, File file2) {
        moveFile(file, file2, StandardCopyOption.COPY_ATTRIBUTES);
    }

    public static void moveFileToDirectory(File file, File file2, boolean z) {
        validateMoveParameters(file, file2);
        if (!file2.exists() && z) {
            mkdirs(file2);
        }
        requireDirectoryExists(file2, "destDir");
        moveFile(file, new File(file2, file.getName()));
    }

    public static void moveToDirectory(File file, File file2, boolean z) {
        validateMoveParameters(file, file2);
        if (file.isDirectory()) {
            moveDirectoryToDirectory(file, file2, z);
        } else {
            moveFileToDirectory(file, file2, z);
        }
    }

    public static OutputStream newOutputStream(File file, boolean z) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return PathUtils.newOutputStream(file.toPath(), z);
    }

    public static FileInputStream openInputStream(File file) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return new FileInputStream(file);
    }

    public static FileOutputStream openOutputStream(File file) {
        return openOutputStream(file, false);
    }

    public static byte[] readFileToByteArray(File file) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return Files.readAllBytes(file.toPath());
    }

    @Deprecated
    public static String readFileToString(File file) {
        return readFileToString(file, Charset.defaultCharset());
    }

    @Deprecated
    public static List<String> readLines(File file) {
        return readLines(file, Charset.defaultCharset());
    }

    private static void requireAbsent(File file, String str) {
        if (file.exists()) {
            throw new FileExistsException(String.format("File element in parameter '%s' already exists: '%s'", str, file));
        }
    }

    private static void requireCanonicalPathsNotEquals(File file, File file2) {
        String canonicalPath = file.getCanonicalPath();
        if (canonicalPath.equals(file2.getCanonicalPath())) {
            throw new IllegalArgumentException(String.format("File canonical paths are equal: '%s' (file1='%s', file2='%s')", canonicalPath, file, file2));
        }
    }

    private static void requireDirectoryExists(File file, String str) {
        Objects.requireNonNull(file, str);
        if (file.isDirectory()) {
            return;
        }
        if (file.exists()) {
            throw new IllegalArgumentException("Parameter '" + str + "' is not a directory: '" + file + "'");
        }
        throw new FileNotFoundException("Directory '" + file + "' does not exist.");
    }

    private static void requireDirectoryIfExists(File file, String str) {
        Objects.requireNonNull(file, str);
        if (file.exists() && !file.isDirectory()) {
            throw new IllegalArgumentException("Parameter '" + str + "' is not a directory: '" + file + "'");
        }
    }

    private static boolean setTimes(File file, File file2) {
        Objects.requireNonNull(file, "sourceFile");
        Objects.requireNonNull(file2, "targetFile");
        try {
            BasicFileAttributes readAttributes = Files.readAttributes(file.toPath(), BasicFileAttributes.class, new LinkOption[0]);
            ((BasicFileAttributeView) Files.getFileAttributeView(file2.toPath(), BasicFileAttributeView.class, new LinkOption[0])).setTimes(readAttributes.lastModifiedTime(), readAttributes.lastAccessTime(), readAttributes.creationTime());
            return true;
        } catch (IOException unused) {
            return file2.setLastModified(file.lastModified());
        }
    }

    public static long sizeOf(File file) {
        return ((Long) Uncheck.get(new rac(file))).longValue();
    }

    public static BigInteger sizeOfAsBigInteger(File file) {
        return (BigInteger) Uncheck.get(new fd3(file, 5));
    }

    public static long sizeOfDirectory(File file) {
        try {
            requireDirectoryExists(file, "directory");
            return ((Long) Uncheck.get(new o4b(file))).longValue();
        } catch (FileNotFoundException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static BigInteger sizeOfDirectoryAsBigInteger(File file) {
        try {
            requireDirectoryExists(file, "directory");
            return (BigInteger) Uncheck.get(new vf9(file, 4));
        } catch (FileNotFoundException e) {
            throw new UncheckedIOException(e);
        }
    }

    /* JADX DEBUG: Type inference failed for r4v3. Raw type applied. Possible types: java.util.stream.Stream<R>, java.util.stream.Stream<java.io.File> */
    public static Stream<File> streamFiles(File file, boolean z, String... strArr) {
        IOFileFilter iOFileFilter;
        if (strArr == null) {
            iOFileFilter = FileFileFilter.INSTANCE;
        } else {
            iOFileFilter = FileFileFilter.INSTANCE.and(new SuffixFileFilter(toSuffixes(strArr)));
        }
        return PathUtils.walk(file.toPath(), iOFileFilter, toMaxDepth(z), false, FileVisitOption.FOLLOW_LINKS).map(new gfc(1));
    }

    public static File toFile(URL url) {
        if (url == null || !BusinessConstants.AI_RECALL_RESOURCE_FILE.equalsIgnoreCase(url.getProtocol())) {
            return null;
        }
        return new File(decodeUrl(url.getFile().replace(IOUtils.DIR_SEPARATOR_UNIX, File.separatorChar)));
    }

    public static File[] toFiles(URL... urlArr) {
        if (IOUtils.length(urlArr) == 0) {
            return EMPTY_FILE_ARRAY;
        }
        File[] fileArr = new File[urlArr.length];
        for (int i = 0; i < urlArr.length; i++) {
            URL url = urlArr[i];
            if (url != null) {
                if (BusinessConstants.AI_RECALL_RESOURCE_FILE.equalsIgnoreCase(url.getProtocol())) {
                    fileArr[i] = toFile(url);
                } else {
                    throw new IllegalArgumentException("Can only convert file URL to a File: " + url);
                }
            }
        }
        return fileArr;
    }

    private static List<File> toList(Stream<File> stream) {
        return (List) stream.collect(Collectors.toList());
    }

    private static int toMaxDepth(boolean z) {
        if (z) {
            return Integer.MAX_VALUE;
        }
        return 1;
    }

    private static String[] toSuffixes(String... strArr) {
        Objects.requireNonNull(strArr, "extensions");
        return (String[]) Stream.of((Object[]) strArr).map(new tec(2)).toArray(new ww7());
    }

    public static URL[] toURLs(File... fileArr) {
        Objects.requireNonNull(fileArr, "files");
        int length = fileArr.length;
        URL[] urlArr = new URL[length];
        for (int i = 0; i < length; i++) {
            urlArr[i] = fileArr[i].toURI().toURL();
        }
        return urlArr;
    }

    public static void touch(File file) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        PathUtils.touch(file.toPath());
    }

    private static void validateMoveParameters(File file, File file2) {
        Objects.requireNonNull(file, "source");
        Objects.requireNonNull(file2, Downloads.Impl.COLUMN_DESTINATION);
        if (!file.exists()) {
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
    }

    public static boolean waitFor(File file, int i) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return PathUtils.waitFor(file.toPath(), Duration.ofSeconds((long) i), PathUtils.EMPTY_LINK_OPTION_ARRAY);
    }

    @Deprecated
    public static void write(File file, CharSequence charSequence) {
        write(file, charSequence, Charset.defaultCharset(), false);
    }

    public static void writeByteArrayToFile(File file, byte[] bArr) {
        writeByteArrayToFile(file, bArr, false);
    }

    public static void writeLines(File file, Collection<?> collection) {
        writeLines(file, null, collection, null, false);
    }

    @Deprecated
    public static void writeStringToFile(File file, String str) {
        writeStringToFile(file, str, Charset.defaultCharset(), false);
    }

    public static void copyDirectory(File file, File file2, boolean z) {
        copyDirectory(file, file2, null, z);
    }

    public static void copyFile(File file, File file2, boolean z) {
        copyFile(file, file2, z, StandardCopyOption.REPLACE_EXISTING);
    }

    public static void copyFileToDirectory(File file, File file2, boolean z) {
        Objects.requireNonNull(file, "sourceFile");
        requireDirectoryIfExists(file2, "destinationDir");
        copyFile(file, new File(file2, file.getName()), z);
    }

    public static boolean isFileNewer(File file, ChronoLocalDate chronoLocalDate, LocalTime localTime) {
        Objects.requireNonNull(chronoLocalDate, "chronoLocalDate");
        Objects.requireNonNull(localTime, "localTime");
        return isFileNewer(file, chronoLocalDate.atTime(localTime));
    }

    public static boolean isFileOlder(File file, ChronoLocalDate chronoLocalDate, LocalTime localTime) {
        Objects.requireNonNull(chronoLocalDate, "chronoLocalDate");
        Objects.requireNonNull(localTime, "localTime");
        return isFileOlder(file, chronoLocalDate.atTime(localTime));
    }

    public static Iterator<File> iterateFiles(File file, String[] strArr, boolean z) {
        return StreamIterator.iterator((Stream) Uncheck.get(new IOSupplier(file, z, strArr) { // from class: com.oplus.aiunit.vision.uw7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ File f11002a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ String[] c;

            {
                this.f11002a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // org.apache.commons.io.function.IOSupplier
            public final Object get() {
                return FileUtils.streamFiles(this.f11002a, this.b, this.c);
            }
        }));
    }

    public static LineIterator lineIterator(File file, String str) {
        InputStream inputStream = null;
        try {
            inputStream = Files.newInputStream(file.toPath(), new OpenOption[0]);
            return IOUtils.lineIterator(inputStream, str);
        } catch (IOException | RuntimeException e) {
            IOUtils.closeQuietly(inputStream, new Consumer(e) { // from class: com.oplus.aiunit.vision.sw7

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Exception f10115a;

                {
                    this.f10115a = r1;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f10115a.addSuppressed((IOException) obj);
                }
            });
            throw e;
        }
    }

    public static void moveFile(File file, File file2, CopyOption... copyOptionArr) {
        Objects.requireNonNull(file2, Downloads.Impl.COLUMN_DESTINATION);
        checkFileExists(file, "srcFile");
        requireAbsent(file2, "destFile");
        if (!file.renameTo(file2)) {
            copyFile(file, file2, false, copyOptionArr);
            if (!file.delete()) {
                deleteQuietly(file2);
                throw new IOException("Failed to delete original file '" + file + "' after copy to '" + file2 + "'");
            }
        }
    }

    public static FileOutputStream openOutputStream(File file, boolean z) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        if (file.exists()) {
            checkIsFile(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        } else {
            createParentDirectories(file);
        }
        return new FileOutputStream(file, z);
    }

    public static String readFileToString(File file, Charset charset) {
        return IOUtils.toString(new qk2(file, 5), Charsets.toCharset(charset));
    }

    public static List<String> readLines(File file, Charset charset) {
        return Files.readAllLines(file.toPath(), charset);
    }

    @Deprecated
    public static void write(File file, CharSequence charSequence, boolean z) {
        write(file, charSequence, Charset.defaultCharset(), z);
    }

    public static void writeByteArrayToFile(File file, byte[] bArr, boolean z) {
        writeByteArrayToFile(file, bArr, 0, bArr.length, z);
    }

    public static void writeLines(File file, Collection<?> collection, boolean z) {
        writeLines(file, null, collection, null, z);
    }

    @Deprecated
    public static void writeStringToFile(File file, String str, boolean z) {
        writeStringToFile(file, str, Charset.defaultCharset(), z);
    }

    public static void copyDirectory(File file, File file2, FileFilter fileFilter) {
        copyDirectory(file, file2, fileFilter, true);
    }

    public static void copyFile(File file, File file2, boolean z, CopyOption... copyOptionArr) {
        Objects.requireNonNull(file2, Downloads.Impl.COLUMN_DESTINATION);
        checkFileExists(file, "srcFile");
        requireCanonicalPathsNotEquals(file, file2);
        createParentDirectories(file2);
        if (file2.exists()) {
            checkFileExists(file2, "destFile");
        }
        Path path = file.toPath();
        Files.copy(path, file2.toPath(), copyOptionArr);
        if (z && !Files.isSymbolicLink(path) && !setTimes(file, file2)) {
            throw new IOException("Cannot set the file time.");
        }
    }

    public static String readFileToString(File file, String str) {
        return readFileToString(file, Charsets.toCharset(str));
    }

    public static List<String> readLines(File file, String str) {
        return readLines(file, Charsets.toCharset(str));
    }

    public static void write(File file, CharSequence charSequence, Charset charset) {
        write(file, charSequence, charset, false);
    }

    public static void writeByteArrayToFile(File file, byte[] bArr, int i, int i2) {
        writeByteArrayToFile(file, bArr, i, i2, false);
    }

    public static void writeLines(File file, Collection<?> collection, String str) {
        writeLines(file, null, collection, str, false);
    }

    public static void writeStringToFile(File file, String str, Charset charset) {
        writeStringToFile(file, str, charset, false);
    }

    public static void copyDirectory(File file, File file2, FileFilter fileFilter, boolean z) {
        copyDirectory(file, file2, fileFilter, z, StandardCopyOption.REPLACE_EXISTING, LinkOption.NOFOLLOW_LINKS);
    }

    public static void copyURLToFile(URL url, File file, int i, int i2) {
        CloseableURLConnection open = CloseableURLConnection.open(url);
        try {
            open.setConnectTimeout(i);
            open.setReadTimeout(i2);
            InputStream inputStream = open.getInputStream();
            copyInputStreamToFile(inputStream, file);
            if (inputStream != null) {
                inputStream.close();
            }
            open.close();
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void write(File file, CharSequence charSequence, Charset charset, boolean z) {
        writeStringToFile(file, Objects.toString(charSequence, null), charset, z);
    }

    public static void writeByteArrayToFile(File file, byte[] bArr, int i, int i2, boolean z) {
        OutputStream newOutputStream = newOutputStream(file, z);
        try {
            newOutputStream.write(bArr, i, i2);
            newOutputStream.close();
        } catch (Throwable th) {
            if (newOutputStream != null) {
                try {
                    newOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void writeLines(File file, Collection<?> collection, String str, boolean z) {
        writeLines(file, null, collection, str, z);
    }

    public static void writeStringToFile(File file, String str, Charset charset, boolean z) {
        OutputStream newOutputStream = newOutputStream(file, z);
        try {
            IOUtils.write(str, newOutputStream, charset);
            if (newOutputStream != null) {
                newOutputStream.close();
            }
        } catch (Throwable th) {
            if (newOutputStream != null) {
                try {
                    newOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void copyDirectory(File file, File file2, FileFilter fileFilter, boolean z, CopyOption... copyOptionArr) {
        ArrayList arrayList;
        Objects.requireNonNull(file2, Downloads.Impl.COLUMN_DESTINATION);
        requireDirectoryExists(file, "srcDir");
        requireCanonicalPathsNotEquals(file, file2);
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            File[] listFiles = listFiles(file, fileFilter);
            if (listFiles.length > 0) {
                arrayList = new ArrayList(listFiles.length);
                for (File file3 : listFiles) {
                    arrayList.add(new File(file2, file3.getName()).getCanonicalPath());
                }
                doCopyDirectory(file, file2, fileFilter, arrayList, z, copyOptionArr);
            }
        }
        arrayList = null;
        doCopyDirectory(file, file2, fileFilter, arrayList, z, copyOptionArr);
    }

    public static File getFile(String... strArr) {
        Objects.requireNonNull(strArr, "names");
        File file = null;
        for (String str : strArr) {
            if (file == null) {
                file = new File(str);
            } else {
                file = new File(file, str);
            }
        }
        return file;
    }

    public static boolean isFileNewer(File file, ChronoLocalDate chronoLocalDate, OffsetTime offsetTime) {
        Objects.requireNonNull(chronoLocalDate, "chronoLocalDate");
        Objects.requireNonNull(offsetTime, "offsetTime");
        return isFileNewer(file, chronoLocalDate.atTime(offsetTime.toLocalTime()));
    }

    public static boolean isFileOlder(File file, ChronoLocalDate chronoLocalDate, OffsetTime offsetTime) {
        Objects.requireNonNull(chronoLocalDate, "chronoLocalDate");
        Objects.requireNonNull(offsetTime, "offsetTime");
        return isFileOlder(file, chronoLocalDate.atTime(offsetTime.toLocalTime()));
    }

    public static void write(File file, CharSequence charSequence, String str) {
        write(file, charSequence, str, false);
    }

    public static void writeLines(File file, String str, Collection<?> collection) {
        writeLines(file, str, collection, null, false);
    }

    public static void write(File file, CharSequence charSequence, String str, boolean z) {
        write(file, charSequence, Charsets.toCharset(str), z);
    }

    public static void writeLines(File file, String str, Collection<?> collection, boolean z) {
        writeLines(file, str, collection, null, z);
    }

    public static void copyToDirectory(Iterable<File> iterable, File file) {
        Objects.requireNonNull(iterable, "sourceIterable");
        for (File file2 : iterable) {
            copyFileToDirectory(file2, file);
        }
    }

    public static void writeLines(File file, String str, Collection<?> collection, String str2) {
        writeLines(file, str, collection, str2, false);
    }

    public static boolean isFileNewer(File file, ChronoLocalDateTime<?> chronoLocalDateTime) {
        return isFileNewer(file, chronoLocalDateTime, ZoneId.systemDefault());
    }

    public static boolean isFileOlder(File file, ChronoLocalDateTime<?> chronoLocalDateTime) {
        return isFileOlder(file, chronoLocalDateTime, ZoneId.systemDefault());
    }

    public static void writeLines(File file, String str, Collection<?> collection, String str2, boolean z) {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(newOutputStream(file, z));
        try {
            IOUtils.writeLines(collection, str2, bufferedOutputStream, str);
            bufferedOutputStream.close();
        } catch (Throwable th) {
            try {
                bufferedOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void writeStringToFile(File file, String str, String str2) {
        writeStringToFile(file, str, str2, false);
    }

    public static boolean isFileNewer(File file, ChronoLocalDateTime<?> chronoLocalDateTime, ZoneId zoneId) {
        Objects.requireNonNull(chronoLocalDateTime, "chronoLocalDateTime");
        Objects.requireNonNull(zoneId, "zoneId");
        return isFileNewer(file, chronoLocalDateTime.atZone(zoneId));
    }

    public static boolean isFileOlder(File file, ChronoLocalDateTime<?> chronoLocalDateTime, ZoneId zoneId) {
        Objects.requireNonNull(chronoLocalDateTime, "chronoLocalDateTime");
        Objects.requireNonNull(zoneId, "zoneId");
        return isFileOlder(file, chronoLocalDateTime.atZone(zoneId));
    }

    public static void writeStringToFile(File file, String str, String str2, boolean z) {
        writeStringToFile(file, str, Charsets.toCharset(str2), z);
    }

    public static boolean isFileNewer(File file, ChronoZonedDateTime<?> chronoZonedDateTime) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Objects.requireNonNull(chronoZonedDateTime, "chronoZonedDateTime");
        return ((Boolean) Uncheck.get(new m4l(file, chronoZonedDateTime))).booleanValue();
    }

    public static boolean isFileOlder(File file, ChronoZonedDateTime<?> chronoZonedDateTime) {
        Objects.requireNonNull(chronoZonedDateTime, "chronoZonedDateTime");
        return isFileOlder(file, chronoZonedDateTime.toInstant());
    }

    public static void copyFile(File file, File file2, CopyOption... copyOptionArr) {
        copyFile(file, file2, true, copyOptionArr);
    }

    public static long copyFile(File file, OutputStream outputStream) {
        InputStream newInputStream = Files.newInputStream(file.toPath(), new OpenOption[0]);
        try {
            long copyLarge = IOUtils.copyLarge(newInputStream, outputStream);
            if (newInputStream != null) {
                newInputStream.close();
            }
            return copyLarge;
        } catch (Throwable th) {
            if (newInputStream != null) {
                try {
                    newInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static boolean isFileOlder(File file, Date date) {
        Objects.requireNonNull(date, FFmpegMediaMetadataRetriever.METADATA_KEY_DATE);
        return isFileOlder(file, date.getTime());
    }

    public static Collection<File> listFiles(File file, IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2) {
        return toList(((AccumulatorPathVisitor) Uncheck.apply(new n64(2, iOFileFilter, iOFileFilter2), file)).getFileList().stream().map(new pcc(3)));
    }

    public static String byteCountToDisplaySize(long j) {
        return byteCountToDisplaySize(BigInteger.valueOf(j));
    }

    public static boolean isFileNewer(File file, Date date) {
        Objects.requireNonNull(date, FFmpegMediaMetadataRetriever.METADATA_KEY_DATE);
        return isFileNewer(file, date.getTime());
    }

    public static String byteCountToDisplaySize(Number number) {
        return byteCountToDisplaySize(number.longValue());
    }

    public static boolean isFileOlder(File file, File file2) {
        return ((Boolean) Uncheck.get(new IOSupplier(file, file2) { // from class: com.oplus.aiunit.vision.vw7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ File f11445a;
            public final /* synthetic */ File b;

            {
                this.f11445a = r1;
                this.b = r2;
            }

            @Override // org.apache.commons.io.function.IOSupplier
            public final Object get() {
                return FileUtils.lambda$isFileOlder$4(this.f11445a, this.b);
            }
        })).booleanValue();
    }

    public static boolean isFileNewer(File file, File file2) {
        return ((Boolean) Uncheck.get(new sj3(file, file2))).booleanValue();
    }

    public static boolean isFileOlder(File file, FileTime fileTime) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return PathUtils.isOlder(file.toPath(), fileTime, new LinkOption[0]);
    }

    public static Collection<File> listFiles(File file, String[] strArr, boolean z) {
        Stream stream = (Stream) Uncheck.get(new IOSupplier(file, z, strArr) { // from class: com.oplus.aiunit.vision.tw7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ File f10556a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ String[] c;

            {
                this.f10556a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // org.apache.commons.io.function.IOSupplier
            public final Object get() {
                return FileUtils.streamFiles(this.f10556a, this.b, this.c);
            }
        });
        try {
            List<File> list = toList(stream);
            if (stream != null) {
                stream.close();
            }
            return list;
        } catch (Throwable th) {
            if (stream != null) {
                try {
                    stream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static boolean isFileNewer(File file, FileTime fileTime) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return PathUtils.isNewer(file.toPath(), fileTime, new LinkOption[0]);
    }

    public static boolean isFileOlder(File file, Instant instant) {
        Objects.requireNonNull(instant, "instant");
        return ((Boolean) Uncheck.get(new IOSupplier(file, instant) { // from class: com.oplus.aiunit.vision.qw7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ File f9196a;
            public final /* synthetic */ Instant b;

            {
                this.f9196a = r1;
                this.b = r2;
            }

            @Override // org.apache.commons.io.function.IOSupplier
            public final Object get() {
                return FileUtils.lambda$isFileOlder$5(this.f9196a, this.b);
            }
        })).booleanValue();
    }

    public static boolean isFileNewer(File file, Instant instant) {
        Objects.requireNonNull(instant, "instant");
        return ((Boolean) Uncheck.get(new rw2(file, instant))).booleanValue();
    }

    public static boolean isFileOlder(File file, long j) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return ((Boolean) Uncheck.get(new IOSupplier(file, j) { // from class: com.oplus.aiunit.vision.xw7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ File f12298a;
            public final /* synthetic */ long b;

            {
                this.f12298a = r1;
                this.b = r2;
            }

            @Override // org.apache.commons.io.function.IOSupplier
            public final Object get() {
                return FileUtils.lambda$isFileOlder$6(this.f12298a, this.b);
            }
        })).booleanValue();
    }

    public static boolean isFileNewer(File file, long j) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return ((Boolean) Uncheck.get(new IOSupplier(file, j) { // from class: com.oplus.aiunit.vision.zw7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ File f13165a;
            public final /* synthetic */ long b;

            {
                this.f13165a = r1;
                this.b = r2;
            }

            @Override // org.apache.commons.io.function.IOSupplier
            public final Object get() {
                return FileUtils.lambda$isFileNewer$3(this.f13165a, this.b);
            }
        })).booleanValue();
    }

    public static boolean isFileOlder(File file, OffsetDateTime offsetDateTime) {
        Objects.requireNonNull(offsetDateTime, "offsetDateTime");
        return isFileOlder(file, offsetDateTime.toInstant());
    }

    public static boolean isFileNewer(File file, OffsetDateTime offsetDateTime) {
        Objects.requireNonNull(offsetDateTime, "offsetDateTime");
        return isFileNewer(file, offsetDateTime.toInstant());
    }
}
