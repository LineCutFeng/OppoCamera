package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.vx6;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EdrEffectUtils.kt */
/* loaded from: classes9.dex */
public final class rx6 {

    /* compiled from: EdrEffectUtils.kt */
    @SourceDebugExtension({"SMAP\nEdrEffectUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdrEffectUtils.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/EdrEffectUtils$setEdrFlags$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,255:1\n31#2,6:256\n*S KotlinDebug\n*F\n+ 1 EdrEffectUtils.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/EdrEffectUtils$setEdrFlags$1\n*L\n55#1:256,6\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ px6 $edrApplyMode;
        final /* synthetic */ int $edrFlags;
        final /* synthetic */ Ref.BooleanRef $result;
        final /* synthetic */ SurfaceControl $surfaceControl;
        final /* synthetic */ SurfaceControl.Transaction $transaction;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.BooleanRef booleanRef, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int i, px6 px6) {
            super(0);
            this.$result = booleanRef;
            this.$surfaceControl = surfaceControl;
            this.$transaction = transaction;
            this.$edrFlags = i;
            this.$edrApplyMode = px6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Ref.BooleanRef booleanRef = this.$result;
            SurfaceControl surfaceControl = this.$surfaceControl;
            SurfaceControl.Transaction transaction = this.$transaction;
            int i = this.$edrFlags;
            px6 px6 = this.$edrApplyMode;
            long nanoTime = System.nanoTime();
            booleanRef.element = vx6.f(surfaceControl, transaction, i, px6);
            int i2 = this.$edrFlags;
            SurfaceControl surfaceControl2 = this.$surfaceControl;
            Ref.BooleanRef booleanRef2 = this.$result;
            StringBuilder sb = new StringBuilder("setEdrFlags 0x");
            sb.append(Integer.toHexString(i2));
            sb.append(" layer:");
            sb.append(surfaceControl2.hashCode());
            sb.append(", success:");
            sb.append(booleanRef2.element);
            sb.append(" cost:");
            sb.append(System.nanoTime() - nanoTime);
            zr2.e(sb, " ns", "EdrEffectUtils", null);
        }
    }

    /* compiled from: EdrEffectUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ AttachedSurfaceControl $attachedSurfaceControl;
        final /* synthetic */ px6 $edrApplyMode;
        final /* synthetic */ int $index;
        final /* synthetic */ ux6 $parameters;
        final /* synthetic */ Ref.BooleanRef $result;
        final /* synthetic */ Ref.LongRef $start;
        final /* synthetic */ SurfaceControl $surfaceControl;
        final /* synthetic */ SurfaceControl.Transaction $transaction;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.LongRef longRef, Ref.BooleanRef booleanRef, SurfaceControl surfaceControl, AttachedSurfaceControl attachedSurfaceControl, SurfaceControl.Transaction transaction, ux6 ux6, int i, px6 px6) {
            super(0);
            this.$start = longRef;
            this.$result = booleanRef;
            this.$surfaceControl = surfaceControl;
            this.$attachedSurfaceControl = attachedSurfaceControl;
            this.$transaction = transaction;
            this.$parameters = ux6;
            this.$index = i;
            this.$edrApplyMode = px6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            int i;
            if (bi8.B()) {
                this.$start.element = System.nanoTime();
            }
            Ref.BooleanRef booleanRef = this.$result;
            SurfaceControl surfaceControl = this.$surfaceControl;
            AttachedSurfaceControl attachedSurfaceControl = this.$attachedSurfaceControl;
            SurfaceControl.Transaction transaction = this.$transaction;
            ux6 ux6 = this.$parameters;
            vx6.a aVar = new vx6.a(0);
            int i2 = ux6.b;
            if (i2 != 0) {
                if (i2 == 90) {
                    i = 6;
                } else if (i2 == 180) {
                    i = 3;
                } else if (i2 != 270) {
                    bm9.a("Invalid orientation value ", i2, "MultiBrightenAreaScheduler", null);
                } else {
                    i = 8;
                }
                aVar.f11451a = i;
                ArraysKt___ArraysJvmKt.copyInto$default(ux6.c, aVar.b, 0, 0, 0, 14, (Object) null);
                aVar.c.set(ux6.d);
                float[] fArr = ux6.e.b;
                Intrinsics.checkNotNullExpressionValue(fArr, "getMatrix(...)");
                ArraysKt___ArraysJvmKt.copyInto$default(fArr, aVar.d, 0, 0, 16, 6, (Object) null);
                booleanRef.element = vx6.g(surfaceControl, attachedSurfaceControl, transaction, aVar, this.$index, this.$edrApplyMode);
            }
            i = 1;
            aVar.f11451a = i;
            ArraysKt___ArraysJvmKt.copyInto$default(ux6.c, aVar.b, 0, 0, 0, 14, (Object) null);
            aVar.c.set(ux6.d);
            float[] fArr = ux6.e.b;
            Intrinsics.checkNotNullExpressionValue(fArr, "getMatrix(...)");
            ArraysKt___ArraysJvmKt.copyInto$default(fArr, aVar.d, 0, 0, 16, 6, (Object) null);
            booleanRef.element = vx6.g(surfaceControl, attachedSurfaceControl, transaction, aVar, this.$index, this.$edrApplyMode);
        }
    }

    /* compiled from: EdrEffectUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ ux6 $parameters;
        final /* synthetic */ Ref.LongRef $start;
        final /* synthetic */ SurfaceControl $surfaceControl;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.LongRef longRef, ux6 ux6, int i, SurfaceControl surfaceControl) {
            super(0);
            this.$start = longRef;
            this.$parameters = ux6;
            this.$index = i;
            this.$surfaceControl = surfaceControl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setEdrParameters cost ");
            mu7.b(System.nanoTime(), this.$start.element, sb, " ns, rotation ");
            sb.append(this.$parameters.b);
            sb.append(", index ");
            sb.append(this.$index);
            sb.append(", layer:");
            sb.append(this.$surfaceControl.hashCode());
            sb.append(",location ");
            String arrays = Arrays.toString(this.$parameters.c);
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            sb.append(", visibleRect ");
            sb.append(this.$parameters.d);
            sb.append(", matrix ");
            sb.append(this.$parameters.e);
            return sb.toString();
        }
    }

    /* compiled from: EdrEffectUtils.kt */
    @SourceDebugExtension({"SMAP\nEdrEffectUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdrEffectUtils.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/EdrEffectUtils$setMaskImage$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,255:1\n31#2,6:256\n*S KotlinDebug\n*F\n+ 1 EdrEffectUtils.kt\ncom/oplus/gallery/framework/abilities/hardware/hdr/EdrEffectUtils$setMaskImage$1\n*L\n91#1:256,6\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ px6 $edrApplyMode;
        final /* synthetic */ int $index;
        final /* synthetic */ Ref.BooleanRef $result;
        final /* synthetic */ SurfaceControl $surfaceControl;
        final /* synthetic */ SurfaceControl.Transaction $transaction;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.BooleanRef booleanRef, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Bitmap bitmap, int i, px6 px6) {
            super(0);
            this.$result = booleanRef;
            this.$surfaceControl = surfaceControl;
            this.$transaction = transaction;
            this.$bitmap = bitmap;
            this.$index = i;
            this.$edrApplyMode = px6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Ref.BooleanRef booleanRef = this.$result;
            SurfaceControl surfaceControl = this.$surfaceControl;
            SurfaceControl.Transaction transaction = this.$transaction;
            Bitmap bitmap = this.$bitmap;
            int i = this.$index;
            px6 px6 = this.$edrApplyMode;
            long nanoTime = System.nanoTime();
            booleanRef.element = vx6.h(surfaceControl, transaction, bitmap, i, px6);
            int i2 = this.$index;
            SurfaceControl surfaceControl2 = this.$surfaceControl;
            Bitmap bitmap2 = this.$bitmap;
            Ref.BooleanRef booleanRef2 = this.$result;
            StringBuilder a2 = be8.a("setMaskImage index ", i2, ", layer:");
            a2.append(surfaceControl2.hashCode());
            a2.append(",size:[");
            a2.append(bitmap2.getWidth());
            a2.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            a2.append(bitmap2.getHeight());
            a2.append("], success = ");
            a2.append(booleanRef2.element);
            a2.append(" cost ");
            a2.append(System.nanoTime() - nanoTime);
            zr2.e(a2, " ns", "EdrEffectUtils", null);
        }
    }

    @JvmStatic
    public static final boolean a(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int i, px6 px6) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        qi8.b(bic.a("setEdrFlag_", i), new a(booleanRef, surfaceControl, transaction, i, px6));
        return booleanRef.element;
    }

    @JvmStatic
    public static final boolean b(SurfaceControl surfaceControl, AttachedSurfaceControl attachedSurfaceControl, SurfaceControl.Transaction transaction, ux6 ux6, int i, px6 px6) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(ux6, "parameters");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.LongRef longRef = new Ref.LongRef();
        qi8.b(bic.a("setEdrParameters_", i), new b(longRef, booleanRef, surfaceControl, attachedSurfaceControl, transaction, ux6, i, px6));
        Unit unit = Unit.INSTANCE;
        if (bi8.B()) {
            kg8.c("EdrEffectUtils", 3, new c(longRef, ux6, i, surfaceControl));
        }
        return booleanRef.element;
    }

    @JvmStatic
    public static final boolean c(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Bitmap bitmap, int i, px6 px6) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        qi8.b(bic.a("setMaskImage_", i), new d(booleanRef, surfaceControl, transaction, bitmap, i, px6));
        return booleanRef.element;
    }
}
