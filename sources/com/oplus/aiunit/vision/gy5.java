package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class gy5 implements v4a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4840a;
    public final /* synthetic */ IBrightenSession b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gy5(Object obj, IBrightenSession iBrightenSession, int i) {
        this.f4840a = i;
        this.c = obj;
        this.b = iBrightenSession;
    }

    @Override // com.oplus.aiunit.vision.v4a
    public final void a(boolean z) {
        IBrightenSession iBrightenSession = this.b;
        int i = this.f4840a;
        Object obj = this.c;
        switch (i) {
            case 0:
                hy5.a((ey5) obj, iBrightenSession, z);
                return;
            default:
                xq9 xq9 = (xq9) obj;
                Intrinsics.checkNotNullParameter(xq9, "this$0");
                Intrinsics.checkNotNullParameter(iBrightenSession, "$session");
                kg8.i("HdrImageEditorTransition", uq9.INSTANCE, 2);
                xq9.i = iBrightenSession;
                rba invoke = xq9.b.invoke();
                if (invoke == null) {
                    kg8.u("HdrImageEditorTransition", null, er9.INSTANCE, 2);
                    return;
                } else if (!invoke.f().isRecycled()) {
                    Bitmap f = invoke.f();
                    Bitmap copy = f.copy(a42.f(f), false);
                    Intrinsics.checkNotNull(copy);
                    IBrightenSession.a.b(iBrightenSession, copy, null, 5);
                    IBrightenSession.a.c(iBrightenSession, invoke.getMetadata().copy(), null, 5);
                    iBrightenSession.K2(EdrFlags.ENABLE_HDR_IMAGE);
                    xq9.d(iBrightenSession);
                    return;
                } else {
                    kg8.u("HdrImageEditorTransition", null, dr9.INSTANCE, 2);
                    return;
                }
        }
    }
}
