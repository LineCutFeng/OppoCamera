package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.animation.PathInterpolator;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.basebiz.transition.b;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.R$anim;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OplusCameraTransitionMaker.kt */
@SourceDebugExtension({"SMAP\nOplusCameraTransitionMaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OplusCameraTransitionMaker.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/transition/OplusCameraTransitionMaker\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,600:1\n13309#2,2:601\n*S KotlinDebug\n*F\n+ 1 OplusCameraTransitionMaker.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/transition/OplusCameraTransitionMaker\n*L\n374#1:601,2\n*E\n"})
/* loaded from: classes8.dex */
public final class rge implements r2h {
    public static final PathInterpolator d = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator e = new PathInterpolator(0.3f, 0.0f, 0.67f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final c[] f9470a = {new c(R$anim.picture3d_op_back_to_camera_normal, new PointF(0.14f, 0.915f)), new c(R$anim.picture3d_op_back_to_camera_rtl, new PointF(0.86f, 0.915f)), new c(R$anim.picture3d_op_back_to_camera_normal_90, new PointF(0.915f, 0.86f)), new c(R$anim.picture3d_op_back_to_camera_rtl_90, new PointF(0.915f, 0.14f)), new c(R$anim.picture3d_op_back_to_camera_normal_270, new PointF(0.085f, 0.14f)), new c(R$anim.picture3d_op_back_to_camera_rtl_270, new PointF(0.085f, 0.86f)), new c(R$anim.picture3d_op_back_to_camera_movie_mode, new PointF(0.105f, 0.112f)), new c(R$anim.picture3d_op_back_to_camera_movie_mode_90, new PointF(0.112f, 0.895f)), new c(R$anim.picture3d_op_back_to_camera_movie_mode_270, new PointF(0.888f, 0.105f)), new c(R$anim.picture3d_ops_back_to_camera_normal, new PointF(0.926f, 0.883f)), new c(R$anim.picture3d_ops_back_to_camera_normal_90, new PointF(0.883f, 0.074f)), new c(R$anim.picture3d_ops_back_to_camera_normal_270, new PointF(0.117f, 0.926f)), new c(R$anim.picture3d_ops_back_to_camera_rtl, new PointF(0.074f, 0.883f)), new c(R$anim.picture3d_ops_back_to_camera_rtl_90, new PointF(0.883f, 0.926f)), new c(R$anim.picture3d_ops_back_to_camera_rtl_270, new PointF(0.117f, 0.074f))};
    public final Lazy b = LazyKt.lazy(f.INSTANCE);
    public final c c = new c(R$anim.oplus_rounded_corners_anim_picture3d_op_back_to_camera_normal, new PointF(Float.NaN, Float.NaN));

    /* compiled from: OplusCameraTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final RectF f9471a;
        public final b b;

        public a(RectF rectF, b bVar) {
            Intrinsics.checkNotNullParameter(rectF, "rect");
            Intrinsics.checkNotNullParameter(bVar, "type");
            this.f9471a = rectF;
            this.b = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f9471a, aVar.f9471a) && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f9471a.hashCode() * 31);
        }

        public final String toString() {
            return "CameraSourceBounds(rect=" + this.f9471a + ", type=" + this.b + ')';
        }
    }

    /* compiled from: OplusCameraTransitionMaker.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class b extends Enum<b> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b UNDEFINED = new b("UNDEFINED", 0);
        public static final b PIVOT = new b("PIVOT", 1);
        public static final b BOUNDS = new b("BOUNDS", 2);

        private static final /* synthetic */ b[] $values() {
            return new b[]{UNDEFINED, PIVOT, BOUNDS};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* compiled from: OplusCameraTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final PointF f9472a;
        public final int b;

        public c(int i, PointF pointF) {
            Intrinsics.checkNotNullParameter(pointF, "sourcePoint");
            this.f9472a = pointF;
            this.b = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f9472a, cVar.f9472a) && this.b == cVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (this.f9472a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ExitAnimation(sourcePoint=");
            sb.append(this.f9472a);
            sb.append(", animationResId=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* compiled from: OplusCameraTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class d extends com.oplus.gallery.basebiz.transition.b {
        public final Function1<Integer, Integer> c;
        public final Function1<Integer, RectF> d;
        public final xx0<Color> e;
        public final xx0<Rect> f;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, long j, g gVar, h hVar) {
            super(null);
            xx0<Color> xx0;
            Intrinsics.checkNotNullParameter(gVar, "actualAnimationResId");
            Intrinsics.checkNotNullParameter(hVar, "actualSourceBounds");
            this.c = gVar;
            this.d = hVar;
            if (z) {
                Color valueOf = Color.valueOf(0);
                Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                Color valueOf2 = Color.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
                Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                xx0 = new xx0<>(j, 0, new Color[]{valueOf, valueOf2}, null, rge.e, null, null, 0.0f, 0.0f, 0, 1002);
            } else {
                Color valueOf3 = Color.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
                Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
                Color valueOf4 = Color.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
                Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
                xx0 = new xx0<>(j, 0, new Color[]{valueOf3, valueOf4}, null, null, null, null, 0.0f, 0.0f, 0, 1018);
            }
            this.e = xx0;
            this.f = new xx0<>(j, 0, new Rect[]{new Rect(), new Rect()}, null, rge.d, null, null, 0.0f, 0.0f, 0, 1002);
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Color> a() {
            return this.e;
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Rect> b() {
            return this.f;
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final b.a c(Context context, int i, Rect rect) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new b.a(i, this.c.invoke(Integer.valueOf(i)).intValue(), this.d.invoke(Integer.valueOf(i)));
        }
    }

    /* compiled from: OplusCameraTransitionMaker.kt */
    @SourceDebugExtension({"SMAP\nOplusCameraTransitionMaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OplusCameraTransitionMaker.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/transition/OplusCameraTransitionMaker$OPlusCameraExitTransitionParamsMaker\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,600:1\n26#2:601\n26#2:602\n29#3:603\n81#4:604\n1#5:605\n337#6:606\n*S KotlinDebug\n*F\n+ 1 OplusCameraTransitionMaker.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/transition/OplusCameraTransitionMaker$OPlusCameraExitTransitionParamsMaker\n*L\n458#1:601\n465#1:602\n473#1:603\n473#1:604\n479#1:606\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends com.oplus.gallery.basebiz.transition.b {
        public final boolean c;
        public final Function1<Integer, Integer> d;
        public final Function1<Integer, RectF> e;
        public final xx0<Color> f;
        public final xx0<Rect> g;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z, boolean z2, long j, float f, float f2, int i, i iVar, j jVar) {
            super(null);
            xx0<Color> xx0;
            xx0<Rect> xx02;
            Intrinsics.checkNotNullParameter(iVar, "actualAnimationResId");
            Intrinsics.checkNotNullParameter(jVar, "actualSourceBounds");
            this.c = z;
            this.d = iVar;
            this.e = jVar;
            if (z2) {
                Color valueOf = Color.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
                Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                Color valueOf2 = Color.valueOf(0);
                Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                xx0 = new xx0<>(300, 0, new Color[]{valueOf, valueOf2}, null, rge.e, null, null, 0.0f, 0.0f, 0, 1002);
            } else {
                Color valueOf3 = Color.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
                Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
                Color valueOf4 = Color.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
                Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
                xx0 = new xx0<>(300, 0, new Color[]{valueOf3, valueOf4}, null, new COUIEaseInterpolator(), null, null, 0.0f, 0.0f, 0, 1002);
            }
            this.f = xx0;
            if (z) {
                xx02 = new xx0<>(j, 0, new Rect[0], null, rge.d, null, null, f, f2, i, 106);
            } else {
                xx02 = new xx0<>(0, 0, new Rect[0], null, null, null, null, 0.0f, 0.0f, 0, 1019);
            }
            this.g = xx02;
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Color> a() {
            return this.f;
        }

        @Override // com.oplus.gallery.basebiz.transition.b
        public final xx0<Rect> b() {
            return this.g;
        }

        /* JADX INFO: finally extract failed */
        @Override // com.oplus.gallery.basebiz.transition.b
        public final b.a c(Context context, int i, Rect rect) {
            RectF rectF;
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Intrinsics.checkNotNullParameter(context, "context");
            int i2 = 0;
            if (!this.c) {
                return new b.a(i, 0, b.a.C0641a.a());
            }
            if (rect == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(aca.class);
                } else {
                    autoCloseable = null;
                }
                aca aca = (aca) autoCloseable;
                if (aca != null) {
                    try {
                        Rect W5 = aca.J0().W5(context);
                        AutoCloseableKt.closeFinally(aca, null);
                        rect = W5;
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th) {
                        }
                    }
                } else {
                    rect = null;
                }
            }
            if (rect == null) {
                i2 = this.d.invoke(Integer.valueOf(i)).intValue();
            }
            if (rect != null) {
                rectF = new RectF(rect);
            } else {
                rectF = this.e.invoke(Integer.valueOf(i));
            }
            return new b.a(i, i2, rectF);
        }
    }

    /* compiled from: OplusCameraTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<HashMap<Integer, Rect>> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<Integer, Rect> invoke() {
            return new HashMap<>();
        }
    }

    /* compiled from: OplusCameraTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<Integer, Integer> {
        final /* synthetic */ rge this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(rge rge) {
            super(1);
            this.this$0 = rge;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            rge rge = this.this$0;
            PathInterpolator pathInterpolator = rge.d;
            rge.getClass();
            return Integer.valueOf(R$anim.picture3d_camera_fade_in);
        }
    }

    /* compiled from: OplusCameraTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function1<Integer, RectF> {
        final /* synthetic */ a $cameraSourceBounds;
        final /* synthetic */ rge this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(a aVar, rge rge) {
            super(1);
            this.$cameraSourceBounds = aVar;
            this.this$0 = rge;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ RectF invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final RectF invoke(int i) {
            if (this.$cameraSourceBounds.f9471a == b.a.C0641a.a()) {
                return b.a.C0641a.a();
            }
            rge rge = this.this$0;
            PointF pointF = new PointF(this.$cameraSourceBounds.f9471a.centerX(), this.$cameraSourceBounds.f9471a.centerY());
            PathInterpolator pathInterpolator = rge.d;
            rge.getClass();
            PointF c = rge.c(i, pointF);
            float f = c.x;
            float f2 = c.y;
            return new RectF(f - 0.0f, f2 - 0.0f, f + 0.0f, f2 + 0.0f);
        }
    }

    /* compiled from: OplusCameraTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function1<Integer, Integer> {
        final /* synthetic */ a $cameraSourceBounds;
        final /* synthetic */ rge this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(a aVar, rge rge) {
            super(1);
            this.$cameraSourceBounds = aVar;
            this.this$0 = rge;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Integer invoke(int i) {
            int i2;
            int i3 = 0;
            if (this.$cameraSourceBounds.b != b.BOUNDS) {
                rge rge = this.this$0;
                PointF pointF = new PointF(this.$cameraSourceBounds.f9471a.centerX(), this.$cameraSourceBounds.f9471a.centerY());
                c[] cVarArr = rge.f9470a;
                int length = cVarArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        i2 = rge.c.b;
                        break;
                    }
                    c cVar = cVarArr[i4];
                    PointF c = rge.c(i, pointF);
                    cVar.getClass();
                    Intrinsics.checkNotNullParameter(c, "point");
                    float f = c.x;
                    PointF pointF2 = cVar.f9472a;
                    double d = (double) 2;
                    if (((float) Math.sqrt((double) (((float) Math.pow((double) (f - pointF2.x), d)) + ((float) Math.pow((double) (c.y - pointF2.y), d))))) < 0.01f) {
                        i2 = cVar.b;
                        break;
                    }
                    i4++;
                }
                i3 = i2;
            }
            return Integer.valueOf(i3);
        }
    }

    /* compiled from: OplusCameraTransitionMaker.kt */
    @SourceDebugExtension({"SMAP\nOplusCameraTransitionMaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OplusCameraTransitionMaker.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/transition/OplusCameraTransitionMaker$make$exitTransition$2\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,600:1\n337#2:601\n*S KotlinDebug\n*F\n+ 1 OplusCameraTransitionMaker.kt\ncom/oplus/gallery/photo_page/viewmodel/inputarguments/transition/OplusCameraTransitionMaker$make$exitTransition$2\n*L\n248#1:601\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function1<Integer, RectF> {
        final /* synthetic */ a $cameraSourceBounds;
        final /* synthetic */ rge this$0;

        /* compiled from: OplusCameraTransitionMaker.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f9473a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.UNDEFINED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.BOUNDS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.PIVOT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f9473a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(a aVar, rge rge) {
            super(1);
            this.$cameraSourceBounds = aVar;
            this.this$0 = rge;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ RectF invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final RectF invoke(int i) {
            int i2 = a.f9473a[this.$cameraSourceBounds.b.ordinal()];
            if (i2 == 1) {
                return b.a.C0641a.a();
            }
            if (i2 == 2) {
                rge rge = this.this$0;
                PathInterpolator pathInterpolator = rge.d;
                Rect rect = (Rect) ((HashMap) rge.b.getValue()).get(Integer.valueOf(i));
                if (rect != null) {
                    return new RectF(rect);
                }
                return this.$cameraSourceBounds.f9471a;
            } else if (i2 == 3) {
                rge rge2 = this.this$0;
                PointF pointF = new PointF(this.$cameraSourceBounds.f9471a.centerX(), this.$cameraSourceBounds.f9471a.centerY());
                PathInterpolator pathInterpolator2 = rge.d;
                rge2.getClass();
                PointF c = rge.c(i, pointF);
                float f = c.x;
                float f2 = c.y;
                return new RectF(f - 0.0f, f2 - 0.0f, f + 0.0f, f2 + 0.0f);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static PointF c(int i2, PointF pointF) {
        PointF pointF2;
        if (i2 == 1) {
            pointF2 = new PointF(pointF.y, 1.0f - pointF.x);
        } else if (i2 != 3) {
            return pointF;
        } else {
            pointF2 = new PointF(1.0f - pointF.y, pointF.x);
        }
        return pointF2;
    }

    @Override // com.oplus.aiunit.vision.r2h
    public final tum a(Intent intent, Bundle bundle) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        a aVar;
        long j2;
        a aVar2;
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (p7b.a(intent, "com.oplus.camera.inputtoken") != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z7 = bundle.getBoolean("key_force_finish_activity", false);
        boolean z8 = bundle.getBoolean("key_enter_photo_animate", false);
        if (z || !z8) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean b2 = p7b.b("isActivityTransparent", false, intent);
        if (b2 || bundle.getBoolean("close_camera_enter_anim", false)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z || !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        boolean z9 = !z;
        if (z || !z3) {
            z5 = false;
        } else {
            z5 = true;
        }
        long longExtra = intent.getLongExtra("ThumbnailBarExitAnimationDuration", 300);
        float d2 = (float) p7b.d(0, intent, "ThumbnailBarCornerX");
        float d3 = (float) p7b.d(0, intent, "ThumbnailBarCornerY");
        int d4 = p7b.d(0, intent, "ThumbnailInterruptAnimationDistance");
        float floatExtra = intent.getFloatExtra("animation_pivotX", Float.NaN);
        float floatExtra2 = intent.getFloatExtra("animation_pivotY", Float.NaN);
        Rect rect = (Rect) p7b.f(intent, "ThumbnailRectOrientation90");
        Lazy lazy = this.b;
        if (rect != null) {
            z6 = z7;
            ((HashMap) lazy.getValue()).put(3, rect);
        } else {
            z6 = z7;
        }
        Rect rect2 = (Rect) p7b.f(intent, "ThumbnailRectOrientation270");
        if (rect2 != null) {
            ((HashMap) lazy.getValue()).put(1, rect2);
        }
        Rect rect3 = (Rect) p7b.f(intent, "ThumbnailRect");
        if (rect3 != null) {
            ((HashMap) lazy.getValue()).put(0, rect3);
            aVar = new a(new RectF(rect3), b.BOUNDS);
        } else {
            if (Float.isNaN(floatExtra) || Float.isNaN(floatExtra2)) {
                aVar2 = new a(b.a.C0641a.a(), b.UNDEFINED);
            } else {
                aVar2 = new a(new RectF(floatExtra - 0.0f, floatExtra2 - 0.0f, floatExtra + 0.0f, floatExtra2 + 0.0f), b.PIVOT);
            }
            aVar = aVar2;
        }
        if (b2) {
            j2 = 0;
        } else {
            j2 = 300;
        }
        return new tum(aVar.f9471a, z2, z4, bundle.getString("position_controller"), z6, new d(z2, j2, new g(this), new h(aVar, this)), new e(z9, z5, longExtra, d2, d3, d4, new i(aVar, this), new j(aVar, this)), 2);
    }

    @Override // com.oplus.aiunit.vision.r2h
    public final boolean b(Intent intent, Bundle bundle, InvokeFrom invokeFrom) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(invokeFrom, "invokeFrom");
        return Intrinsics.areEqual(invokeFrom.b, "from_camera");
    }
}
