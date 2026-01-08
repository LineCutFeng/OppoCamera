package org.apache.commons.io.file;

import com.oplus.aiunit.vision.ay7;
import com.oplus.aiunit.vision.bdj;
import com.oplus.aiunit.vision.bf1;
import com.oplus.aiunit.vision.by7;
import com.oplus.aiunit.vision.cf1;
import com.oplus.aiunit.vision.cy7;
import com.oplus.aiunit.vision.db1;
import com.oplus.aiunit.vision.df1;
import com.oplus.aiunit.vision.dy7;
import com.oplus.aiunit.vision.eu;
import com.oplus.aiunit.vision.ey7;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.fx7;
import com.oplus.aiunit.vision.fy7;
import com.oplus.aiunit.vision.gci;
import com.oplus.aiunit.vision.gx7;
import com.oplus.aiunit.vision.gy7;
import com.oplus.aiunit.vision.hx7;
import com.oplus.aiunit.vision.ix7;
import com.oplus.aiunit.vision.jx7;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.k85;
import com.oplus.aiunit.vision.kx7;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.lve;
import com.oplus.aiunit.vision.lx7;
import com.oplus.aiunit.vision.ms;
import com.oplus.aiunit.vision.mx7;
import com.oplus.aiunit.vision.nx7;
import com.oplus.aiunit.vision.ox7;
import com.oplus.aiunit.vision.pch;
import com.oplus.aiunit.vision.px7;
import com.oplus.aiunit.vision.qx7;
import com.oplus.aiunit.vision.rh5;
import com.oplus.aiunit.vision.rx7;
import com.oplus.aiunit.vision.slc;
import com.oplus.aiunit.vision.sx7;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.tdh;
import com.oplus.aiunit.vision.tl4;
import com.oplus.aiunit.vision.tx7;
import com.oplus.aiunit.vision.ux7;
import com.oplus.aiunit.vision.v83;
import com.oplus.aiunit.vision.vk4;
import com.oplus.aiunit.vision.vr7;
import com.oplus.aiunit.vision.vw9;
import com.oplus.aiunit.vision.vx7;
import com.oplus.aiunit.vision.wch;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.wx7;
import com.oplus.aiunit.vision.xb0;
import com.oplus.aiunit.vision.xx7;
import com.oplus.aiunit.vision.ye1;
import com.oplus.aiunit.vision.yx7;
import com.oplus.aiunit.vision.ze1;
import com.oplus.aiunit.vision.zx7;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.SeekableByteChannel;
import java.nio.charset.Charset;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileStore;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipal;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.stream.Stream;
import org.apache.commons.io.function.Uncheck;

/* loaded from: classes3.dex */
public final class FilesUncheck {
    private FilesUncheck() {
    }

    public static long copy(InputStream inputStream, Path path, CopyOption... copyOptionArr) {
        return ((Long) Uncheck.apply(new ms(), inputStream, path, copyOptionArr)).longValue();
    }

    public static Path createDirectories(Path path, FileAttribute<?>... fileAttributeArr) {
        return (Path) Uncheck.apply(new wx7(), path, fileAttributeArr);
    }

    public static Path createDirectory(Path path, FileAttribute<?>... fileAttributeArr) {
        return (Path) Uncheck.apply(new zx7(), path, fileAttributeArr);
    }

    public static Path createFile(Path path, FileAttribute<?>... fileAttributeArr) {
        return (Path) Uncheck.apply(new nx7(), path, fileAttributeArr);
    }

    public static Path createLink(Path path, Path path2) {
        return (Path) Uncheck.apply(new by7(), path, path2);
    }

    public static Path createSymbolicLink(Path path, Path path2, FileAttribute<?>... fileAttributeArr) {
        return (Path) Uncheck.apply(new k3c(), path, path2, fileAttributeArr);
    }

    public static Path createTempDirectory(Path path, String str, FileAttribute<?>... fileAttributeArr) {
        return (Path) Uncheck.apply(new bf1(), path, str, fileAttributeArr);
    }

    public static Path createTempFile(Path path, String str, String str2, FileAttribute<?>... fileAttributeArr) {
        return (Path) Uncheck.apply(new vw9(4), path, str, str2, fileAttributeArr);
    }

    public static void delete(Path path) {
        Uncheck.accept(new qx7(), path);
    }

    public static boolean deleteIfExists(Path path) {
        return ((Boolean) Uncheck.apply(new gci(2), path)).booleanValue();
    }

    public static Stream<Path> find(Path path, int i, BiPredicate<Path, BasicFileAttributes> biPredicate, FileVisitOption... fileVisitOptionArr) {
        return (Stream) Uncheck.apply(new slc(4), path, Integer.valueOf(i), biPredicate, fileVisitOptionArr);
    }

    public static Object getAttribute(Path path, String str, LinkOption... linkOptionArr) {
        return Uncheck.apply(new rh5(3), path, str, linkOptionArr);
    }

    public static FileStore getFileStore(Path path) {
        return (FileStore) Uncheck.apply(new vk4(), path);
    }

    public static FileTime getLastModifiedTime(Path path, LinkOption... linkOptionArr) {
        return (FileTime) Uncheck.apply(new fx7(), path, linkOptionArr);
    }

    public static UserPrincipal getOwner(Path path, LinkOption... linkOptionArr) {
        return (UserPrincipal) Uncheck.apply(new ix7(), path, linkOptionArr);
    }

    public static Set<PosixFilePermission> getPosixFilePermissions(Path path, LinkOption... linkOptionArr) {
        return (Set) Uncheck.apply(new yx7(), path, linkOptionArr);
    }

    public static boolean isHidden(Path path) {
        return ((Boolean) Uncheck.apply(new db1(), path)).booleanValue();
    }

    public static boolean isSameFile(Path path, Path path2) {
        return ((Boolean) Uncheck.apply(new sx7(), path, path2)).booleanValue();
    }

    public static Stream<String> lines(Path path) {
        return (Stream) Uncheck.apply(new xb0(3), path);
    }

    public static Stream<Path> list(Path path) {
        return (Stream) Uncheck.apply(new ox7(), path);
    }

    public static Path move(Path path, Path path2, CopyOption... copyOptionArr) {
        return (Path) Uncheck.apply(new k85(), path, path2, copyOptionArr);
    }

    public static BufferedReader newBufferedReader(Path path) {
        return (BufferedReader) Uncheck.apply(new vr7(4), path);
    }

    public static BufferedWriter newBufferedWriter(Path path, Charset charset, OpenOption... openOptionArr) {
        return (BufferedWriter) Uncheck.apply(new ey7(), path, charset, openOptionArr);
    }

    public static SeekableByteChannel newByteChannel(Path path, OpenOption... openOptionArr) {
        return (SeekableByteChannel) Uncheck.apply(new xx7(), path, openOptionArr);
    }

    public static DirectoryStream<Path> newDirectoryStream(Path path) {
        return (DirectoryStream) Uncheck.apply(new tx7(), path);
    }

    public static InputStream newInputStream(Path path, OpenOption... openOptionArr) {
        return (InputStream) Uncheck.apply(new px7(), path, openOptionArr);
    }

    public static OutputStream newOutputStream(Path path, OpenOption... openOptionArr) {
        return (OutputStream) Uncheck.apply(new vx7(), path, openOptionArr);
    }

    public static String probeContentType(Path path) {
        return (String) Uncheck.apply(new pch(4), path);
    }

    public static byte[] readAllBytes(Path path) {
        return (byte[]) Uncheck.apply(new fu(), path);
    }

    public static List<String> readAllLines(Path path) {
        return (List) Uncheck.apply(new wr3(), path);
    }

    public static <A extends BasicFileAttributes> A readAttributes(Path path, Class<A> cls, LinkOption... linkOptionArr) {
        return (A) ((BasicFileAttributes) Uncheck.apply(new wch(5), path, cls, linkOptionArr));
    }

    public static Path readSymbolicLink(Path path) {
        return (Path) Uncheck.apply(new ye1(1), path);
    }

    public static Path setAttribute(Path path, String str, Object obj, LinkOption... linkOptionArr) {
        return (Path) Uncheck.apply(new t58(), path, str, obj, linkOptionArr);
    }

    public static Path setLastModifiedTime(Path path, FileTime fileTime) {
        return (Path) Uncheck.apply(new fy7(), path, fileTime);
    }

    public static Path setOwner(Path path, UserPrincipal userPrincipal) {
        return (Path) Uncheck.apply(new dy7(), path, userPrincipal);
    }

    public static Path setPosixFilePermissions(Path path, Set<PosixFilePermission> set) {
        return (Path) Uncheck.apply(new cy7(), path, set);
    }

    public static long size(Path path) {
        return ((Long) Uncheck.apply(new tl4(), path)).longValue();
    }

    public static Stream<Path> walk(Path path, FileVisitOption... fileVisitOptionArr) {
        return (Stream) Uncheck.apply(new kx7(), path, fileVisitOptionArr);
    }

    public static Path walkFileTree(Path path, FileVisitor<? super Path> fileVisitor) {
        return (Path) Uncheck.apply(new jx7(), path, fileVisitor);
    }

    public static Path write(Path path, byte[] bArr, OpenOption... openOptionArr) {
        return (Path) Uncheck.apply(new v83(), path, bArr, openOptionArr);
    }

    public static long copy(Path path, OutputStream outputStream) {
        return ((Long) Uncheck.apply(new lx7(), path, outputStream)).longValue();
    }

    public static Path createTempDirectory(String str, FileAttribute<?>... fileAttributeArr) {
        return (Path) Uncheck.apply(new ay7(), str, fileAttributeArr);
    }

    public static Path createTempFile(String str, String str2, FileAttribute<?>... fileAttributeArr) {
        return (Path) Uncheck.apply(new cf1(), str, str2, fileAttributeArr);
    }

    public static Stream<String> lines(Path path, Charset charset) {
        return (Stream) Uncheck.apply(new mx7(), path, charset);
    }

    public static BufferedReader newBufferedReader(Path path, Charset charset) {
        return (BufferedReader) Uncheck.apply(new gx7(), path, charset);
    }

    public static BufferedWriter newBufferedWriter(Path path, OpenOption... openOptionArr) {
        return (BufferedWriter) Uncheck.apply(new gy7(), path, openOptionArr);
    }

    public static SeekableByteChannel newByteChannel(Path path, Set<? extends OpenOption> set, FileAttribute<?>... fileAttributeArr) {
        return (SeekableByteChannel) Uncheck.apply(new df1(), path, set, fileAttributeArr);
    }

    public static DirectoryStream<Path> newDirectoryStream(Path path, DirectoryStream.Filter<? super Path> filter) {
        return (DirectoryStream) Uncheck.apply(new hx7(), path, filter);
    }

    public static List<String> readAllLines(Path path, Charset charset) {
        return (List) Uncheck.apply(new ux7(), path, charset);
    }

    public static Map<String, Object> readAttributes(Path path, String str, LinkOption... linkOptionArr) {
        return (Map) Uncheck.apply(new ze1(), path, str, linkOptionArr);
    }

    public static Stream<Path> walk(Path path, int i, FileVisitOption... fileVisitOptionArr) {
        return (Stream) Uncheck.apply(new eu(), path, Integer.valueOf(i), fileVisitOptionArr);
    }

    public static Path walkFileTree(Path path, Set<FileVisitOption> set, int i, FileVisitor<? super Path> fileVisitor) {
        return (Path) Uncheck.apply(new tdh(2), path, set, Integer.valueOf(i), fileVisitor);
    }

    public static Path write(Path path, Iterable<? extends CharSequence> iterable, Charset charset, OpenOption... openOptionArr) {
        return (Path) Uncheck.apply(new bdj(), path, iterable, charset, openOptionArr);
    }

    public static Path copy(Path path, Path path2, CopyOption... copyOptionArr) {
        return (Path) Uncheck.apply(new lg2(), path, path2, copyOptionArr);
    }

    public static DirectoryStream<Path> newDirectoryStream(Path path, String str) {
        return (DirectoryStream) Uncheck.apply(new rx7(), path, str);
    }

    public static Path write(Path path, Iterable<? extends CharSequence> iterable, OpenOption... openOptionArr) {
        return (Path) Uncheck.apply(new lve(2), path, iterable, openOptionArr);
    }
}
