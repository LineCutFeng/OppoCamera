package com.oplus.dmp.sdk.connector.impl;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.connector.api.IChannel;
import com.oplus.dmp.sdk.connector.api.IResponse;

/* loaded from: classes5.dex */
public class Connections {
    private static final String TAG = "Connections";

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x0007 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.dmp.sdk.connector.api.IResponse$IWrapper] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.dmp.sdk.connector.api.IResponse$IWrapper] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.oplus.dmp.sdk.connector.api.IResponse$IWrapper] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.oplus.dmp.sdk.connector.api.IResponse$IWrapper] */
    @NonNull
    public static <R> IResponse<R> connect(IChannel<R> iChannel, String str, Bundle bundle) {
        IResponse<R> iResponse;
        IResponse.IWrapper<R> responseWrapper = iChannel.getResponseWrapper();
        if (responseWrapper != 0) {
            try {
                R call = iChannel.call(str, bundle);
                if (call == null) {
                    iResponse = responseWrapper.error(100);
                } else {
                    iResponse = responseWrapper.wrap(call);
                }
            } catch (RemoteException e) {
                iResponse = responseWrapper.exception(300, e);
            } catch (IllegalStateException e2) {
                iResponse = responseWrapper.exception(200, e2);
            } catch (Exception e3) {
                iResponse = responseWrapper.exception(360, e3);
            }
            String str2 = TAG;
            responseWrapper = (IResponse.IWrapper<R>) new Object[0];
            Logger.i(str2, "connection over, result:" + iResponse, responseWrapper);
            return iResponse;
        }
        Logger.e(TAG, "execute failed: must define the response wrapper", new Object[0]);
        throw new UnsupportedOperationException("must define the response wrapper");
    }
}
