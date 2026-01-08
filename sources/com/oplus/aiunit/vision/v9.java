package com.oplus.aiunit.vision;

import android.os.IBinder;
import com.oplus.aiunit.download.core.AIDownloadImpl;
import com.oplus.aiunit.vision.p95;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleParse;
import java.io.IOException;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class v9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11145a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v9(int i, Object obj, Object obj2, Object obj3) {
        this.f11145a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11145a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                AIDownloadImpl.DownloadConnection.onServiceConnected$lambda$1((IBinder) obj3, (AIDownloadImpl) obj2, (AIDownloadImpl.DownloadConnection) obj);
                return;
            case 1:
                BaseProtocolTokenHandleParse.c((BaseProtocolTokenHandleParse) obj3, obj2, obj);
                return;
            default:
                ax2 ax2 = (ax2) obj2;
                nyi nyi = (nyi) obj;
                p95.b bVar = p95.b.this;
                if (bVar.b.isCanceled()) {
                    ax2.onFailure(bVar, new IOException("Canceled"));
                    return;
                } else {
                    ax2.onResponse(bVar, nyi);
                    return;
                }
        }
    }
}
