package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: DualImageHdrMode.kt */
/* loaded from: classes10.dex */
public final class iy5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $animated;
    final /* synthetic */ ey5 this$0;

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $animated;
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2) {
            super(0);
            this.$animated = z;
            this.$it = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[disableHdrEffect] setEdrFlag animated ");
            sb.append(this.$animated);
            sb.append(" return ");
            return lg2.c(sb, this.$it, FilenameUtils.EXTENSION_SEPARATOR);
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
            return "[disableHdrEffect] brightenSession is null.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iy5(ey5 ey5, boolean z) {
        super(0);
        this.this$0 = ey5;
        this.$animated = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ey5 ey5 = this.this$0;
        IBrightenSession iBrightenSession = ey5.g;
        if (iBrightenSession == null) {
            kg8.H("DualImageHdrMode", 3, b.INSTANCE);
        } else if (ey5.i) {
            iBrightenSession.K2(this.$animated ? EdrFlags.DISABLE_HDR_IMAGE_ANIMATED : EdrFlags.DISABLE_HDR_IMAGE);
            kg8.c("DualImageHdrMode", 3, new a(this.$animated, true));
            ey5 ey52 = this.this$0;
            ey52.i = false;
            ey52.d.b();
        }
    }
}
