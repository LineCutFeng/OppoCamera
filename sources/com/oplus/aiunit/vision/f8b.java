package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.util.Size;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.business_lib.api.IMainDM;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: InternalPageTransitionMaker.kt */
@SourceDebugExtension({"SMAP\nInternalPageTransitionMaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalPageTransitionMaker.kt\ncom/oplus/gallery/business_lib/transition/InternalPageTransitionMaker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,349:1\n1#2:350\n28#3:351\n*S KotlinDebug\n*F\n+ 1 InternalPageTransitionMaker.kt\ncom/oplus/gallery/business_lib/transition/InternalPageTransitionMaker\n*L\n99#1:351\n*E\n"})
/* loaded from: classes8.dex */
public final class f8b implements r2h {
    public static final COUIMoveEaseInterpolator d = new COUIMoveEaseInterpolator();
    public static final float[] e = {-1.398f, 41.388f, -237.747f, 840.233f, -2010.859f, 3245.998f, -3446.339f, 2294.411f, -865.54f, 140.822f};
    public static final float[] f = {0.298f, 16.093f, -38.414f, -91.937f, 725.368f, -1923.402f, 2826.048f, -2424.209f, 1136.005f, -224.856f};

    /* renamed from: a  reason: collision with root package name */
    public final Context f4035a;
    public final int b;
    public final int c;

    /* compiled from: InternalPageTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class a extends com.oplus.gallery.basebiz.transition.b {
        public final Lazy c;
        public final xx0<Color> d;
        public final xx0<Rect> e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, Rect rect, Size size, BitmapDrawable bitmapDrawable, @ColorInt int i, @ColorInt int i2) {
            super(null);
            long j;
            xx0<Color> xx0;
            Intrinsics.checkNotNullParameter(rect, "sourceBounds");
            Intrinsics.checkNotNullParameter(size, "itemSize");
            Lazy lazy = LazyKt.lazy(e8b.INSTANCE);
            this.c = lazy;
            long j2 = 250;
            if (((Boolean) lazy.getValue()).booleanValue()) {
                j = 250;
            } else {
                j = 288;
            }
            j2 = !((Boolean) lazy.getValue()).booleanValue() ? 300 : j2;
            if (z) {
                Color valueOf = Color.valueOf(0);
                Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                Color valueOf2 = Color.valueOf(i2);
                Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                xx0 = new xx0<>(j2, 0, new Color[]{valueOf, valueOf2}, null, f8b.d, null, null, 0.0f, 0.0f, 0, 1002);
            } else {
                Color valueOf3 = Color.valueOf(i);
                Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
                Color valueOf4 = Color.valueOf(i2);
                Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
                xx0 = new xx0<>(j2, 0, new Color[]{valueOf3, valueOf4}, null, f8b.d, null, null, 0.0f, 0.0f, 0, 1002);
            }
            this.d = xx0;
            this.e = new xx0<>(j, 0, new Rect[]{rect, new Rect()}, null, new ghh(f8b.e), size, bitmapDrawable, 0.0f, 0.0f, 0, 906);
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Color> a() {
            return this.d;
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Rect> b() {
            return this.e;
        }
    }

    /* compiled from: InternalPageTransitionMaker.kt */
    @SourceDebugExtension({"SMAP\nInternalPageTransitionMaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalPageTransitionMaker.kt\ncom/oplus/gallery/business_lib/transition/InternalPageTransitionMaker$InternalPageExitTransitionParamsMaker\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,349:1\n26#2:350\n1#3:351\n*S KotlinDebug\n*F\n+ 1 InternalPageTransitionMaker.kt\ncom/oplus/gallery/business_lib/transition/InternalPageTransitionMaker$InternalPageExitTransitionParamsMaker\n*L\n278#1:350\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends com.oplus.gallery.basebiz.transition.b {
        public final String c;
        public final String d;
        public final Lazy e;
        public final xx0<Color> f;
        public int g;
        public int h;
        public fue i;
        public int j;
        public xx0<Rect> k;

        /* compiled from: InternalPageTransitionMaker.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(bq4.e("is_product_light", false, 6));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, String str, String str2) {
            super(null);
            long j;
            xx0<Color> xx0;
            int i;
            Intrinsics.checkNotNullParameter(str, "parentThumbPositionGetterKey");
            this.c = str;
            this.d = str2;
            Lazy lazy = LazyKt.lazy(a.INSTANCE);
            this.e = lazy;
            if (((Boolean) lazy.getValue()).booleanValue()) {
                j = 250;
            } else {
                j = 300;
            }
            if (z) {
                Color valueOf = Color.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
                Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                Color valueOf2 = Color.valueOf(0);
                Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                i = 0;
                xx0 = new xx0<>(j, 0, new Color[]{valueOf, valueOf2}, null, f8b.d, null, null, 0.0f, 0.0f, 0, 1002);
            } else {
                Color valueOf3 = Color.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
                Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
                Color valueOf4 = Color.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
                Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
                i = 0;
                xx0 = new xx0<>(j, 0, new Color[]{valueOf3, valueOf4}, null, f8b.d, null, null, 0.0f, 0.0f, 0, 1002);
            }
            this.f = xx0;
            this.g = -1;
            this.h = -1;
            this.j = -1;
            this.k = new xx0<>(0, 0, new Rect[i], null, null, null, null, 0.0f, 0.0f, 0, 1019);
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Color> a() {
            return this.f;
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Rect> b() {
            boolean z;
            boolean z2;
            int i;
            if (this.h != this.j) {
                z = true;
            } else {
                z = false;
            }
            IMainDM e = e01.e();
            fue fue = this.i;
            String str = this.c;
            Integer valueOf = Integer.valueOf(e.d(fue, str));
            if (valueOf.intValue() != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                valueOf = null;
            }
            if (valueOf != null) {
                i = valueOf.intValue();
            } else {
                i = this.h;
            }
            if (z || i != this.h) {
                Rect c = e01.e().c(i, str, true);
                this.j = this.h;
                Rect[] rectArr = new Rect[2];
                rectArr[0] = new Rect();
                if (c == null) {
                    c = new Rect();
                }
                rectArr[1] = c;
                this.k = new xx0<>(210, 0, rectArr, Integer.valueOf(i), new ghh(f8b.f), null, null, 0.0f, 0.0f, 0, 994);
            }
            return this.k;
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final void d(int i, String str, boolean z) {
            if (!(z || this.h == -1 || this.g == i)) {
                this.g = i;
                e01.e().f(i, this.d);
            }
            this.h = i;
            this.i = fue.b(str);
        }
    }

    /* compiled from: InternalPageTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ BitmapDrawable $enterThumbnail;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BitmapDrawable bitmapDrawable) {
            super(0);
            this.$enterThumbnail = bitmapDrawable;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[make] enterThumbnail=" + this.$enterThumbnail;
        }
    }

    /* compiled from: InternalPageTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[make] get enterThumbnail onFailure=" + this.$it;
        }
    }

    public f8b(Context context, @ColorInt int i, @ColorInt int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4035a = context;
        this.b = i;
        this.c = i2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f0  */
    @Override // com.oplus.aiunit.vision.r2h
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.tum a(android.content.Intent r12, android.os.Bundle r13) {
        /*
        // Method dump skipped, instructions count: 281
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f8b.a(android.content.Intent, android.os.Bundle):com.oplus.aiunit.vision.tum");
    }

    @Override // com.oplus.aiunit.vision.r2h
    public final boolean b(Intent intent, Bundle bundle, InvokeFrom invokeFrom) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(invokeFrom, "invokeFrom");
        return bundle.containsKey("open-animation-rect");
    }
}
