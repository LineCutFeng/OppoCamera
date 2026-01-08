package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.SizeF;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotAnimPoseCalculator.kt */
/* loaded from: classes9.dex */
public final class xug {
    public static final wug b = new wug(1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f12278a;

    /* compiled from: PhotoSlotAnimPoseCalculator.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12279a;

        static {
            int[] iArr = new int[PanelStructure.values().length];
            try {
                iArr[PanelStructure.VERTICAL_SLIDE_UP_SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PanelStructure.VERTICAL_SLIDE_UP_DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PanelStructure.HORIZONTAL_SLIDE_SINGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12279a = iArr;
        }
    }

    /* compiled from: PhotoSlotAnimPoseCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $resRectF;
        final /* synthetic */ float $snapbackRectWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(RectF rectF, float f) {
            super(0);
            this.$resRectF = rectF;
            this.$snapbackRectWidth = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<calculateEnterDetailsPose> hasNaN size : resRectF=");
            sb.append(this.$resRectF);
            sb.append(", snapbackRectWidth=");
            return j61.a(sb, this.$snapbackRectWidth, ", check your input.");
        }
    }

    /* compiled from: PhotoSlotAnimPoseCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ SizeF $constraintAreaSize;
        final /* synthetic */ float $resRatio;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SizeF sizeF, float f) {
            super(0);
            this.$constraintAreaSize = sizeF;
            this.$resRatio = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<calculateEnterDetailsPose> hasNaN size : constraintAreaSize=");
            sb.append(this.$constraintAreaSize);
            sb.append(", resRatio=");
            return j61.a(sb, this.$resRatio, ", check your input.");
        }
    }

    /* compiled from: PhotoSlotAnimPoseCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ float $clipRatio;
        final /* synthetic */ SizeF $fitSizeInContainer;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SizeF sizeF, float f) {
            super(0);
            this.$fitSizeInContainer = sizeF;
            this.$clipRatio = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<calculateEnterDetailsPose> hasNaN size : fitSizeInContainer=");
            sb.append(this.$fitSizeInContainer);
            sb.append(", clipRatio=");
            return j61.a(sb, this.$clipRatio, ", check your input.");
        }
    }

    /* compiled from: PhotoSlotAnimPoseCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ float $clipRatio;
        final /* synthetic */ RectF $clippedResRectF;
        final /* synthetic */ SizeF $constraintAreaSize;
        final /* synthetic */ wug $it;
        final /* synthetic */ SizeF $panelSize;
        final /* synthetic */ com.oplus.gallery.photopager.d $photoSlot;
        final /* synthetic */ RectF $resRectF;
        final /* synthetic */ RectF $snapbackRectF;
        final /* synthetic */ RectF $targetRestRectF;
        final /* synthetic */ RectF $thumbnailDisplayRect;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(com.oplus.gallery.photopager.d dVar, RectF rectF, RectF rectF2, SizeF sizeF, SizeF sizeF2, RectF rectF3, float f, RectF rectF4, RectF rectF5, wug wug) {
            super(0);
            this.$photoSlot = dVar;
            this.$resRectF = rectF;
            this.$snapbackRectF = rectF2;
            this.$panelSize = sizeF;
            this.$constraintAreaSize = sizeF2;
            this.$thumbnailDisplayRect = rectF3;
            this.$clipRatio = f;
            this.$clippedResRectF = rectF4;
            this.$targetRestRectF = rectF5;
            this.$it = wug;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<calculateEnterDetailsPose> slot=" + this.$photoSlot.b + " resRectF=" + this.$resRectF + " snapbackRectF=" + this.$snapbackRectF + " panelSize=" + this.$panelSize + " constraintAreaSize=" + this.$constraintAreaSize + " thumbnailDisplayRect=" + this.$thumbnailDisplayRect + " clipRatio=" + this.$clipRatio + " clippedResRectF=" + this.$clippedResRectF + " targetRestRectF=" + this.$targetRestRectF + " pose=" + this.$it;
        }
    }

    /* compiled from: PhotoSlotAnimPoseCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ wug $it;
        final /* synthetic */ ay0 $resPose;
        final /* synthetic */ RectF $resRectF;
        final /* synthetic */ ay0 $snapbackPose;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(RectF rectF, ay0 ay0, ay0 ay02, wug wug) {
            super(0);
            this.$resRectF = rectF;
            this.$resPose = ay0;
            this.$snapbackPose = ay02;
            this.$it = wug;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<calculateExitDetailsPose> resRectF=" + this.$resRectF + " resPose=" + this.$resPose + " is the same with snapbackPose=" + this.$snapbackPose + " ,no need change, pose=" + this.$it;
        }
    }

    /* compiled from: PhotoSlotAnimPoseCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $resRectF;
        final /* synthetic */ RectF $snapbackRectF;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(RectF rectF, RectF rectF2) {
            super(0);
            this.$resRectF = rectF;
            this.$snapbackRectF = rectF2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<calculateExitDetailsPose> hasNaN size : resRectF=" + this.$resRectF + ", snapbackRectF=" + this.$snapbackRectF + ", check your input.";
        }
    }

    /* compiled from: PhotoSlotAnimPoseCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ wug $it;
        final /* synthetic */ com.oplus.gallery.photopager.d $photoSlot;
        final /* synthetic */ ay0 $resPose;
        final /* synthetic */ RectF $resRectF;
        final /* synthetic */ ay0 $snapbackPose;
        final /* synthetic */ RectF $snapbackRectF;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(com.oplus.gallery.photopager.d dVar, RectF rectF, ay0 ay0, ay0 ay02, RectF rectF2, wug wug) {
            super(0);
            this.$photoSlot = dVar;
            this.$resRectF = rectF;
            this.$resPose = ay0;
            this.$snapbackPose = ay02;
            this.$snapbackRectF = rectF2;
            this.$it = wug;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<calculateExitDetailsPose> slot=" + this.$photoSlot.b + " resRectF=" + this.$resRectF + " resPose=" + this.$resPose + " snapbackPose=" + this.$snapbackPose + " snapbackRectF=" + this.$snapbackRectF + " pose=" + this.$it;
        }
    }

    public xug(cla<PhotoFragment, PhotoViewModel> cla) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.f12278a = cla;
    }

    public static wug b(com.oplus.gallery.photopager.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "photoSlot");
        RectF n = dVar.e().n();
        hkh hkh = dVar.e().m.i;
        hkh hkh2 = dVar.e().m.h;
        RectF c2 = c(dVar);
        if (e3b.e(hkh, hkh2)) {
            float f2 = n.left;
            float f3 = n.top;
            wug wug = new wug(1.0f, 1.0f, f2, f3, f2, f3);
            kg8.c("PhotoSlotAnimPoseCalculator", 3, new f(n, hkh, hkh2, wug));
            return wug;
        }
        float width = n.width() / c2.width();
        if (Float.isNaN(width)) {
            kg8.s("PhotoSlotAnimPoseCalculator", 3, null, new g(n, c2), 4);
            return b;
        }
        wug wug2 = new wug(width, 1.0f, n.left, n.top, hkh2.c, hkh2.d);
        kg8.c("PhotoSlotAnimPoseCalculator", 3, new h(dVar, n, hkh, hkh2, c2, wug2));
        return wug2;
    }

    public static RectF c(com.oplus.gallery.photopager.d dVar) {
        com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a aVar;
        ky8 ky8 = dVar.e().m;
        if (!(ky8 instanceof ky8)) {
            ky8 = null;
        }
        if (ky8 == null || (aVar = ky8.n) == null) {
            return new RectF();
        }
        return new RectF(aVar.h(), aVar.j(), aVar.i(), aVar.g());
    }

    public final wug a(com.oplus.gallery.photopager.d dVar) {
        RectF rectF;
        Intrinsics.checkNotNullParameter(dVar, "photoSlot");
        RectF n = dVar.e().n();
        RectF c2 = c(dVar);
        float width = c2.width();
        float width2 = n.width() / width;
        boolean isNaN = Float.isNaN(width2);
        wug wug = b;
        if (isNaN) {
            kg8.s("PhotoSlotAnimPoseCalculator", 3, null, new b(n, width), 4);
            return wug;
        }
        Intrinsics.checkNotNullParameter(n, "<this>");
        float width3 = n.width() / n.height();
        SizeF h2 = xsk.h(dVar.e().d());
        if (xsk.b(h2) || Float.isNaN(width3)) {
            kg8.s("PhotoSlotAnimPoseCalculator", 3, null, new c(h2, width3), 4);
            return wug;
        }
        SizeF a2 = xsk.a(h2, width3);
        cla<PhotoFragment, PhotoViewModel> cla = this.f12278a;
        AppUiResponder.b k = cla.w1().k();
        PanelStructure b2 = zf5.b(k);
        Pair<Integer, Integer> a3 = zf5.a(k, b2);
        Pair pair = new Pair(new SizeF((float) a3.component1().intValue(), (float) a3.component2().intValue()), b2);
        SizeF sizeF = (SizeF) pair.component1();
        int i = a.f12279a[((PanelStructure) pair.component2()).ordinal()];
        if (i == 1 || i == 2) {
            rectF = new RectF(0.0f, 0.0f, h2.getWidth(), (h2.getHeight() - sizeF.getHeight()) + ((float) 3));
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        } else if (ResourceUtils.e(cla.P())) {
            rectF = new RectF(sizeF.getWidth() - ((float) 3), 0.0f, h2.getWidth(), h2.getHeight());
        } else {
            rectF = new RectF(0.0f, 0.0f, (h2.getWidth() - sizeF.getWidth()) + ((float) 3), h2.getHeight());
        }
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        float width4 = rectF.width() / rectF.height();
        if (xsk.b(a2) || Float.isNaN(width4) || Float.isNaN(width) || Float.isNaN(c2.height())) {
            kg8.s("PhotoSlotAnimPoseCalculator", 3, null, new d(a2, width4), 4);
            return wug;
        }
        float width5 = rectF.width() / xsk.a(new SizeF(width, c2.height()), width4).getWidth();
        RectF d2 = xzb.d(width4, n);
        float width6 = rectF.width() / d2.width();
        RectF g2 = xzb.g(d2, width6);
        RectF g3 = xzb.g(n, width6);
        g3.offset(rectF.left - g2.left, rectF.top - g2.top);
        wug wug2 = new wug(width2, width5, n.left, n.top, g3.left, g3.top);
        kg8.c("PhotoSlotAnimPoseCalculator", 3, new e(dVar, n, c2, sizeF, h2, rectF, width4, d2, g3, wug2));
        return wug2;
    }
}
