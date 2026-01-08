package com.oua.util;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.file.Paths;

/* loaded from: classes4.dex */
public class FileUtil {
    public static String asset2String(String str, Context context) {
        InputStream open = context.getAssets().open(str);
        try {
            String iOStreamUtil = IOStreamUtil.toString(open);
            if (open != null) {
                open.close();
            }
            return iOStreamUtil;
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

    public static String getBaseName(String str) {
        return getFileName(str).replaceFirst("[.][^.]+$", "");
    }

    public static String getExt(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf > 0) {
            return str.substring(lastIndexOf + 1);
        }
        return "";
    }

    public static String getFileName(String str) {
        return Paths.get(str, new String[0]).getFileName().toString();
    }

    public static String getParent(String str) {
        return Paths.get(str, new String[0]).getParent().toString();
    }

    public static a openFile(String str, Context context) {
        return (context == null || str.startsWith("/")) ? new a(new FileInputStream(str)) : new a(context.getAssets().open(str));
    }

    @NonNull
    public static ByteBuffer toByteBuffer(@NonNull String str) {
        FileChannel channel = new FileInputStream(str).getChannel();
        try {
            ByteBuffer allocate = ByteBuffer.allocate((int) channel.size());
            channel.read(allocate);
            channel.close();
            return allocate;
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
    }

    @NonNull
    public static ByteBuffer toDirectBuffer(@NonNull String str) {
        return toDirectBuffer(str, null);
    }

    public static void toFile(String str, String str2) {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(str));
        try {
            bufferedWriter.write(str2);
            bufferedWriter.close();
        } catch (Throwable th) {
            try {
                bufferedWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String toString(String str) {
        InputStream openFile = openFile(str);
        try {
            String iOStreamUtil = IOStreamUtil.toString(openFile);
            if (openFile != null) {
                openFile.close();
            }
            return iOStreamUtil;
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

    public static InputStream openFile(String str) {
        return openFile(str, null);
    }

    @NonNull
    public static ByteBuffer toDirectBuffer(@NonNull String str, @Nullable Context context) {
        a openFile = openFile(str, context);
        try {
            int available = openFile.available();
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(available);
            allocateDirect.order(ByteOrder.nativeOrder());
            byte[] bArr = new byte[available];
            openFile.read(bArr);
            allocateDirect.put(bArr);
            openFile.close();
            return allocateDirect;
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

    public static String toString(String str, Context context) {
        a openFile = openFile(str, context);
        try {
            String iOStreamUtil = IOStreamUtil.toString(openFile);
            if (openFile != null) {
                openFile.close();
            }
            return iOStreamUtil;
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
}
