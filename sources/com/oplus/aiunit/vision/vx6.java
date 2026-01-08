package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Size;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import android.view.View;
import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.view.OplusEdrUtils;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EdrUtilsWrapper.kt */
/* loaded from: classes6.dex */
public final class vx6 {

    /* compiled from: EdrUtilsWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f11451a;
        public final int[] b;
        public final Rect c;
        public final float[] d;

        /* compiled from: EdrUtilsWrapper.kt */
        /* renamed from: com.oplus.aiunit.vision.vx6$a$a  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C0518a {
            @JvmStatic
            public static OplusEdrUtils.OplusEdrParameters a(a aVar) {
                Object obj;
                Intrinsics.checkNotNullParameter(aVar, "<this>");
                try {
                    Result.Companion companion = Result.Companion;
                    Lazy lazy = gbn.f4514a;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (gbn.f(27, 18)) {
                    OplusEdrUtils.OplusEdrParameters oplusEdrParameters = new OplusEdrUtils.OplusEdrParameters();
                    oplusEdrParameters.imageRotation = aVar.d();
                    oplusEdrParameters.displayPosition = aVar.a();
                    oplusEdrParameters.displayRect = aVar.b();
                    oplusEdrParameters.displayTransform = aVar.c();
                    return oplusEdrParameters;
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
                Throwable r2 = Result.m102exceptionOrNullimpl(obj);
                if (r2 == null) {
                    return null;
                }
                q8j.f("EdrUtilsWrapper", "Convert to OplusEdrParameters failed with exception " + r2.getMessage(), null);
                return null;
            }
        }

        public a() {
            this(0);
        }

        public final int[] a() {
            return this.b;
        }

        public final Rect b() {
            return this.c;
        }

        public final float[] c() {
            return this.d;
        }

        public final int d() {
            return this.f11451a;
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(a.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.addon.view.EdrUtilsWrapper.EdrParametersWrapper");
            a aVar = (a) obj;
            if (this.f11451a == aVar.f11451a && Arrays.equals(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Arrays.equals(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = Arrays.hashCode(this.b);
            return Arrays.hashCode(this.d) + vm2.a(this.c, (hashCode + (this.f11451a * 31)) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("EdrParametersWrapper(imageRotation=");
            sb.append(this.f11451a);
            sb.append(", displayPosition=");
            dl2.b(this.b, sb, ", displayRect=");
            sb.append(this.c);
            sb.append(", displayTransform=");
            sb.append(Arrays.toString(this.d));
            sb.append(')');
            return sb.toString();
        }

        public a(int i) {
            int[] iArr = new int[2];
            Rect rect = new Rect();
            float[] fArr = new float[16];
            Intrinsics.checkNotNullParameter(iArr, "displayPosition");
            Intrinsics.checkNotNullParameter(rect, "displayRect");
            Intrinsics.checkNotNullParameter(fArr, "displayTransform");
            this.f11451a = 0;
            this.b = iArr;
            this.c = rect;
            this.d = fArr;
        }
    }

    @JvmStatic
    public static final void a(px6 px6, SurfaceControl.Transaction transaction, AttachedSurfaceControl attachedSurfaceControl) {
        boolean z;
        if (Intrinsics.areEqual(px6, px6.c.f8729a)) {
            z = true;
        } else {
            z = Intrinsics.areEqual(px6, px6.a.f8727a);
        }
        if (z) {
            transaction.apply();
        } else if (Intrinsics.areEqual(px6, px6.e.f8731a)) {
            if (attachedSurfaceControl != null) {
                attachedSurfaceControl.applyTransactionOnDraw(transaction);
            } else {
                transaction.apply();
            }
        } else if (px6 instanceof px6.b) {
            px6.b bVar = (px6.b) px6;
            View view = bVar.b().get();
            if (view == null) {
                q8j.f("EdrUtilsWrapper", "apply failed. cause view get null from your viewRef param.", null);
                return;
            }
            long a2 = bVar.a();
            if (a2 == -1) {
                q8j.f("EdrUtilsWrapper", "apply failed. cause given frame number is invalid!", null);
            } else {
                new com.oplus.wrapper.view.View(view).getViewRootImpl().mergeWithNextTransaction(transaction, a2);
            }
        } else {
            Intrinsics.areEqual(px6, px6.d.f8730a);
        }
    }

    public static float[] b(float[] fArr) {
        if (fArr.length > 4) {
            q8j.f("EdrUtilsWrapper", "[FloatArray.expandDimension] failed current:" + fArr.length + ", dest:4", null);
            return fArr;
        } else if (fArr.length >= 4) {
            return fArr;
        } else {
            float[] fArr2 = new float[4];
            ArraysKt___ArraysJvmKt.copyInto$default(fArr, fArr2, 0, 0, 0, 14, (Object) null);
            ArraysKt.fill(fArr2, 1.0f, fArr.length, 4);
            return fArr2;
        }
    }

    @JvmStatic
    public static final int c() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (gbn.f(27, 18)) {
            return OplusEdrUtils.getDolbyEdrVersion();
        }
        q8j.f("EdrUtilsWrapper", "getDolbyEdrVersion failed, apiVersion should be greater 27.18", null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 == null) {
            return -1;
        }
        q8j.f("EdrUtilsWrapper", "getDolbyEdrVersion failed with exception " + r1.getMessage(), null);
        return -1;
    }

    @JvmStatic
    public static final int d() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (gbn.f(27, 18)) {
            return OplusEdrUtils.getLocalHdrVersion();
        }
        q8j.f("EdrUtilsWrapper", "getLocalHdrVersion failed, apiVersion should be greater 27.18", null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 == null) {
            return -1;
        }
        q8j.f("EdrUtilsWrapper", "getBlastSurfaceControl failed with exception " + r1.getMessage(), null);
        return -1;
    }

    @JvmStatic
    @MainThread
    public static final boolean e(SurfaceControl surfaceControl, AttachedSurfaceControl attachedSurfaceControl, SurfaceControl.Transaction transaction, Size size, int i, px6 px6) {
        Object obj;
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(size, "contentSize");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (gbn.f(27, 18)) {
            boolean edrImageSize = OplusEdrUtils.setEdrImageSize(surfaceControl, transaction, size, i);
            if (edrImageSize) {
                a(px6, transaction, attachedSurfaceControl);
            }
            return edrImageSize;
        }
        q8j.f("EdrUtilsWrapper", "setContentSize failed, apiVersion should be greater 27.18", null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 == null) {
            return false;
        }
        q8j.f("EdrUtilsWrapper", "setContentSize fail with exception " + r3.getMessage(), null);
        return false;
    }

    @JvmStatic
    @MainThread
    public static final boolean f(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int i, px6 px6) {
        Object obj;
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (gbn.f(27, 18)) {
            boolean edrFlags = OplusEdrUtils.setEdrFlags(surfaceControl, transaction, i);
            if (edrFlags) {
                a(px6, transaction, null);
            }
            return edrFlags;
        }
        q8j.f("EdrUtilsWrapper", "setEdrFlags failed, apiVersion should be greater 27.18", null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 == null) {
            return false;
        }
        q8j.f("EdrUtilsWrapper", "setEdrFlags failed with exception " + r3.getMessage(), null);
        return false;
    }

    @JvmStatic
    @MainThread
    public static final boolean g(SurfaceControl surfaceControl, AttachedSurfaceControl attachedSurfaceControl, SurfaceControl.Transaction transaction, a aVar, int i, px6 px6) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(aVar, "parameters");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(27, 18)) {
                OplusEdrUtils.OplusEdrParameters a2 = a.C0518a.a(aVar);
                if (a2 != null) {
                    boolean edrViewTransform = OplusEdrUtils.setEdrViewTransform(surfaceControl, transaction, a2, i);
                    if (edrViewTransform) {
                        a(px6, transaction, attachedSurfaceControl);
                    }
                    return edrViewTransform;
                }
                unit = null;
            } else {
                q8j.f("EdrUtilsWrapper", "<setEdrParameters> failed, apiVersion should be greater 27.18", null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 == null) {
            return false;
        }
        q8j.f("EdrUtilsWrapper", "<setEdrParameters> failed with exception " + r3.getMessage(), null);
        return false;
    }

    @JvmStatic
    @MainThread
    public static final boolean h(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Bitmap bitmap, int i, px6 px6) {
        Object obj;
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (gbn.f(27, 18)) {
            boolean edrAuxiliaryImage = OplusEdrUtils.setEdrAuxiliaryImage(surfaceControl, transaction, bitmap, i);
            if (edrAuxiliaryImage) {
                a(px6, transaction, null);
            }
            return edrAuxiliaryImage;
        }
        q8j.f("EdrUtilsWrapper", "setMaskImage failed, apiVersion should be greater 27.18", null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 == null) {
            return false;
        }
        q8j.f("EdrUtilsWrapper", "setMaskImage failed with exception " + r3.getMessage(), null);
        return false;
    }

    @JvmStatic
    @MainThread
    public static final boolean i(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, byte[] bArr, int i, px6 px6) {
        Object obj;
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(bArr, TtmlNode.TAG_METADATA);
        Intrinsics.checkNotNullParameter(px6, "edrApplyMode");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (gbn.f(27, 18)) {
            boolean edrImageMetadata = OplusEdrUtils.setEdrImageMetadata(surfaceControl, transaction, bArr, i);
            if (edrImageMetadata) {
                a(px6, transaction, null);
            }
            return edrImageMetadata;
        }
        q8j.f("EdrUtilsWrapper", "setMetaData failed, apiVersion should be greater 27.18", null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 == null) {
            return false;
        }
        q8j.f("EdrUtilsWrapper", "setMetaData failed with exception " + r3.getMessage(), null);
        return false;
    }

    @JvmStatic
    public static final int j() {
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(31, 21)) {
                return OplusEdrUtils.getEdrFeatureVersion(5);
            }
            Class<?> cls = Class.forName("com.oplus.view.OplusEdrUtils");
            Intrinsics.checkNotNull(cls);
            Object invoke = cls.getMethod("getEdrFeatureVersion", Integer.TYPE).invoke(null, 5);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) invoke).intValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c == null) {
                return -1;
            }
            q8j.f("EdrUtilsWrapper", "supportHdrVision failed with exception " + c.getMessage(), null);
            return -1;
        }
    }

    @JvmStatic
    public static final Object k(UltraHdrInfo ultraHdrInfo) {
        Intrinsics.checkNotNullParameter(ultraHdrInfo, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            Class<?> cls = Class.forName("com.oplus.view.OplusEdrUtils$OplusSkGainmapInfo");
            Intrinsics.checkNotNull(cls);
            Object newInstance = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            cls.getField("fGainmapRatioMin").set(newInstance, b(ultraHdrInfo.getRatioMin()));
            cls.getField("fGainmapRatioMax").set(newInstance, b(ultraHdrInfo.getRatioMax()));
            cls.getField("fGainmapGamma").set(newInstance, b(ultraHdrInfo.getGamma()));
            cls.getField("fEpsilonSdr").set(newInstance, b(ultraHdrInfo.getEpsilonSdr()));
            cls.getField("fEpsilonHdr").set(newInstance, b(ultraHdrInfo.getEpsilonHdr()));
            cls.getField("fDisplayRatioSdr").set(newInstance, Float.valueOf(ultraHdrInfo.getDisplayRatioSdr()));
            cls.getField("fDisplayRatioHdr").set(newInstance, Float.valueOf(ultraHdrInfo.getDisplayRatioHdr()));
            cls.getField("fBaseImageType").set(newInstance, Integer.valueOf(ultraHdrInfo.getBaseImageType()));
            cls.getField("fType").set(newInstance, Integer.valueOf(ultraHdrInfo.getType()));
            cls.getField("scale").set(newInstance, Float.valueOf(ultraHdrInfo.getScale()));
            return newInstance;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                q8j.f("EdrUtilsWrapper", "toOplusSkGainmapInfo failed " + c, null);
                c.printStackTrace();
            }
            return null;
        }
    }
}
