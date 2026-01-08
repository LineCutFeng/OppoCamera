package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageRendererCompatLHDR.kt */
/* loaded from: classes8.dex */
public final class ur9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ IBrightenSession $brightenSession;
    final /* synthetic */ rba $hdrContent;
    final /* synthetic */ Bitmap $sharedBitmap;
    final /* synthetic */ or9<Object, Object> this$0;

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ or9<Object, Object> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(or9<Object, Object> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[updateEdrParams] skip , renderer index "), this.this$0.j, ", set grayImage failed");
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ or9<Object, Object> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(or9<Object, Object> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[updateEdrParams] skip , renderer index "), this.this$0.j, ", set metadata failed");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ur9(IBrightenSession iBrightenSession, Bitmap bitmap, rba rba, or9<Object, Object> or9) {
        super(0);
        this.$brightenSession = iBrightenSession;
        this.$sharedBitmap = bitmap;
        this.$hdrContent = rba;
        this.this$0 = or9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!IBrightenSession.a.b(this.$brightenSession, this.$sharedBitmap, null, 5)) {
            kg8.s("HdrImageRendererCompatLHDR", 3, null, new a(this.this$0), 4);
        } else if (!IBrightenSession.a.c(this.$brightenSession, this.$hdrContent.getMetadata(), null, 5)) {
            kg8.s("HdrImageRendererCompatLHDR", 3, null, new b(this.this$0), 4);
        } else {
            this.this$0.t = true;
            if (!((Boolean) this.this$0.o.getValue()).booleanValue()) {
                this.this$0.T(EdrFlags.ENABLE_HDR_IMAGE_ANIMATED);
            }
            or9.U(this.this$0, 3);
        }
    }
}
