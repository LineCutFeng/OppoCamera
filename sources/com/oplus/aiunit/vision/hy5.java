package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import com.oplus.aiunit.vision.es9;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DualImageHdrMode.kt */
/* loaded from: classes10.dex */
public final class hy5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SurfaceControl $sfControl;
    final /* synthetic */ ey5 this$0;

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createBrightenSession: brightenSession is created.";
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ IBrightenSession $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(IBrightenSession iBrightenSession) {
            super(0);
            this.$this_apply = iBrightenSession;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createBrightenSession] open session " + this.$this_apply + " successfully.";
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createBrightenSession] open session fail.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hy5(ey5 ey5, SurfaceControl surfaceControl) {
        super(0);
        this.this$0 = ey5;
        this.$sfControl = surfaceControl;
    }

    public static final void invoke$lambda$1$lambda$0(ey5 ey5, IBrightenSession iBrightenSession, boolean z) {
        Intrinsics.checkNotNullParameter(ey5, "this$0");
        Intrinsics.checkNotNullParameter(iBrightenSession, "$this_apply");
        if (z) {
            kg8.c("DualImageHdrMode", 3, new b(iBrightenSession));
            ey5.g = iBrightenSession;
            es9.b bVar = ey5.f3892a;
            bVar.f3828a = true;
            bVar.b = true;
            bVar.c = false;
            return;
        }
        kg8.c("DualImageHdrMode", 3, c.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        f v5;
        ey5 ey5 = this.this$0;
        if (ey5.g != null) {
            kg8.H("DualImageHdrMode", 3, a.INSTANCE);
            return;
        }
        pba pba = (pba) ey5.f.getValue();
        if (pba != null && (v5 = pba.v5()) != null) {
            xe2 a2 = v5.a(IScreen.BrightenScene.PICTURE_EDITOR_PAGE_HDR);
            a2.Y6(this.$sfControl, new gy5(this.this$0, a2, 0));
        }
    }
}
