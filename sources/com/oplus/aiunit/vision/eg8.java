package com.oplus.aiunit.vision;

import androidx.graphics.opengl.GLThread;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class eg8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3674a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eg8(int i, Object obj, Object obj2) {
        this.f3674a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3674a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                GLThread.tearDown$lambda$21$lambda$20((GLThread) obj2, (Runnable) obj);
                return;
            default:
                igm igm = (igm) obj2;
                du6 du6 = (du6) obj;
                int i2 = du6.v;
                Intrinsics.checkNotNullParameter(du6, "this$0");
                if (igm != null) {
                    igm.u(du6.f.B());
                    return;
                }
                return;
        }
    }
}
