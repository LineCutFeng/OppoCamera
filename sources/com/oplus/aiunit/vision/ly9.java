package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hy9;
import com.oplus.linker.api.DisplayDevice;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyOafCast.kt */
/* loaded from: classes9.dex */
public final class ly9 implements sma {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hy9 f6965a;
    public final /* synthetic */ t5a b;

    public ly9(hy9 hy9, t5a t5a) {
        this.f6965a = hy9;
        this.b = t5a;
    }

    @Override // com.oplus.aiunit.vision.sma
    public final void a() {
        kg8.e("HeyOafCast", "connect startChanelConnect onFail", null);
        hy9 hy9 = this.f6965a;
        hy9.s = null;
        hy9.d = false;
        hy9.e = false;
        hy9.a(4, this.b, 3);
        Intrinsics.checkNotNullParameter("onFail", "errorMsg");
        ynm.c(kom.b, "2006022003", "2006022", null, false, new l83("1", "onFail"), 12);
    }

    @Override // com.oplus.aiunit.vision.sma
    public final void b(DisplayDevice displayDevice) {
        StringBuilder sb = new StringBuilder("connect startChanelConnect onSuccess isDeviceOpened=");
        hy9 hy9 = this.f6965a;
        k3c.a(sb, hy9.f, "HeyOafCast", null);
        if (displayDevice != null) {
            oy9 oy9 = (oy9) this.b;
            oy9.getClass();
            Intrinsics.checkNotNullParameter(displayDevice, "<set-?>");
            oy9.f8273a = displayDevice;
        }
        hy9.s = null;
        hy9.d = false;
        hy9.e = false;
        boolean z = hy9.f;
        e31 e31 = hy9.E;
        if (!z) {
            Stack<Runnable> stack = hy9.D;
            if (!stack.contains(e31)) {
                stack.push(e31);
            }
            hy9.d dVar = hy9.N;
            ox9 ox9 = hy9.p;
            ox9.k(dVar);
            ox9.g();
            return;
        }
        e31.run();
    }
}
