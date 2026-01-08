package com.oplus.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.oplus.aiunit.vision.jc3;
import com.oplus.aiunit.vision.m9e;
import com.oplus.aiunit.vision.n9e;
import com.oplus.aiunit.vision.nge;
import com.oplus.ocs.base.common.AuthResult;
import com.oplus.ocs.base.common.api.a;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes11.dex */
public final class i implements nge {

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f15983a = new ReentrantLock();
    public final a.e b;

    public i(Context context, a aVar, a.c cVar, jc3 jc3) {
        boolean z;
        a.AbstractC1053a<?, O> aVar2 = aVar.f15974a;
        if (aVar2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.b = aVar2.buildClient(context, Looper.getMainLooper(), jc3, cVar);
            return;
        }
        throw new IllegalStateException("The ClientBuilder is null");
    }

    @Override // com.oplus.aiunit.vision.nge
    public final int a() {
        a.e eVar = this.b;
        if (eVar != null) {
            return eVar.getMinApkVersion();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.nge
    public final <T> void addQueue(f<T> fVar) {
        a.e eVar = this.b;
        if (eVar != null) {
            eVar.addQueue(fVar);
        }
    }

    @Override // com.oplus.aiunit.vision.nge
    public final void connect() {
        ReentrantLock reentrantLock = this.f15983a;
        reentrantLock.lock();
        try {
            try {
                a.e eVar = this.b;
                if (eVar != null) {
                    eVar.connect();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.nge
    public final void disconnect() {
        ReentrantLock reentrantLock = this.f15983a;
        reentrantLock.lock();
        a.e eVar = this.b;
        try {
            if (eVar != null) {
                try {
                    if (eVar.isConnected()) {
                        eVar.disconnect();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.nge
    public final AuthResult getAuthResult() {
        a.e eVar = this.b;
        if (eVar != null) {
            return eVar.getAuthResult();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.nge
    public final IBinder getRemoteService() {
        a.e eVar = this.b;
        if (eVar != null) {
            return eVar.getRemoteService();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.nge
    public final boolean isConnected() {
        a.e eVar = this.b;
        if (eVar != null) {
            return eVar.isConnected();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.nge
    public final void setOnConnectionFailedListener(m9e m9e, Handler handler) {
        a.e eVar = this.b;
        if (eVar != null) {
            eVar.setOnConnectionFailedListener(m9e, handler);
        }
    }

    @Override // com.oplus.aiunit.vision.nge
    public final void setOnConnectionSucceedListener(n9e n9e, Handler handler) {
        a.e eVar = this.b;
        if (eVar != null) {
            eVar.setOnConnectionSucceedListener(n9e, handler);
        }
    }
}
