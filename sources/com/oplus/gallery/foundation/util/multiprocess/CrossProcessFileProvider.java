package com.oplus.gallery.foundation.util.multiprocess;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.zv7;
import com.oplus.aiunit.vision.zxh;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes9.dex */
public class CrossProcessFileProvider extends ContentProvider {
    private static final String ATTR_NAME = "name";
    private static final String ATTR_PATH = "path";
    private static final String AUTHORITY = "com.oplus.gallery.foundation.util.multiprocess.CrossProcessFileProvider";
    private static final String CALL_ENTER_DELETE = "delete";
    private static final String CALL_ENTER_GET_TYPE = "getType";
    private static final String CALL_ENTER_OPEN_FILE = "openFile";
    private static final String CALL_ENTER_QUERY = "query";
    private static final String CAMERA_PKG = "com.oplus.camera";
    private static final String DEFAULT_TYPE = "application/octet-stream";
    private static final String META_DATA_FILE_PROVIDER_PATHS = "android.support.FILE_PROVIDER_PATHS";
    private static final String TAG = "CrossProcessFileProvider";
    private static final String TAG_CACHE_PATH = "cache-path";
    private static final String TAG_EXTERNAL = "external-path";
    private static final String TAG_EXTERNAL_CACHE = "external-cache-path";
    private static final String TAG_EXTERNAL_FILES = "external-files-path";
    private static final String TAG_EXTERNAL_MEDIA = "external-media-path";
    private static final String TAG_FILES_PATH = "files-path";
    private static final String TAG_ROOT_PATH = "root-path";
    private static final String URI_STRING = "uri";
    private a mStrategy;
    private static final String[] COLUMNS = {GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, "uri"};
    private static final File DEVICE_ROOT = new File("/");
    private static final HashMap<String, a> STRATEGY_CACHE = new HashMap<>();

    /* loaded from: classes9.dex */
    public interface a {
        File getFileForUri(Uri uri);
    }

    /* loaded from: classes9.dex */
    public static class b implements a {

        /* renamed from: a  reason: collision with root package name */
        public final HashMap<String, File> f14064a = new HashMap<>();

        public final void a(String str, File file) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.f14064a.put(str, file.getCanonicalFile());
                } catch (IOException e) {
                    throw new IllegalArgumentException(zv7.a("Failed to resolve canonical path for ", file), e);
                }
            } else {
                throw new IllegalArgumentException("Name must not be empty");
            }
        }

        @Override // com.oplus.gallery.foundation.util.multiprocess.CrossProcessFileProvider.a
        public final File getFileForUri(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            if (encodedPath == null) {
                return null;
            }
            int indexOf = encodedPath.indexOf(47, 1);
            String decode = Uri.decode(encodedPath.substring(1, indexOf));
            String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
            File file = this.f14064a.get(decode);
            if (file != null) {
                File file2 = new File(file, decode2);
                try {
                    File canonicalFile = file2.getCanonicalFile();
                    if (canonicalFile.getPath().startsWith(file.getPath())) {
                        return canonicalFile;
                    }
                    throw new SecurityException("Resolved path jumped beyond configured root");
                } catch (IOException unused) {
                    throw new IllegalArgumentException(zv7.a("Failed to resolve canonical path for ", file2));
                }
            } else {
                throw new IllegalArgumentException(zxh.a("Unable to find configured root for ", uri));
            }
        }
    }

    private static File buildPath(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    private static String[] copyOf(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    private Cursor getCursorIfNotDirectory(@NonNull Uri uri, String[] strArr, File file) {
        int i;
        if (strArr == null) {
            strArr = COLUMNS;
        }
        String[] strArr2 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str : strArr) {
            if (GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME.equals(str)) {
                strArr2[i2] = GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME;
                i = i2 + 1;
                objArr[i2] = file.getName();
            } else if (GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE.equals(str)) {
                strArr2[i2] = GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE;
                i = i2 + 1;
                objArr[i2] = Long.valueOf(file.length());
            } else if ("uri".equals(str)) {
                strArr2[i2] = "uri";
                i = i2 + 1;
                objArr[i2] = uri;
            }
            i2 = i;
        }
        String[] copyOf = copyOf(strArr2, i2);
        Object[] copyOf2 = copyOf(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(copyOf, 1);
        matrixCursor.addRow(copyOf2);
        return matrixCursor;
    }

    public static File[] getExternalCacheDirs(Context context) {
        return context.getExternalCacheDirs();
    }

    private static File[] getExternalFilesDirs(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    private a getPathStrategy(String str) {
        HashMap<String, a> hashMap = STRATEGY_CACHE;
        synchronized (hashMap) {
            if (this.mStrategy != null) {
                kg8.b(TAG, 3, "[getPathStrategy] tag: " + str + " process:" + getCallingPackage() + " mStrategy is initialized, return");
                return this.mStrategy;
            }
            a aVar = hashMap.get(AUTHORITY);
            if (aVar == null) {
                try {
                    aVar = parsePathStrategy(getContext(), AUTHORITY);
                    hashMap.put(AUTHORITY, aVar);
                } catch (IOException | XmlPullParserException e) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                }
            }
            this.mStrategy = aVar;
            return aVar;
        }
    }

    private static int modeToMode(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException(lda.b("Invalid mode: ", str));
    }

    private static a parsePathStrategy(Context context, String str) {
        File file;
        b bVar = new b();
        ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
        if (resolveContentProvider == null) {
            return null;
        }
        XmlResourceParser loadXmlMetaData = resolveContentProvider.loadXmlMetaData(context.getPackageManager(), META_DATA_FILE_PROVIDER_PATHS);
        try {
            if (loadXmlMetaData != null) {
                while (true) {
                    int next = loadXmlMetaData.next();
                    if (next == 1) {
                        loadXmlMetaData.close();
                        return bVar;
                    } else if (next == 2) {
                        String name = loadXmlMetaData.getName();
                        String attributeValue = loadXmlMetaData.getAttributeValue(null, "name");
                        String attributeValue2 = loadXmlMetaData.getAttributeValue(null, "path");
                        if (TAG_ROOT_PATH.equals(name)) {
                            file = DEVICE_ROOT;
                        } else if (TAG_FILES_PATH.equals(name)) {
                            file = context.getFilesDir();
                        } else if (TAG_CACHE_PATH.equals(name)) {
                            file = context.getCacheDir();
                        } else if (TAG_EXTERNAL.equals(name)) {
                            file = Environment.getExternalStorageDirectory();
                        } else if (TAG_EXTERNAL_FILES.equals(name)) {
                            File[] externalFilesDirs = getExternalFilesDirs(context, null);
                            if (externalFilesDirs.length > 0) {
                                file = externalFilesDirs[0];
                            }
                            file = null;
                        } else if (TAG_EXTERNAL_CACHE.equals(name)) {
                            File[] externalCacheDirs = getExternalCacheDirs(context);
                            if (externalCacheDirs.length > 0) {
                                file = externalCacheDirs[0];
                            }
                            file = null;
                        } else {
                            if (TAG_EXTERNAL_MEDIA.equals(name)) {
                                File[] externalMediaDirs = context.getExternalMediaDirs();
                                if (externalMediaDirs.length > 0) {
                                    file = externalMediaDirs[0];
                                }
                            }
                            file = null;
                        }
                        if (file != null) {
                            bVar.a(attributeValue, buildPath(file, attributeValue2));
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
            }
        } catch (Throwable th) {
            if (loadXmlMetaData != null) {
                try {
                    loadXmlMetaData.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, String str, String[] strArr) {
        return getPathStrategy("delete").getFileForUri(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(@NonNull Uri uri) {
        String mimeTypeFromExtension;
        File fileForUri = getPathStrategy(CALL_ENTER_GET_TYPE).getFileForUri(uri);
        int lastIndexOf = fileForUri.getName().lastIndexOf(46);
        if (lastIndexOf < 0 || (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileForUri.getName().substring(lastIndexOf + 1))) == null) {
            return DEFAULT_TYPE;
        }
        return mimeTypeFromExtension;
    }

    @Override // android.content.ContentProvider
    public Uri insert(@NonNull Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(@NonNull Uri uri, @NonNull String str) {
        return ParcelFileDescriptor.open(getPathStrategy(CALL_ENTER_OPEN_FILE).getFileForUri(uri), modeToMode(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(@NonNull Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!Objects.equals(getCallingPackage(), CAMERA_PKG)) {
            kg8.j(3, TAG, "[query] process:" + getCallingPackage() + " not permitted");
            return null;
        }
        File fileForUri = getPathStrategy("query").getFileForUri(uri);
        kg8.b(TAG, 3, "[query]:" + fileForUri.getAbsolutePath() + ", uri:" + uri);
        File parentFile = fileForUri.getParentFile();
        if (parentFile == null) {
            kg8.j(3, TAG, "[query] parent file is null");
            return null;
        }
        if (!parentFile.exists() && !parentFile.mkdir()) {
            kg8.j(3, TAG, "[query] create directory failed");
        }
        if (!fileForUri.exists()) {
            try {
                if (!fileForUri.createNewFile()) {
                    kg8.j(3, TAG, "createNewFile failed");
                    return null;
                }
            } catch (IOException e) {
                kg8.j(3, TAG, "createNewFile exception:" + e.getMessage());
                return null;
            }
        }
        if (!fileForUri.isDirectory()) {
            return getCursorIfNotDirectory(uri, strArr, fileForUri);
        }
        if (fileForUri.listFiles() == null) {
            kg8.j(3, TAG, "[query] no files");
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    private static Object[] copyOf(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }
}
