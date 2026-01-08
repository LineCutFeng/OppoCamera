package com.oplus.dmp.sdk.connector.impl.provider;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.aiunit.vision.mz4;
import com.oplus.dmp.sdk.GlobalContext;

/* loaded from: classes5.dex */
public class ContentProviderCalling {
    private static final String TAG = "ContentProviderCalling";

    private ContentProviderCalling() {
    }

    private static Bundle callInternal(String str, String str2, String str3, Bundle bundle) {
        if (str2 != null) {
            Context context = GlobalContext.getContext();
            if (context != null) {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver != null) {
                    try {
                        ContentProviderClient acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(str);
                        try {
                            if (acquireUnstableContentProviderClient != null) {
                                Bundle call = acquireUnstableContentProviderClient.call(str2, str3, bundle);
                                acquireUnstableContentProviderClient.close();
                                return call;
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
            throw new IllegalStateException("IllegalStateException: method can not be null");
        }
    }

    public static Bundle callSafely(String str, String str2, String str3, Bundle bundle) {
        try {
            return callInternal(str, str2, str3, bundle);
        } catch (RemoteException | IllegalStateException e) {
            Log.e(TAG, String.format("call(method[%s] arg[%s]) dmp fail: %s", str2, str3, e.getMessage()));
            return null;
        }
    }

    public static Bundle callWithException(String str, String str2, String str3, Bundle bundle) {
        return callInternal(str, str2, str3, bundle);
    }

    public static Bundle callWithRemoteException(String str, String str2, String str3, Bundle bundle) {
        try {
            return callInternal(str, str2, str3, bundle);
        } catch (IllegalStateException e) {
            Log.e(TAG, String.format("call(auth[%s] method[%s] arg[%s]) fail: %s", str, str2, str3, e.getMessage()));
            return null;
        }
    }
}
