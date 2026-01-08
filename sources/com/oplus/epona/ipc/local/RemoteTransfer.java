package com.oplus.epona.ipc.local;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.aiunit.vision.et7;
import com.oplus.aiunit.vision.o0c;
import com.oplus.aiunit.vision.q6j;
import com.oplus.aiunit.vision.tfi;
import com.oplus.aiunit.vision.xb7;
import com.oplus.epona.IRemoteTransfer;
import com.oplus.epona.ITransferCallback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;

/* loaded from: classes5.dex */
public class RemoteTransfer extends IRemoteTransfer.Stub {
    private static final String TAG;
    private static volatile RemoteTransfer sInstance;

    private RemoteTransfer() {
    }

    public static RemoteTransfer getInstance() {
        if (sInstance == null) {
            synchronized (RemoteTransfer.class) {
                if (sInstance == null) {
                    sInstance = new RemoteTransfer();
                }
            }
        }
        return sInstance;
    }

    public static /* synthetic */ void lambda$asyncCall$0(ITransferCallback iTransferCallback, Response response) {
        try {
            iTransferCallback.onReceive(response);
        } catch (RemoteException e) {
            o0c.b(TAG, "failed to asyncCall and exception is %s", e.toString());
        }
    }

    @Override // com.oplus.epona.IRemoteTransfer
    public void asyncCall(Request request, ITransferCallback iTransferCallback) {
        tfi c = xb7.c(request);
        et7 et7 = new et7(iTransferCallback);
        tfi.a aVar = new tfi.a(et7);
        if (c.c.getAndSet(true)) {
            if (o0c.f7858a) {
                Log.w("Epona->RealCall", "asyncExecute has been executed");
            }
            et7.onReceive(Response.defaultErrorResponse());
        }
        q6j q6j = c.f10333a;
        synchronized (q6j) {
            if (q6j.c.size() < 64) {
                q6j.c.add(aVar);
                q6j.f8832a.execute(aVar);
            } else {
                q6j.b.add(aVar);
            }
        }
    }

    @Override // com.oplus.epona.IRemoteTransfer
    public Response call(Request request) {
        return xb7.c(request).a();
    }

    @Override // com.oplus.epona.IRemoteTransfer.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        try {
            return super.onTransact(i, parcel, parcel2, i2);
        } catch (RuntimeException e) {
            o0c.b(TAG, "onTransact Exception: " + e.toString(), new Object[0]);
            throw e;
        }
    }
}
