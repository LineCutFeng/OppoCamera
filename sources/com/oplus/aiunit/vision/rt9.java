package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: HdrTransitionScene.kt */
/* loaded from: classes10.dex */
public final class rt9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $animated;
    final /* synthetic */ ot9 this$0;

    /* compiled from: HdrTransitionScene.kt */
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
            StringBuilder sb = new StringBuilder("[enableHdrEffect] setEdrFlag animated:");
            sb.append(this.$animated);
            sb.append(" return ");
            return lg2.c(sb, this.$it, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[enableHdrEffect] brightenSession is null.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rt9(ot9 ot9, boolean z) {
        super(0);
        this.this$0 = ot9;
        this.$animated = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        EdrFlags edrFlags;
        IBrightenSession iBrightenSession = this.this$0.j;
        if (iBrightenSession == null) {
            kg8.H("HdrTransitionScene", 3, b.INSTANCE);
            return;
        }
        if (this.$animated) {
            edrFlags = EdrFlags.ENABLE_HDR_IMAGE_ANIMATED;
        } else {
            edrFlags = EdrFlags.ENABLE_HDR_IMAGE;
        }
        iBrightenSession.K2(edrFlags);
        kg8.c("HdrTransitionScene", 3, new a(this.$animated, true));
    }
}
