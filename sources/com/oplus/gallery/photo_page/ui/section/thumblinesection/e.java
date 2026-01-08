package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.content.Context;
import androidx.core.util.Pools;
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
public final class e implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14544a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_bottom));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_horizontal));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.photopage_thumbline_gap_normal_top));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.photopage_thumbline_item_height_normal));
        }
    }

    /* compiled from: PhotoCoordinateLayoutInfoManager.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.e$e  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0867e extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0867e(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$context.getResources().getDimension(R$dimen.photopage_thumbline_item_width_normal));
        }
    }

    public e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14544a = LazyKt.lazy(new C0867e(context));
        this.b = LazyKt.lazy(new d(context));
        this.c = LazyKt.lazy(new b(context));
        this.d = LazyKt.lazy(new c(context));
        this.e = LazyKt.lazy(new a(context));
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float a(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        return ((Number) this.f14544a.getValue()).floatValue();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float b(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        return ((Number) this.b.getValue()).floatValue();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float c(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        return ((Number) this.d.getValue()).floatValue();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final ThumbLineLayoutManager.g d(PhotoItemViewData photoItemViewData, PhotoCoordinateLayoutInfoManager.PresentationType presentationType, boolean z) {
        Intrinsics.checkNotNullParameter(presentationType, "presentationType");
        Pools.SimplePool<ThumbLineLayoutManager.g> simplePool = ThumbLineLayoutManager.g.f;
        ThumbLineLayoutManager.g a2 = ThumbLineLayoutManager.g.a.a(null);
        a2.f14518a = ((Number) this.f14544a.getValue()).floatValue();
        a2.b = ((Number) this.b.getValue()).floatValue();
        a2.c = ((Number) this.d.getValue()).floatValue();
        ((Number) this.e.getValue()).floatValue();
        float f = (float) 2;
        a2.d = i() / f;
        a2.e = i() / f;
        return a2;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float e(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        return i() / ((float) 2);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float f() {
        return i();
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float g(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        return i() / ((float) 2);
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.c
    public final float h(PhotoCoordinateLayoutInfoManager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "state");
        return ((Number) this.e.getValue()).floatValue();
    }

    public final float i() {
        return ((Number) this.c.getValue()).floatValue();
    }
}
