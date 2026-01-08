package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.content.Context;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.ogj;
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
public final class d implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14543a;
    public final Lazy b = LazyKt.lazy(new h(this));
    public final Lazy c = LazyKt.lazy(new s(this));
    public final Lazy d = LazyKt.lazy(new f(this));
    public final Lazy e = LazyKt.lazy(new q(this));
    public final Lazy f = LazyKt.lazy(new g(this));
    public final Lazy g = LazyKt.lazy(new r(this));
    public final Lazy h = LazyKt.lazy(new e(this));
    public final Lazy i = LazyKt.lazy(new p(this));
    public final Lazy j = LazyKt.lazy(new b(this));
    public final Lazy k = LazyKt.lazy(new k(this));
    public final Lazy l = LazyKt.lazy(new c(this));
    public final Lazy m = LazyKt.lazy(new l(this));
    public final Lazy n = LazyKt.lazy(new i(this));
    public final Lazy o = LazyKt.lazy(new j(this));
    public final Lazy p = LazyKt.lazy(new a(this));
    public final Lazy q = LazyKt.lazy(new C0866d(this));
    public final Lazy r = LazyKt.lazy(new o(this));
    public final Lazy s = LazyKt.lazy(new m(this));
    public final Lazy t = LazyKt.lazy(new n(this));
    public boolean u;

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_horizontal));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_gap_center_horizontal_image));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_gap_center_vertical));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.d$d  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0866d extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0866d(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_gap_normal_vertical));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_height_center));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_height_normal));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_width_center));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_width_normal));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_gap_center_bottom));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_gap_center_bottom_landscape));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_gap_center_horizontal_image));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_gap_center_top));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_bottom));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_bottom_landscape));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_top));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_item_height_center));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_item_height_normal));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_item_width_center));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<Float> {
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(d dVar) {
            super(0);
            this.this$0 = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f14543a.getResources().getDimension(R$dimen.photopage_thumbline_item_width_normal));
        }
    }

    public d(Context context) {
        Intrinsics.checkNotNullParameter(context, "cxt");
        Context applicationContext = context.getApplicationContext();
        this.f14543a = applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context");
        this.u = ogj.k(applicationContext);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float a(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        if (aVar.b.isThumbnail()) {
            return p();
        }
        return ((o() - p()) * aVar.c) + p();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float b(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        if (aVar.b.isThumbnail()) {
            return n();
        }
        return ((m() - n()) * aVar.c) + n();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float c(PhotoCoordinateLayoutInfoManager.a aVar) {
        float f2;
        Intrinsics.checkNotNullParameter(aVar, "state");
        if (aVar.b.isThumbnail()) {
            return l();
        }
        float l2 = l();
        if (this.u) {
            f2 = ((Number) this.l.getValue()).floatValue();
        } else {
            f2 = ((Number) this.m.getValue()).floatValue();
        }
        return ((f2 - l()) * aVar.c) + l2;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final ThumbLineLayoutManager.g d(PhotoItemViewData photoItemViewData, PhotoCoordinateLayoutInfoManager.PresentationType presentationType, boolean z) {
        Intrinsics.checkNotNullParameter(presentationType, "presentationType");
        if (presentationType.isPreview()) {
            Pools.SimplePool<ThumbLineLayoutManager.g> simplePool = ThumbLineLayoutManager.g.f;
            ThumbLineLayoutManager.g a2 = ThumbLineLayoutManager.g.a.a(null);
            a2.f14518a = o();
            a2.b = m();
            a2.c = l();
            j();
            float f2 = (float) 2;
            a2.d = i() - (k() / f2);
            a2.e = i() - (k() / f2);
            return a2;
        }
        Pools.SimplePool<ThumbLineLayoutManager.g> simplePool2 = ThumbLineLayoutManager.g.f;
        ThumbLineLayoutManager.g a3 = ThumbLineLayoutManager.g.a.a(null);
        a3.f14518a = p();
        a3.b = n();
        a3.c = l();
        j();
        float f3 = (float) 2;
        a3.d = k() / f3;
        a3.e = k() / f3;
        return a3;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float e(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        if (aVar.b.isThumbnail()) {
            return k() / ((float) 2);
        }
        PhotoCoordinateLayoutInfoManager.Placement placement = aVar.g;
        boolean isStart = placement.isStart();
        float f2 = aVar.c;
        if (isStart) {
            return i() * f2;
        }
        if (!placement.isEnd()) {
            return i() - (k() / ((float) 2));
        }
        float f3 = (float) 2;
        float k2 = k() / f3;
        return kw5.a(i() - (k() / f3), k2, f2, k2);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float f() {
        return i();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float g(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        if (aVar.b.isThumbnail()) {
            return k() / ((float) 2);
        }
        PhotoCoordinateLayoutInfoManager.Placement placement = aVar.g;
        boolean isEnd = placement.isEnd();
        float f2 = aVar.c;
        if (isEnd) {
            return i() * f2;
        }
        if (!placement.isStart()) {
            return i() - (k() / ((float) 2));
        }
        float f3 = (float) 2;
        float k2 = k() / f3;
        return kw5.a(i() - (k() / f3), k2, f2, k2);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float h(PhotoCoordinateLayoutInfoManager.a aVar) {
        float f2;
        Intrinsics.checkNotNullParameter(aVar, "state");
        if (aVar.b.isThumbnail()) {
            return j();
        }
        float j2 = j();
        if (this.u) {
            f2 = ((Number) this.l.getValue()).floatValue();
        } else {
            Context context = this.f14543a;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            if (ogj.h(context)) {
                f2 = ((Number) this.o.getValue()).floatValue();
            } else {
                f2 = ((Number) this.n.getValue()).floatValue();
            }
        }
        return ((f2 - j()) * aVar.c) + j2;
    }

    public final float i() {
        if (this.u) {
            return ((Number) this.j.getValue()).floatValue();
        }
        return ((Number) this.k.getValue()).floatValue();
    }

    public final float j() {
        if (this.u) {
            return ((Number) this.q.getValue()).floatValue();
        }
        Context context = this.f14543a;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (ogj.h(context)) {
            return ((Number) this.t.getValue()).floatValue();
        }
        return ((Number) this.s.getValue()).floatValue();
    }

    public final float k() {
        return ((Number) this.p.getValue()).floatValue();
    }

    public final float l() {
        if (this.u) {
            return ((Number) this.q.getValue()).floatValue();
        }
        return ((Number) this.r.getValue()).floatValue();
    }

    public final float m() {
        if (this.u) {
            return ((Number) this.h.getValue()).floatValue();
        }
        return ((Number) this.i.getValue()).floatValue();
    }

    public final float n() {
        if (this.u) {
            return ((Number) this.d.getValue()).floatValue();
        }
        return ((Number) this.e.getValue()).floatValue();
    }

    public final float o() {
        if (this.u) {
            return ((Number) this.f.getValue()).floatValue();
        }
        return ((Number) this.g.getValue()).floatValue();
    }

    public final float p() {
        if (this.u) {
            return ((Number) this.b.getValue()).floatValue();
        }
        return ((Number) this.c.getValue()).floatValue();
    }
}
