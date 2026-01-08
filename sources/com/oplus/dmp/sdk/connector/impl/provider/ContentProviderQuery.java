package com.oplus.dmp.sdk.connector.impl.provider;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.aiunit.vision.mz4;
import com.oplus.dmp.sdk.GlobalContext;

/* loaded from: classes5.dex */
public class ContentProviderQuery {
    private static final String TAG = "ContentProviderQuery";

    private ContentProviderQuery() {
    }

    private static Cursor queryInternal(Uri uri, String[] strArr, Bundle bundle) {
        if (uri != null) {
            Context context = GlobalContext.getContext();
            if (context != null) {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver != null) {
                    try {
                        ContentProviderClient acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                        try {
                            if (acquireUnstableContentProviderClient != null) {
                                Cursor query = acquireUnstableContentProviderClient.query(uri, strArr, bundle, null);
                                acquireUnstableContentProviderClient.close();
                                return query;
                            }
                            throw new RemoteException("Acquired ContentProviderClient is null");
                        } catch (Throwable th) {
                            if (acquireUnstableContentProviderClient != null) {
                                try {
                                    acquireUnstableContentProviderClient.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (DeadObjectException e) {
                        throw new RemoteException("provider client dead: " + e.getMessage());
                    } catch (RemoteException e2) {
                        throw new RemoteException("remote failed: " + e2.getMessage());
                    } catch (Exception e3) {
                        throw new RemoteException(mz4.b(e3, new StringBuilder("remote exception: ")));
                    }
                } else {
                    throw new IllegalStateException("IllegalStateException: contentResolver is null");
                }
            } else {
                throw new IllegalStateException("IllegalStateException: context is null");
            }
        } else {
            throw new IllegalStateException("IllegalStateException: uri can not be null");
        }
    }

    public static Cursor querySafely(Uri uri, Bundle bundle) {
        try {
            return queryInternal(uri, null, bundle);
        } catch (RemoteException | IllegalStateException e) {
            Log.e(TAG, String.format("query(uri[%s]) dmp fail: %s", uri, e.getMessage()));
            return null;
        }
    }

    public static Cursor queryWithException(Uri uri, String[] strArr, Bundle bundle) {
        return queryInternal(uri, strArr, bundle);
    }

    public static Cursor queryWithRemoteException(Uri uri, String[] strArr, Bundle bundle) {
        try {
            return queryInternal(uri, strArr, bundle);
        } catch (IllegalStateException e) {
            Log.e(TAG, String.format("query(uri[%s]) fail: %s", uri, e.getMessage()));
            return null;
        }
    }

    public static Cursor querySafely(Uri uri, String[] strArr, Bundle bundle) {
        try {
            return queryInternal(uri, strArr, bundle);
        } catch (RemoteException | IllegalStateException e) {
            Log.e(TAG, String.format("query(uri[%s]) dmp fail: %s", uri, e.getMessage()));
            return null;
        }
    }
}
