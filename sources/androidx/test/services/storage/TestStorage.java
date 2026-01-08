package androidx.test.services.storage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.internal.util.Checks;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.platform.io.PlatformTestStorage;
import androidx.test.services.storage.file.HostedFile;
import androidx.test.services.storage.file.PropertyFile;
import androidx.test.services.storage.internal.TestStorageUtil;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@ExperimentalTestApi
/* loaded from: classes.dex */
public final class TestStorage implements PlatformTestStorage {
    private static final String PROPERTIES_FILE_NAME = "properties.dat";
    private static final String TAG = "TestStorage";
    private final ContentResolver contentResolver;

    public TestStorage() {
        this(InstrumentationRegistry.getInstrumentation().getTargetContext().getContentResolver());
    }

    private static Cursor doQuery(ContentResolver contentResolver, Uri uri) {
        Checks.checkNotNull(contentResolver);
        Checks.checkNotNull(uri);
        Cursor query = contentResolver.query(uri, null, null, null, null);
        if (query != null) {
            return query;
        }
        throw new TestStorageException(String.format("Failed to resolve query for URI: %s", uri));
    }

    public static Uri getInputFileUri(String str) {
        Checks.checkNotNull(str);
        return HostedFile.buildUri(HostedFile.FileHost.TEST_FILE, str);
    }

    public static Uri getOutputFileUri(String str) {
        Checks.checkNotNull(str);
        return HostedFile.buildUri(HostedFile.FileHost.OUTPUT, str);
    }

    private static Map<String, String> getProperties(Cursor cursor) {
        Checks.checkNotNull(cursor);
        HashMap hashMap = new HashMap();
        while (cursor.moveToNext()) {
            hashMap.put(cursor.getString(PropertyFile.Column.NAME.getPosition()), cursor.getString(PropertyFile.Column.VALUE.getPosition()));
        }
        return hashMap;
    }

    private static Uri getPropertyFileUri() {
        return HostedFile.buildUri(HostedFile.FileHost.EXPORT_PROPERTIES, PROPERTIES_FILE_NAME);
    }

    private static void silentlyClose(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public void addOutputProperties(Map<String, Serializable> map) {
        Throwable th;
        Map<String, Serializable> outputProperties;
        FileNotFoundException e;
        IOException e2;
        ObjectOutputStream objectOutputStream;
        if (map != null && !map.isEmpty()) {
            try {
                outputProperties = getOutputProperties();
                outputProperties.putAll(map);
                try {
                    objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(TestStorageUtil.getOutputStream(getPropertyFileUri(), this.contentResolver)));
                } catch (FileNotFoundException e3) {
                    e = e3;
                } catch (IOException e4) {
                    e2 = e4;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                objectOutputStream.writeObject(outputProperties);
                silentlyClose(objectOutputStream);
            } catch (FileNotFoundException e5) {
                e = e5;
                throw new TestStorageException("Unable to create file", e);
            } catch (IOException e6) {
                e2 = e6;
                throw new TestStorageException("I/O error occurred during reading test properties.", e2);
            } catch (Throwable th3) {
                th = th3;
                silentlyClose(objectOutputStream);
                throw th;
            }
        }
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public String getInputArg(String str) {
        Checks.checkNotNull(str);
        Uri buildUri = PropertyFile.buildUri(PropertyFile.Authority.TEST_ARGS, str);
        Cursor cursor = null;
        try {
            Cursor doQuery = doQuery(this.contentResolver, buildUri);
            if (doQuery.getCount() == 0) {
                throw new TestStorageException(String.format("Query for URI '%s' did not return any results. Make sure the argName is actually being passed in as a test argument.", buildUri));
            } else if (doQuery.getCount() <= 1) {
                doQuery.moveToFirst();
                String string = doQuery.getString(PropertyFile.Column.VALUE.getPosition());
                doQuery.close();
                return string;
            } else {
                throw new TestStorageException(String.format("Query for URI '%s' returned more than one result. Weird.", buildUri));
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public Map<String, String> getInputArgs() {
        Cursor cursor = null;
        try {
            cursor = doQuery(this.contentResolver, PropertyFile.buildUri(PropertyFile.Authority.TEST_ARGS));
            return getProperties(cursor);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x002c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0042 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0058 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.test.services.storage.TestStorage] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.InputStream] */
    @Override // androidx.test.platform.io.PlatformTestStorage
    public Map<String, Serializable> getOutputProperties() {
        Throwable th;
        InputStream inputStream;
        Throwable e;
        ObjectInputStream objectInputStream;
        try {
            Uri propertyFileUri = getPropertyFileUri();
            ObjectInputStream objectInputStream2 = null;
            try {
                this = TestStorageUtil.getInputStream(propertyFileUri, this.contentResolver);
                try {
                    objectInputStream = new ObjectInputStream(this);
                } catch (FileNotFoundException unused) {
                } catch (IOException | ClassNotFoundException e2) {
                    e = e2;
                }
                try {
                    Map<String, Serializable> map = (Map) objectInputStream.readObject();
                    if (map == null) {
                        map = new HashMap<>();
                    }
                    silentlyClose(objectInputStream);
                    silentlyClose((InputStream) this);
                    return map;
                } catch (FileNotFoundException unused2) {
                    objectInputStream2 = objectInputStream;
                    Log.i(TAG, String.format("%s: does not exist, we must be the first call.", propertyFileUri));
                    inputStream = this;
                    silentlyClose(objectInputStream2);
                    silentlyClose(inputStream);
                    return new HashMap();
                } catch (IOException | ClassNotFoundException e3) {
                    e = e3;
                    objectInputStream2 = objectInputStream;
                    Log.w(TAG, "Failed to read recorded stats!", e);
                    inputStream = this;
                    silentlyClose(objectInputStream2);
                    silentlyClose(inputStream);
                    return new HashMap();
                } catch (Throwable th2) {
                    th = th2;
                    objectInputStream2 = objectInputStream;
                    silentlyClose(objectInputStream2);
                    silentlyClose((InputStream) this);
                    throw th;
                }
            } catch (FileNotFoundException unused3) {
                this = null;
            } catch (IOException | ClassNotFoundException e4) {
                e = e4;
                this = null;
            } catch (Throwable th3) {
                th = th3;
                this = 0;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public InputStream openInputFile(String str) {
        return TestStorageUtil.getInputStream(getInputFileUri(str), this.contentResolver);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public InputStream openInternalInputFile(String str) {
        Checks.checkNotNull(str);
        return TestStorageUtil.getInputStream(HostedFile.buildUri(HostedFile.FileHost.INTERNAL_USE_ONLY, str), this.contentResolver);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public OutputStream openInternalOutputFile(String str) {
        Checks.checkNotNull(str);
        return TestStorageUtil.getOutputStream(HostedFile.buildUri(HostedFile.FileHost.INTERNAL_USE_ONLY, str), this.contentResolver);
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public OutputStream openOutputFile(String str) {
        return openOutputFile(str, false);
    }

    public TestStorage(ContentResolver contentResolver) {
        this.contentResolver = contentResolver;
    }

    private static void silentlyClose(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // androidx.test.platform.io.PlatformTestStorage
    public OutputStream openOutputFile(String str, boolean z) {
        Checks.checkNotNull(str);
        return TestStorageUtil.getOutputStream(getOutputFileUri(str), this.contentResolver, z);
    }
}
