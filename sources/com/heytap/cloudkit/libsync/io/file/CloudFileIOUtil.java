package com.heytap.cloudkit.libsync.io.file;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.yfj;
import com.oplus.aiunit.vision.yxh;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes6.dex */
public class CloudFileIOUtil {
    private static final String TAG = "CloudFileIOUtil";
    public static final int TRANSFER_SIZE = 32768;

    private CloudFileIOUtil() {
    }

    private static void closeQuietly(@Nullable AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception unused) {
                el3.b(TAG, "closeQuietly close ");
            }
        }
    }

    public static boolean deleteFile(Context context, CloudIOFile cloudIOFile) {
        if (TextUtils.isEmpty(cloudIOFile.getCacheUri())) {
            return false;
        }
        try {
            Uri parse = Uri.parse(cloudIOFile.getFileUri());
            if (BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(parse.getScheme())) {
                File file = new File(parse.getPath());
                if (file.exists()) {
                    return file.delete();
                }
            } else if (!"content".equals(parse.getScheme()) || context.getContentResolver().delete(parse, null, null) <= 0) {
                return false;
            } else {
                return true;
            }
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "deleteFile exception " + e.getMessage());
        }
        return false;
    }

    public static String getMd5(Context context, Uri uri) {
        if (BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(uri.getScheme())) {
            try {
                FileInputStream fileInputStream = new FileInputStream(new File(uri.getPath()));
                try {
                    String md5 = getMd5(fileInputStream);
                    fileInputStream.close();
                    return md5;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException | NoSuchAlgorithmException e) {
                CloudIOLogger.e(TAG, "getMd5 SCHEME_FILE exception " + e.getMessage() + " uri1:" + uri);
                throw e;
            }
        } else {
            try {
                AssetFileDescriptor openAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
                    String md52 = getMd5(fileInputStream2);
                    fileInputStream2.close();
                    openAssetFileDescriptor.close();
                    return md52;
                } catch (Throwable th3) {
                    if (openAssetFileDescriptor != null) {
                        try {
                            openAssetFileDescriptor.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (IOException | NoSuchAlgorithmException e2) {
                CloudIOLogger.e(TAG, "getMd5 exception " + e2.getMessage() + " uri1:" + uri);
                throw e2;
            }
        }
    }

    public static int getUploadTransferSize() {
        int uploadBufferSize = tsb.c.getUploadBufferSize();
        if (uploadBufferSize > 0) {
            return uploadBufferSize;
        }
        return 32768;
    }

    public static boolean isExist(Context context, Uri uri) {
        if (BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(uri.getScheme())) {
            return new File(uri.getPath()).exists();
        }
        try {
            AssetFileDescriptor openAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
            if (openAssetFileDescriptor == null) {
                return true;
            }
            try {
                openAssetFileDescriptor.close();
                return true;
            } catch (IOException e) {
                CloudIOLogger.e(TAG, "isExist close exception uri:" + uri + " not e:" + e.getMessage());
                return true;
            }
        } catch (Exception e2) {
            CloudIOLogger.e(TAG, "isExist exception uri:" + uri + " not e:" + e2.getMessage());
            return false;
        }
    }

    public static ReadFileSizeResult readFileSize(Context context, String str) {
        try {
            return readFileSize(context, Uri.parse(str));
        } catch (Exception e) {
            StringBuilder a2 = yxh.a("readFileSize fileUri:", str, " exception ");
            a2.append(e.getMessage());
            CloudIOLogger.e(TAG, a2.toString());
            return new ReadFileSizeResult(-1, e.getMessage());
        }
    }

    public static boolean resolveUri(Context context, Uri uri, String str) {
        Cursor cursor;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            boolean z = false;
            cursor = null;
            cursor = contentResolver.query(uri, new String[]{str}, null, null, null);
            if (cursor.getCount() > 0) {
                z = true;
            }
            return z;
        } catch (Exception e) {
            CloudIOLogger.w(TAG, "resolveUri uri:" + uri + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + e.getMessage());
            return false;
        } finally {
            closeQuietly(cursor);
        }
    }

    public static boolean isExist(Context context, CloudIOFile cloudIOFile) {
        return isExist(context, Uri.parse(cloudIOFile.getFileUri()));
    }

    private static String getMd5(InputStream inputStream) {
        MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        byte[] bArr = new byte[8192];
        int read = inputStream.read(bArr, 0, 8192);
        while (read > 0) {
            if (!Thread.interrupted()) {
                instance.update(bArr, 0, read);
                read = inputStream.read(bArr, 0, 8192);
            } else {
                throw new InterruptedException("interrupted cancel md5");
            }
        }
        return yfj.r(instance.digest());
    }

    public static ReadFileSizeResult readFileSize(Context context, Uri uri) {
        try {
            if (BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(uri.getScheme())) {
                File file = new File(uri.getPath());
                if (file.exists()) {
                    return new ReadFileSizeResult(0, file.length());
                }
                CloudIOLogger.e(TAG, "readFileSize filePath not exists, " + file.getAbsolutePath());
                return new ReadFileSizeResult(-2, "");
            }
            try {
                AssetFileDescriptor openAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
                ReadFileSizeResult readFileSizeResult = new ReadFileSizeResult(0, fileInputStream.getChannel().size());
                fileInputStream.close();
                openAssetFileDescriptor.close();
                return readFileSizeResult;
            } catch (Exception e) {
                CloudIOLogger.e(TAG, "readFileSize fileUri exception " + e + "," + e.getMessage());
                return new ReadFileSizeResult(-1, e.getMessage());
            }
        } catch (Exception e2) {
            CloudIOLogger.e(TAG, "readFileSize SCHEME_FILE exception " + e2 + "," + e2.getMessage());
            return new ReadFileSizeResult(-1, e2.getMessage());
        }
    }
}
