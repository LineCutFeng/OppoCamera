package com.videoeditor.requestconverter.utils;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;

/* loaded from: classes4.dex */
public class UriUtils {
    public static final String CONTENT_PREFIX = "content://";
    private static final String FILE_SCHEME = "file";
    private static final String TAG = "UriUtils";

    /* loaded from: classes4.dex */
    public interface OnDataCallback<T, K> {
        T doCall(K k);
    }

    public static String checkAndGetUriByFilePath(@NonNull Context context, @NonNull String str, String str2) {
        Uri mediaUriByPath;
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        if (!isUri(str)) {
            Uri mediaUriByPath2 = getMediaUriByPath(context, str);
            if (mediaUriByPath2 != null) {
                return mediaUriByPath2.toString();
            }
            return str;
        } else if (FileUtil.isFileExist(context, str)) {
            return str;
        } else {
            Debugger.d(TAG, "fileSystemPath = " + str2);
            if (TextUtils.isEmpty(str2) || (mediaUriByPath = getMediaUriByPath(context, str2)) == null) {
                return str;
            }
            return mediaUriByPath.toString();
        }
    }

    public static boolean checkDomain(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!(str.startsWith("http://") || str.startsWith("https://")) || strArr == null) {
            return false;
        }
        String host = new URI(str).getHost();
        for (String str2 : strArr) {
            if (host.endsWith("." + str2) || host.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkUriExist(Context context, Uri uri) {
        ParcelFileDescriptor parcelFileDescriptor;
        if (context == null) {
            return false;
        }
        try {
            parcelFileDescriptor = null;
            parcelFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptor != null) {
                if (parcelFileDescriptor.getFileDescriptor() != null) {
                    Utils.closeSilently(parcelFileDescriptor);
                    return true;
                }
            }
            return false;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        } finally {
            Utils.closeSilently(parcelFileDescriptor);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x0044 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x000a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r8v10 */
    public static Uri getMediaUriByPath(@NonNull Context context, @NonNull String str) {
        Throwable th;
        Uri contentUri;
        Exception e;
        Cursor cursor;
        Uri uri = null;
        uri = null;
        Cursor cursor2 = null;
        if (context == 0 || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            contentUri = MediaStore.Files.getContentUri("external");
        } catch (Throwable th2) {
            th = th2;
            cursor2 = context;
        }
        try {
            cursor = context.getContentResolver().query(contentUri, null, "_display_name= ?", new String[]{str.substring(str.lastIndexOf("/") + 1)}, null);
            try {
                boolean moveToFirst = cursor.moveToFirst();
                context = cursor;
                if (moveToFirst) {
                    uri = ContentUris.withAppendedId(contentUri, cursor.getLong(cursor.getColumnIndex("_id")));
                    context = cursor;
                }
            } catch (Exception e2) {
                e = e2;
                Debugger.w(TAG, "getMediaUriByPath exception: ", e);
                context = cursor;
                Utils.closeSilently((Cursor) context);
                return uri;
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            Utils.closeSilently(cursor2);
            throw th;
        }
        Utils.closeSilently((Cursor) context);
        return uri;
    }

    public static boolean isUri(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(CONTENT_PREFIX);
    }

    public static ParcelFileDescriptor openUri(Context context, Uri uri) {
        if (context == null) {
            return null;
        }
        try {
            return context.getContentResolver().openFileDescriptor(uri, "r");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static <T> T openUriFd(Context context, Uri uri, OnDataCallback<T, Integer> onDataCallback) {
        Throwable th;
        ParcelFileDescriptor parcelFileDescriptor = null;
        if (context == null || onDataCallback == null) {
            return null;
        }
        try {
            ParcelFileDescriptor openUri = openUri(context, uri);
            if (openUri != null) {
                try {
                    if (openUri.getFileDescriptor() != null) {
                        T doCall = onDataCallback.doCall(Integer.valueOf(openUri.detachFd()));
                        Utils.closeSilently(openUri);
                        return doCall;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelFileDescriptor = openUri;
                    Utils.closeSilently(parcelFileDescriptor);
                    throw th;
                }
            }
            Utils.closeSilently(openUri);
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static OutputStream openUriOutStream(Context context, Uri uri) {
        if (context == null) {
            return null;
        }
        try {
            return context.getContentResolver().openOutputStream(uri);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static InputStream openUriStream(Context context, Uri uri) {
        if (context == null) {
            return null;
        }
        try {
            return context.getContentResolver().openInputStream(uri);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Uri pathToUri(String str) {
        return new Uri.Builder().scheme("file").appendPath(str).build();
    }

    public static Uri toUri(String str) {
        if (isUri(str)) {
            return Uri.parse(str);
        }
        return pathToUri(str);
    }

    public static <T> T openUri(Context context, Uri uri, OnDataCallback<T, FileDescriptor> onDataCallback) {
        Throwable th;
        ParcelFileDescriptor parcelFileDescriptor = null;
        if (context == null || onDataCallback == null) {
            return null;
        }
        try {
            ParcelFileDescriptor openUri = openUri(context, uri);
            if (openUri != null) {
                try {
                    if (openUri.getFileDescriptor() != null) {
                        T doCall = onDataCallback.doCall(openUri.getFileDescriptor());
                        Utils.closeSilently(openUri);
                        return doCall;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelFileDescriptor = openUri;
                    Utils.closeSilently(parcelFileDescriptor);
                    throw th;
                }
            }
            Utils.closeSilently(openUri);
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static <T> T openUriOutStream(Context context, Uri uri, OnDataCallback<T, OutputStream> onDataCallback) {
        Throwable th;
        OutputStream outputStream = null;
        if (onDataCallback == null) {
            return null;
        }
        try {
            OutputStream openUriOutStream = openUriOutStream(context, uri);
            if (openUriOutStream != null) {
                try {
                    T doCall = onDataCallback.doCall(openUriOutStream);
                    Utils.closeSilently(openUriOutStream);
                    return doCall;
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = openUriOutStream;
                    Utils.closeSilently(outputStream);
                    throw th;
                }
            } else {
                Utils.closeSilently(openUriOutStream);
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static <T> T openUriStream(Context context, Uri uri, OnDataCallback<T, InputStream> onDataCallback) {
        Throwable th;
        InputStream inputStream = null;
        if (onDataCallback == null) {
            return null;
        }
        try {
            InputStream openUriStream = openUriStream(context, uri);
            if (openUriStream != null) {
                try {
                    T doCall = onDataCallback.doCall(openUriStream);
                    Utils.closeSilently(openUriStream);
                    return doCall;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = openUriStream;
                    Utils.closeSilently(inputStream);
                    throw th;
                }
            } else {
                Utils.closeSilently(openUriStream);
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
