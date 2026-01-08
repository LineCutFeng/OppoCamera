package com.oplus.aiunit.vision;

import androidx.graphics.opengl.GLThread;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class fg8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4120a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fg8(int i, Object obj, Object obj2) {
        this.f4120a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4120a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                GLThread.addEGLCallbacks$lambda$11$lambda$10((GLThread) obj2, (ArrayList) obj);
                return;
            default:
                mhl mhl = (mhl) obj2;
                Intrinsics.checkNotNullParameter(mhl, "this$0");
                mhl.f0((yvl) obj);
                return;
        }
    }
}
