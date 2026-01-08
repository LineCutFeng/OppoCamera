package com.oplus.aiunit.vision;

import androidx.graphics.opengl.GLThread;
import androidx.profileinstaller.ProfileInstaller;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class zf8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12973a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zf8(int i, int i2, Object obj, Object obj2) {
        this.f12973a = i2;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12973a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                GLThread.requestRender$lambda$23$lambda$22((GLThread) obj2, i2, (Runnable) obj);
                return;
            default:
                ProfileInstaller.a((ProfileInstaller.DiagnosticsCallback) obj2, i2, obj);
                return;
        }
    }
}
