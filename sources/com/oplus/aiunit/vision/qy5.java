package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DualImageHdrMode.kt */
/* loaded from: classes10.dex */
public final class qy5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SurfaceControl.Transaction $transaction;
    final /* synthetic */ ey5 this$0;

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMetadata] setMetaData result " + this.$it;
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMetadata], ignore for metadata is null.";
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
            return "[updateMetadata], ignore for session is null.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qy5(ey5 ey5, SurfaceControl.Transaction transaction) {
        super(0);
        this.this$0 = ey5;
        this.$transaction = transaction;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        IHdrMetadataPack metadata;
        ey5 ey5 = this.this$0;
        IBrightenSession iBrightenSession = ey5.g;
        if (iBrightenSession == null) {
            kg8.H("DualImageHdrMode", 3, c.INSTANCE);
            return;
        }
        rba rba = ey5.e;
        if (rba == null || (metadata = rba.getMetadata()) == null) {
            kg8.H("DualImageHdrMode", 3, b.INSTANCE);
        } else {
            kg8.c("DualImageHdrMode", 3, new a(iBrightenSession.H3(this.$transaction, metadata, px6.d.f8730a)));
        }
    }
}
