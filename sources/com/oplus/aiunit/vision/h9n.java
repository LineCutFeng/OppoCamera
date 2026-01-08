package com.oplus.aiunit.vision;

import androidx.media3.common.util.Util;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h9n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4985a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h9n(int i, Object obj, Object obj2, Object obj3) {
        this.f4985a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4985a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                Util.lambda$transformFutureAsync$2((ListenableFuture) obj3, (SettableFuture) obj2, (AsyncFunction) obj);
                return;
            default:
                ((CloudIOScheduler) obj3).lambda$delete$9((CloudIOFile) obj2, (CloudDataType) obj);
                return;
        }
    }
}
