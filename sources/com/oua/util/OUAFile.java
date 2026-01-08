package com.oua.util;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.fsd;
import com.oplus.aiunit.vision.hdc;
import com.oplus.aiunit.vision.zm7;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/* loaded from: classes4.dex */
public class OUAFile {
    private static final int SUB_VERSION;
    private static final String TAG;
    private static final int VERSION;
    private Header header;
    private int headerOffset;
    private String ouaFilePath;
    private Version ouaVersoin;
    private String password;

    /* loaded from: classes4.dex */
    public static class FileEntry {
        public FileType fileType;
        public String name;
        public int position;
        public int size;

        public FileEntry(String str, FileType fileType) {
            this.name = str;
            this.fileType = fileType;
        }

        public FileEntry clone() {
            FileEntry fileEntry = new FileEntry(this.name, this.fileType);
            fileEntry.position = this.position;
            fileEntry.size = this.size;
            return fileEntry;
        }
    }

    /* loaded from: classes4.dex */
    public enum FileType {
        Model,
        Txt
    }

    /* loaded from: classes4.dex */
    public static class Header {
        public List<FileEntry> entryList;
        public Version packageVersion = new Version(0, 1);
        public String tags = "";
        public long timestamp;
        public String timestampStr;

        public Header clone() {
            Header header = new Header();
            header.packageVersion = this.packageVersion;
            header.timestamp = this.timestamp;
            header.timestampStr = this.timestampStr;
            header.tags = this.tags;
            header.entryList = (List) this.entryList.stream().map(new hdc(4)).collect(Collectors.toList());
            return header;
        }
    }

    /* loaded from: classes4.dex */
    public static class Version {
        public int sub_version;
        public int version;

        public Version(int i, int i2) {
            this.version = i;
            this.sub_version = i2;
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] $SwitchMap$com$oua$util$OUAFile$FileType;

        static {
            int[] iArr = new int[FileType.values().length];
            $SwitchMap$com$oua$util$OUAFile$FileType = iArr;
            try {
                iArr[FileType.Model.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oua$util$OUAFile$FileType[FileType.Txt.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public OUAFile(@NonNull String str, @Nullable Context context, String str2) {
        this.headerOffset = 0;
        a openFile = FileUtil.openFile(str, context);
        try {
            this.ouaVersoin = checkVersoin(openFile);
            this.header = loadHeaders(openFile);
            String str3 = TAG;
            DebugConfig.logv(str3, str + " header: ", this.header);
            this.headerOffset = (int) openFile.a();
            this.password = str2;
            this.ouaFilePath = str;
            openFile.close();
        } catch (Throwable th) {
            if (openFile != null) {
                try {
                    openFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static Version checkVersoin(a aVar) {
        Version version = (Version) IOStreamUtil.readObject((InputStream) aVar, (Class<Object>) Version.class);
        if (version.version <= 1) {
            return version;
        }
        throw new Exception(String.format("Not supported version %d.%d vs %d, %d", Integer.valueOf(version.version), Integer.valueOf(version.sub_version), 1, 0));
    }

    @NonNull
    public static void decryptAll(@NonNull String str, String str2, @Nullable Context context, String str3) {
        SimpleTrace trace = SimpleTrace.getTrace();
        String str4 = TAG;
        trace.startSection("decryptAll", str4);
        OUAFile oUAFile = new OUAFile(str, context, str3);
        DebugConfig.logd(str4, "file header:" + StringUtil.toString(oUAFile.getHeader()));
        SimpleTrace.getTrace().addEvent("load_header");
        for (FileEntry fileEntry : oUAFile.getHeader().entryList) {
            int i = a.$SwitchMap$com$oua$util$OUAFile$FileType[fileEntry.fileType.ordinal()];
            if (i == 1) {
                StringBuilder b = zm7.b(str2, "/");
                b.append(fileEntry.name);
                FileChannel channel = new FileOutputStream(b.toString()).getChannel();
                try {
                    channel.write(file2DirectBuffer(str, fileEntry.name, context, str3));
                    channel.close();
                } catch (Throwable th) {
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } else if (i == 2) {
                String file2String = file2String(str, fileEntry.name, context, str3);
                StringBuilder b2 = zm7.b(str2, "/");
                b2.append(fileEntry.name);
                FileUtil.toFile(b2.toString(), file2String);
            }
            SimpleTrace.getTrace().addEvent(fileEntry.name);
        }
        SimpleTrace.getTrace().endSection("decryptAll");
    }

    @NonNull
    public static void encrypt(@NonNull Header header, @NonNull String str, @Nullable Context context, String str2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str));
            int i = 0;
            for (FileEntry fileEntry : header.entryList) {
                fileEntry.position = i;
                BufferedInputStream bufferedInputStream = new BufferedInputStream(FileUtil.openFile(fileEntry.name, context));
                byte[] bArr = new byte[16];
                new SecureRandom().nextBytes(bArr);
                int a2 = OUAFileCipher.a(bufferedInputStream, byteArrayOutputStream, str2, bArr);
                fileEntry.size = a2;
                i += a2;
                String str3 = TAG;
                DebugConfig.logd(str3, String.format("pos %d, %d", Integer.valueOf(i), Integer.valueOf(byteArrayOutputStream.size())));
                bufferedInputStream.close();
                DebugConfig.logd(str3, "encrypted " + StringUtil.toString(fileEntry));
            }
            header.entryList.forEach(new fsd(0));
            header.timestamp = System.currentTimeMillis();
            header.timestampStr = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date(header.timestamp));
            writeHeader(bufferedOutputStream, header);
            bufferedOutputStream.write(byteArrayOutputStream.toByteArray());
            DebugConfig.logd(TAG, str + " created!");
            bufferedOutputStream.close();
            byteArrayOutputStream.close();
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static ByteBuffer file2DirectBuffer(String str, String str2, Context context, String str3) {
        String str4 = TAG;
        DebugConfig.logd(str4, "load " + str2);
        return new OUAFile(str, context, str3).load2DirectBuffer(str2, context);
    }

    public static String file2String(String str, String str2, Context context, String str3) {
        String str4 = TAG;
        DebugConfig.logd(str4, "load " + str2);
        return new OUAFile(str, context, str3).load2String(str2, context);
    }

    private FileEntry findEntry(String str) {
        for (FileEntry fileEntry : this.header.entryList) {
            if (fileEntry.name.equals(str)) {
                return fileEntry;
            }
        }
        Log.e(TAG, String.format("cannot find %s in %s", str, this.ouaFilePath));
        throw new IOException(String.format("cannot find %s in %s", str, this.ouaFilePath));
    }

    public static /* synthetic */ void lambda$encrypt$0(FileEntry fileEntry) {
        fileEntry.name = FileUtil.getFileName(fileEntry.name);
    }

    private static Header loadHeaders(a aVar) {
        return (Header) IOStreamUtil.readObject((InputStream) aVar, (Class<Object>) Header.class);
    }

    private a seek2Entry(String str, Context context) {
        FileEntry findEntry = findEntry(str);
        a openFile = FileUtil.openFile(this.ouaFilePath, context);
        openFile.skip((long) (this.headerOffset + findEntry.position));
        return openFile;
    }

    private static int writeHeader(@NonNull OutputStream outputStream, @NonNull Header header) {
        Version version = new Version(1, 0);
        String str = TAG;
        DebugConfig.logd(str, "write Version " + StringUtil.toString(version));
        DebugConfig.logd(str, "write Header " + StringUtil.toString(header));
        return IOStreamUtil.writeObject(outputStream, header) + IOStreamUtil.writeObject(outputStream, version);
    }

    public String getFilePath() {
        return this.ouaFilePath;
    }

    public Header getHeader() {
        return this.header;
    }

    public Version getVersion() {
        return this.ouaVersoin;
    }

    public ByteBuffer load2DirectBuffer(String str, Context context) {
        a seek2Entry = seek2Entry(str, context);
        try {
            ByteBuffer a2 = OUAFileCipher.a(seek2Entry, this.password);
            if (seek2Entry != null) {
                seek2Entry.close();
            }
            return a2;
        } catch (Throwable th) {
            if (seek2Entry != null) {
                try {
                    seek2Entry.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public String load2String(String str, Context context) {
        a seek2Entry = seek2Entry(str, context);
        try {
            String b = OUAFileCipher.b(seek2Entry, this.password);
            if (seek2Entry != null) {
                seek2Entry.close();
            }
            return b;
        } catch (Throwable th) {
            if (seek2Entry != null) {
                try {
                    seek2Entry.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
