package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.callback.ProcessCallback;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class b68 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2228a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b68(int i, Object obj, Object obj2, Object obj3) {
        this.f2228a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2228a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                ((FrameDetector) obj3).lambda$processAsync$0((FrameInputSlot) obj2, (ProcessCallback) obj);
                return;
            case 1:
                g0d g0d = (g0d) obj3;
                Intrinsics.checkNotNullParameter(g0d, "this$0");
                Intrinsics.checkNotNullParameter(obj2, "$subscriber");
                Intrinsics.checkNotNullParameter(obj, "$param");
                g0d.f4359a.invoke(obj2, obj);
                return;
            default:
                ((DrmSessionEventListener.EventDispatcher) obj3).lambda$drmSessionManagerError$2((DrmSessionEventListener) obj2, (Exception) obj);
                return;
        }
    }
}
