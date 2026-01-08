package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.content.Context;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.rdh;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCoordinateLayoutInfoManager.kt */
/* loaded from: classes9.dex */
public final class t implements c {

    /* renamed from: a  reason: collision with root package name */
    public final rdh f14554a;
    public final Context b;
    public final Lazy c = LazyKt.lazy(new c(this));
    public final Lazy d = LazyKt.lazy(new k(this));
    public final Lazy e = LazyKt.lazy(new d(this));
    public final Lazy f = LazyKt.lazy(new l(this));
    public final Lazy g = LazyKt.lazy(new i(this));
    public final Lazy h = LazyKt.lazy(new j(this));
    public final Lazy i = LazyKt.lazy(new b(this));
    public final Lazy j = LazyKt.lazy(new h(this));
    public final Lazy k = LazyKt.lazy(new f(this));
    public final Lazy l = LazyKt.lazy(new g(this));
    public final Lazy m = LazyKt.lazy(new a(this));
    public final Lazy n = LazyKt.lazy(new e(this));
    public final Lazy o = LazyKt.lazy(new o(this));
    public final Lazy p = LazyKt.lazy(new m(this));
    public final Lazy q = LazyKt.lazy(new n(this));
    public boolean r;

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_horizontal));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_playback_detail_gap_center_vertical));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_gap_center_horizontal_video));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_gap_center_vertical));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_gap_normal_vertical));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_item_playback_detail_gap_center_bottom));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_item_playback_detail_gap_center_bottom_landscape));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_item_playback_detail_gap_center_top));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_gap_center_bottom));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_gap_center_bottom_landscape));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_gap_center_horizontal_video));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_gap_center_top));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_bottom));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_bottom_landscape));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<Float> {
        final /* synthetic */ t this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(t tVar) {
            super(0);
            this.this$0 = tVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.b.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_top));
        }
    }

    public t(Context context, rdh rdh) {
        Intrinsics.checkNotNullParameter(context, "cxt");
        Intrinsics.checkNotNullParameter(rdh, "playbackSizeSpecCalculator");
        this.f14554a = rdh;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context");
        this.r = ogj.k(applicationContext);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float a(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType = aVar.b;
        boolean isDetail = presentationType.isDetail();
        rdh rdh = this.f14554a;
        PhotoItemViewData photoItemViewData = aVar.f14484a;
        if (isDetail) {
            return rdh.f(photoItemViewData, presentationType, false);
        }
        if (presentationType.isThumbnail()) {
            return rdh.f(photoItemViewData, presentationType, false);
        }
        float f2 = rdh.f(photoItemViewData, PhotoCoordinateLayoutInfoManager.PresentationType.Thumbnail, false);
        return ((rdh.f(photoItemViewData, PhotoCoordinateLayoutInfoManager.PresentationType.Preview, false) - f2) * aVar.c) + f2;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float b(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType = aVar.b;
        boolean isThumbnail = presentationType.isThumbnail();
        rdh rdh = this.f14554a;
        if (isThumbnail || presentationType.isDetail()) {
            return rdh.e(presentationType);
        }
        float e2 = rdh.e(PhotoCoordinateLayoutInfoManager.PresentationType.Thumbnail);
        return ((rdh.e(PhotoCoordinateLayoutInfoManager.PresentationType.Preview) - e2) * aVar.c) + e2;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float c(PhotoCoordinateLayoutInfoManager.a aVar) {
        float f2;
        Intrinsics.checkNotNullParameter(aVar, "state");
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType = aVar.b;
        if (presentationType.isThumbnail()) {
            return m();
        }
        if (!presentationType.isDetail()) {
            float m2 = m();
            if (this.r) {
                f2 = ((Number) this.e.getValue()).floatValue();
            } else {
                f2 = ((Number) this.f.getValue()).floatValue();
            }
            return ((f2 - m()) * aVar.c) + m2;
        } else if (this.r) {
            return ((Number) this.i.getValue()).floatValue();
        } else {
            return ((Number) this.j.getValue()).floatValue();
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final ThumbLineLayoutManager.g d(PhotoItemViewData photoItemViewData, PhotoCoordinateLayoutInfoManager.PresentationType presentationType, boolean z) {
        float f2;
        Intrinsics.checkNotNullParameter(presentationType, "presentationType");
        boolean isPreview = presentationType.isPreview();
        rdh rdh = this.f14554a;
        if (isPreview) {
            Pools.SimplePool<ThumbLineLayoutManager.g> simplePool = ThumbLineLayoutManager.g.f;
            ThumbLineLayoutManager.g a2 = ThumbLineLayoutManager.g.a.a(null);
            a2.f14518a = rdh.f(photoItemViewData, presentationType, z);
            a2.b = rdh.e(presentationType);
            a2.c = m();
            k();
            float f3 = (float) 2;
            a2.d = j() - (l() / f3);
            a2.e = j() - (l() / f3);
            return a2;
        } else if (presentationType.isDetail()) {
            Pools.SimplePool<ThumbLineLayoutManager.g> simplePool2 = ThumbLineLayoutManager.g.f;
            ThumbLineLayoutManager.g a3 = ThumbLineLayoutManager.g.a.a(null);
            a3.f14518a = rdh.f(photoItemViewData, presentationType, z);
            a3.b = rdh.e(presentationType);
            if (this.r) {
                f2 = ((Number) this.i.getValue()).floatValue();
            } else {
                f2 = ((Number) this.j.getValue()).floatValue();
            }
            a3.c = f2;
            i();
            float f4 = (float) 2;
            a3.d = j() - (l() / f4);
            a3.e = j() - (l() / f4);
            return a3;
        } else {
            Pools.SimplePool<ThumbLineLayoutManager.g> simplePool3 = ThumbLineLayoutManager.g.f;
            ThumbLineLayoutManager.g a4 = ThumbLineLayoutManager.g.a.a(null);
            a4.f14518a = rdh.f(photoItemViewData, presentationType, z);
            a4.b = rdh.e(presentationType);
            a4.c = m();
            k();
            float f5 = (float) 2;
            a4.d = l() / f5;
            a4.e = l() / f5;
            return a4;
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float e(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        if (aVar.b.isThumbnail()) {
            return l() / ((float) 2);
        }
        PhotoCoordinateLayoutInfoManager.Placement placement = aVar.g;
        boolean isStart = placement.isStart();
        float f2 = aVar.c;
        if (isStart) {
            return j() * f2;
        }
        if (!placement.isEnd()) {
            return j() - (l() / ((float) 2));
        }
        float f3 = (float) 2;
        float l2 = l() / f3;
        return kw5.a(j() - (l() / f3), l2, f2, l2);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float f() {
        return j();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float g(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        if (aVar.b.isThumbnail()) {
            return l() / ((float) 2);
        }
        PhotoCoordinateLayoutInfoManager.Placement placement = aVar.g;
        boolean isEnd = placement.isEnd();
        float f2 = aVar.c;
        if (isEnd) {
            return j() * f2;
        }
        if (!placement.isStart()) {
            return j() - (l() / ((float) 2));
        }
        float f3 = (float) 2;
        float l2 = l() / f3;
        return kw5.a(j() - (l() / f3), l2, f2, l2);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float h(PhotoCoordinateLayoutInfoManager.a aVar) {
        float f2;
        Intrinsics.checkNotNullParameter(aVar, "state");
        PhotoCoordinateLayoutInfoManager.PresentationType presentationType = aVar.b;
        if (presentationType.isThumbnail()) {
            return k();
        }
        if (presentationType.isDetail()) {
            return i();
        }
        float k2 = k();
        if (this.r) {
            f2 = ((Number) this.e.getValue()).floatValue();
        } else {
            Context context = this.b;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            if (ogj.h(context)) {
                f2 = ((Number) this.h.getValue()).floatValue();
            } else {
                f2 = ((Number) this.g.getValue()).floatValue();
            }
        }
        return ((f2 - k()) * aVar.c) + k2;
    }

    public final float i() {
        if (this.r) {
            return ((Number) this.i.getValue()).floatValue();
        }
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (ogj.h(context)) {
            return ((Number) this.l.getValue()).floatValue();
        }
        return ((Number) this.k.getValue()).floatValue();
    }

    public final float j() {
        if (this.r) {
            return ((Number) this.c.getValue()).floatValue();
        }
        return ((Number) this.d.getValue()).floatValue();
    }

    public final float k() {
        if (this.r) {
            return ((Number) this.n.getValue()).floatValue();
        }
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (ogj.h(context)) {
            return ((Number) this.q.getValue()).floatValue();
        }
        return ((Number) this.p.getValue()).floatValue();
    }

    public final float l() {
        return ((Number) this.m.getValue()).floatValue();
    }

    public final float m() {
        if (this.r) {
            return ((Number) this.n.getValue()).floatValue();
        }
        return ((Number) this.o.getValue()).floatValue();
    }
}
