package com.oplus.gallery.photo_page.ui.section.brighten;

import android.graphics.Bitmap;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.px6;
import com.oplus.aiunit.vision.v9c;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class f extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $tag;
    final /* synthetic */ boolean $withMaskAnimation;
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $tag;
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            super(0);
            this.$tag = str;
            this.this$0 = photoBrightenSectionCompatLHDR;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateHdrImageContent] from=" + this.$tag + " hdrContentHolder=" + this.this$0.k + ". hdrImageSession=" + this.this$0.g;
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $animDuration;
        final /* synthetic */ PhotoBrightenSectionCompatLHDR.b $dstHdrContent;
        final /* synthetic */ PhotoBrightenSectionCompatLHDR.b $srcHdrContent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, PhotoBrightenSectionCompatLHDR.b bVar, PhotoBrightenSectionCompatLHDR.b bVar2) {
            super(0);
            this.$animDuration = j;
            this.$srcHdrContent = bVar;
            this.$dstHdrContent = bVar2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateHdrImageContent], will setMaskImageWithAnimation animated duration:" + this.$animDuration + ", srcHdrContent:" + this.$srcHdrContent + ", dstHdrContent:" + this.$dstHdrContent;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, boolean z, String str) {
        super(0);
        this.this$0 = photoBrightenSectionCompatLHDR;
        this.$withMaskAnimation = z;
        this.$tag = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        boolean z;
        kg8.x("PhotoBrightenSectionCompatLHDR", 3, new a(this.$tag, this.this$0));
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.this$0;
        PhotoBrightenSectionCompatLHDR.b bVar = photoBrightenSectionCompatLHDR.l;
        PhotoBrightenSectionCompatLHDR.b bVar2 = photoBrightenSectionCompatLHDR.k;
        if (bVar2 == null) {
            kg8.l("PhotoBrightenSectionCompatLHDR", 3, if3.a("[updateHdrImageContent] from=", this.$tag, " hdrContentHolder is null, do nothing."), null);
            return;
        }
        IBrightenSession iBrightenSession = photoBrightenSectionCompatLHDR.g;
        if (iBrightenSession == null) {
            kg8.l("PhotoBrightenSectionCompatLHDR", 3, if3.a("[updateHdrImageContent] from=", this.$tag, " hdrImageSession is null, do nothing."), null);
            return;
        }
        iBrightenSession.K2(EdrFlags.ENABLE_HDR_IMAGE_ANIMATED);
        boolean z2 = this.$withMaskAnimation;
        Bitmap bitmap = bVar2.b;
        if (!z2 || bVar == null) {
            z = IBrightenSession.a.b(iBrightenSession, bitmap, px6.a.f8727a, 1);
        } else {
            COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
            kg8.c("PhotoBrightenSectionCompatLHDR", 3, new b(800, bVar, bVar2));
            z = iBrightenSession.s1(iBrightenSession.E0(), new v9c(bVar.b, bitmap, cOUIOutEaseInterpolator), px6.c.f8729a);
        }
        if (!z) {
            kg8.G(3, "PhotoBrightenSectionCompatLHDR", "[updateHdrImageContent] from=" + this.$tag + " Enter Session set grayImage failed.");
        } else if (!IBrightenSession.a.c(iBrightenSession, bVar2.c, px6.a.f8727a, 1)) {
            kg8.G(3, "PhotoBrightenSectionCompatLHDR", "[updateHdrImageContent] from=" + this.$tag + " Enter Session Set metaData failed.");
        } else {
            this.this$0.u0();
            this.this$0.k = null;
            kg8.b("PhotoBrightenSectionCompatLHDR", 5, "[updateHdrImageContent] from=" + this.$tag + " start animation. clear hdrContentHolder success!");
        }
    }
}
