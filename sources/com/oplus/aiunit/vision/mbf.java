package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCastingPlaybackControl.kt */
/* loaded from: classes8.dex */
public final class mbf extends x2g {
    public final String t = "PhotoCastingPlaybackControl";

    /* compiled from: PhotoCastingPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Long $position;
        final /* synthetic */ mbf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mbf mbf, Long l) {
            super(0);
            this.this$0 = mbf;
            this.$position = l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recordPosition] current=" + this.this$0.f11945a + ", position=" + this.$position;
        }
    }

    /* compiled from: PhotoCastingPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $position;
        final /* synthetic */ AVController.SeekType $seekType;
        final /* synthetic */ mbf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, AVController.SeekType seekType, mbf mbf) {
            super(0);
            this.$position = j;
            this.$seekType = seekType;
            this.this$0 = mbf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[seekTo] position=" + this.$position + " seekType=" + this.$seekType + " isSeeking=" + this.this$0.k;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public mbf(com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel.a r9, com.oplus.aiunit.vision.urg r10, com.oplus.aiunit.vision.vrg r11, com.oplus.aiunit.vision.wrg r12) {
        /*
            r8 = this;
            com.oplus.gallery.standard_lib.codec.player.AVController$a$a r1 = com.oplus.gallery.standard_lib.codec.player.AVController.a.f15530a
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "audioControllerGetter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "playbackInfoChangedListener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "mediaSourceStateGetter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.oplus.aiunit.vision.lbf r4 = new com.oplus.aiunit.vision.lbf
            r4.<init>(r11)
            r6 = 0
            com.oplus.aiunit.vision.w2g r7 = com.oplus.aiunit.vision.w2g.INSTANCE
            r0 = r8
            r2 = r9
            r3 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r9 = "PhotoCastingPlaybackControl"
            r8.t = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mbf.<init>(com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$a, com.oplus.aiunit.vision.urg, com.oplus.aiunit.vision.vrg, com.oplus.aiunit.vision.wrg):void");
    }

    @Override // com.oplus.aiunit.vision.x2g, com.oplus.aiunit.vision.nia
    public final void a(long j, AVController.SeekType seekType) {
        kg8.i(this.t, new b(j, seekType, this), 2);
        if (this.k) {
            this.l = j;
            return;
        }
        AVController aVController = this.f11945a;
        if (seekType == null) {
            seekType = AVController.SeekType.NORMAL;
        }
        aVController.a(j, seekType);
    }

    @Override // com.oplus.aiunit.vision.x2g, com.oplus.aiunit.vision.nia
    public final void n(Long l) {
        kg8.i(this.t, new a(this, l), 2);
        this.n = l;
    }

    @Override // com.oplus.aiunit.vision.x2g, com.oplus.aiunit.vision.nia
    public final void p(boolean z, boolean z2) {
        kg8.e("PhotoCastingPlaybackControl", "notifyWindowFocusChanged, ignore window focus when casting.", null);
    }

    @Override // com.oplus.aiunit.vision.x2g
    public final String s() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.x2g
    public final void t() {
        long j;
        Long l = this.n;
        if (l != null) {
            j = l.longValue();
        } else {
            j = 0;
        }
        a(j, null);
        this.n = null;
    }
}
