package com.oplus.gallery.photo_page.ui.section.brighten;

import android.view.View;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.aiunit.vision.i9f;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tgc;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photo_page.ui.section.brighten.c;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR.b $dstHdrContent;
    final /* synthetic */ IBrightenSession $hdrSession;
    final /* synthetic */ i9f.b $loadingStatus;
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $delayTime;
        final /* synthetic */ PhotoBrightenSectionCompatLHDR.b $dstHdrContent;
        final /* synthetic */ boolean $withMaskAnimation;
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, long j, PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, PhotoBrightenSectionCompatLHDR.b bVar) {
            super(0);
            this.$withMaskAnimation = z;
            this.$delayTime = j;
            this.this$0 = photoBrightenSectionCompatLHDR;
            this.$dstHdrContent = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[startHdrImageAnimationIfNeed] withAnim=");
            sb.append(this.$withMaskAnimation);
            sb.append(", delay=");
            sb.append(this.$delayTime);
            sb.append(", src=");
            PhotoBrightenSectionCompatLHDR.b bVar = this.this$0.l;
            sb.append(bVar != null ? Integer.valueOf(bVar.f14327a) : null);
            sb.append(", dst=");
            sb.append(this.$dstHdrContent.f14327a);
            sb.append(", fromCamera=");
            sb.append(this.this$0.m0());
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(IBrightenSession iBrightenSession, PhotoBrightenSectionCompatLHDR.b bVar, PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, i9f.b bVar2) {
        super(0);
        this.$hdrSession = iBrightenSession;
        this.$dstHdrContent = bVar;
        this.this$0 = photoBrightenSectionCompatLHDR;
        this.$loadingStatus = bVar2;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, boolean z) {
        int i;
        Integer h0;
        Intrinsics.checkNotNullParameter(photoBrightenSectionCompatLHDR, "this$0");
        COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
        d g0 = photoBrightenSectionCompatLHDR.g0();
        if (g0 == null || (h0 = photoBrightenSectionCompatLHDR.h0(g0)) == null) {
            i = 0;
        } else {
            i = h0.intValue();
        }
        photoBrightenSectionCompatLHDR.n = i;
        photoBrightenSectionCompatLHDR.m = true;
        qi8.b("PhotoBrightenSectionCompatLHDR-updateHdrImageContent", new f(photoBrightenSectionCompatLHDR, z, "startHdrImageAnimationIfNeed"));
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!this.$hdrSession.a5(this.$dstHdrContent.c)) {
            kg8.l("PhotoBrightenSectionCompatLHDR", 3, "[startHdrImageAnimationIfNeed] Do not display local hdr effect picture!", null);
            return;
        }
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.this$0;
        boolean z = photoBrightenSectionCompatLHDR.l != null && photoBrightenSectionCompatLHDR.m0();
        long j = 0;
        if (!z) {
            j = ((Number) tgc.f(Long.valueOf(300 - (System.currentTimeMillis() - this.$loadingStatus.b)), 0L, 300L)).longValue();
        }
        kg8.c("PhotoBrightenSectionCompatLHDR", 3, new a(z, j, this.this$0, this.$dstHdrContent));
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR2 = this.this$0;
        View view = photoBrightenSectionCompatLHDR2.d;
        if (view != null) {
            view.postDelayed(new Runnable(z) { // from class: com.oplus.aiunit.vision.u8f
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c.a(PhotoBrightenSectionCompatLHDR.this, this.b);
                }
            }, j);
        }
    }
}
