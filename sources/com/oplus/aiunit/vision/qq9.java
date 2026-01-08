package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class qq9 implements ypa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xq9 f9109a;

    public /* synthetic */ qq9(xq9 xq9) {
        this.f9109a = xq9;
    }

    @Override // com.oplus.aiunit.vision.ypa
    public final void onUpdate() {
        xq9 xq9 = this.f9109a;
        Intrinsics.checkNotNullParameter(xq9, "this$0");
        if (!xq9.g) {
            kg8.i("HdrImageEditorTransition", new ar9(xq9), 2);
            return;
        }
        IBrightenSession iBrightenSession = xq9.i;
        if (iBrightenSession != null) {
            xq9.d(iBrightenSession);
        }
    }
}
