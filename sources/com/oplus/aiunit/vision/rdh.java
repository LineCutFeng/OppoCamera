package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
@SourceDebugExtension({"SMAP\nPlaybackThumbLineSizeSpecCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackThumbLineSizeSpecCalculator.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/playback/PlaybackThumbLineSizeSpecCalculator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
/* loaded from: classes9.dex */
public final class rdh {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9385a;
    public boolean b;
    public final Lazy c = LazyKt.lazy(new k(this));
    public final Lazy d = LazyKt.lazy(new m(this));
    public final Lazy e = LazyKt.lazy(new j(this));
    public final Lazy f = LazyKt.lazy(new l(this));
    public final Lazy g = LazyKt.lazy(new g(this));
    public final Lazy h = LazyKt.lazy(new i(this));
    public final Lazy i = LazyKt.lazy(new f(this));
    public final Lazy j = LazyKt.lazy(new h(this));
    public final Lazy k = LazyKt.lazy(new c(this));
    public final Lazy l = LazyKt.lazy(new e(this));
    public final Lazy m = LazyKt.lazy(new b(this));
    public final Lazy n = LazyKt.lazy(new d(this));

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9386a;

        static {
            int[] iArr = new int[PhotoCoordinateLayoutInfoManager.PresentationType.values().length];
            try {
                iArr[PhotoCoordinateLayoutInfoManager.PresentationType.Thumbnail.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoCoordinateLayoutInfoManager.PresentationType.Preview.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhotoCoordinateLayoutInfoManager.PresentationType.Detail.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9386a = iArr;
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_playback_detail_height));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_playback_detail_slice_width));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_item_playback_detail_height));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_item_playback_detail_slice_width));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_playback_preview_slice_height));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_playback_preview_slice_width));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_item_playback_preview_slice_height));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_item_playback_preview_slice_width));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_playback_thumb_slice_height));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_ml_screen_item_playback_thumb_slice_width));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_item_playback_thumb_slice_height));
        }
    }

    /* compiled from: PlaybackThumbLineSizeSpecCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Float> {
        final /* synthetic */ rdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(rdh rdh) {
            super(0);
            this.this$0 = rdh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.this$0.f9385a.getResources().getDimension(R$dimen.photopage_thumbline_item_playback_thumb_slice_width));
        }
    }

    public rdh(Context context) {
        Intrinsics.checkNotNullParameter(context, "cxt");
        Context applicationContext = context.getApplicationContext();
        this.f9385a = applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context");
        this.b = ogj.k(applicationContext);
    }

    public final float a() {
        if (this.b) {
            return ((Number) this.m.getValue()).floatValue();
        }
        return ((Number) this.n.getValue()).floatValue();
    }

    public final int b(PhotoItemViewData photoItemViewData, PhotoCoordinateLayoutInfoManager.PresentationType presentationType, boolean z) {
        Intrinsics.checkNotNullParameter(presentationType, "type");
        int i2 = a.f9386a[presentationType.ordinal()];
        if (i2 == 1) {
            return 1;
        }
        if (i2 == 2) {
            return 2;
        }
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        } else if (photoItemViewData != null) {
            long coerceAtLeast = RangesKt.coerceAtLeast(ExtraMap.getLong$default(photoItemViewData.k, "videoDurationInSec", 0, 2, null), 1L);
            int i3 = this.f9385a.getResources().getConfiguration().orientation;
            return RangesKt.coerceIn((int) ((MathKt.a((double) coerceAtLeast) * 3.4d) + ((double) 2) + 0.5d), 3, 32);
        } else if (z) {
            return 32;
        } else {
            return 3;
        }
    }

    public final float c(PhotoCoordinateLayoutInfoManager.PresentationType presentationType) {
        Intrinsics.checkNotNullParameter(presentationType, "type");
        int i2 = a.f9386a[presentationType.ordinal()];
        if (i2 == 1) {
            return h();
        }
        if (i2 == 2) {
            return g();
        }
        if (i2 == 3) {
            return a();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final float d(PhotoCoordinateLayoutInfoManager.PresentationType presentationType) {
        Intrinsics.checkNotNullParameter(presentationType, "type");
        int i2 = a.f9386a[presentationType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                } else if (this.b) {
                    return ((Number) this.k.getValue()).floatValue();
                } else {
                    return ((Number) this.l.getValue()).floatValue();
                }
            } else if (this.b) {
                return ((Number) this.g.getValue()).floatValue();
            } else {
                return ((Number) this.h.getValue()).floatValue();
            }
        } else if (this.b) {
            return ((Number) this.c.getValue()).floatValue();
        } else {
            return ((Number) this.d.getValue()).floatValue();
        }
    }

    public final float e(PhotoCoordinateLayoutInfoManager.PresentationType presentationType) {
        Intrinsics.checkNotNullParameter(presentationType, "type");
        int i2 = a.f9386a[presentationType.ordinal()];
        if (i2 == 1) {
            return h();
        }
        if (i2 == 2) {
            return g();
        }
        if (i2 == 3) {
            return a();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final float f(PhotoItemViewData photoItemViewData, PhotoCoordinateLayoutInfoManager.PresentationType presentationType, boolean z) {
        Intrinsics.checkNotNullParameter(presentationType, "type");
        return d(presentationType) * ((float) b(photoItemViewData, presentationType, z));
    }

    public final float g() {
        if (this.b) {
            return ((Number) this.i.getValue()).floatValue();
        }
        return ((Number) this.j.getValue()).floatValue();
    }

    public final float h() {
        if (this.b) {
            return ((Number) this.e.getValue()).floatValue();
        }
        return ((Number) this.f.getValue()).floatValue();
    }
}
