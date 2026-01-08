package com.oplus.gallery.jni.uhdr;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.util.Log;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UHdrConverter.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007J1\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001eH J]\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2K\u0010+\u001aG\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(0\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020(0,H\u0002J\u0014\u00102\u001a\u00020(*\u00020\u00152\u0006\u0010\"\u001a\u00020#H\u0003R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\n8BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0010\u0010\fR(\u0010\u0014\u001a\u00020\u0013*\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00138B@BX\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u00063"}, d2 = {"Lcom/oplus/gallery/jni/uhdr/UHdrConverter;", "", "()V", "GAINMAP_GET_HDR_SCALE", "", "GAINMAP_SET_HDR_SCALE", "TAG", "UHDR_CONVERT_SUCCESS", "", "getHdrScaleMethod", "Ljava/lang/reflect/Method;", "getGetHdrScaleMethod", "()Ljava/lang/reflect/Method;", "getHdrScaleMethod$delegate", "Lkotlin/Lazy;", "setHdrScaleMethod", "getSetHdrScaleMethod", "setHdrScaleMethod$delegate", "value", "", "hdrScale", "Landroid/graphics/Gainmap;", UHdrConverter.GAINMAP_GET_HDR_SCALE, "(Landroid/graphics/Gainmap;)F", UHdrConverter.GAINMAP_SET_HDR_SCALE, "(Landroid/graphics/Gainmap;F)V", "localHdrToUltraHdr", "lHdrMetaData", "", "lHdrMask", "Landroid/graphics/Bitmap;", "source", "mask2map", "metaDataLHDR", "gainMapMeta", "Lcom/oplus/gallery/jni/uhdr/GainMapMeta;", "bitmapMask", "bitmapSdr", "bitmapMap", "writeRGB", "", "rgbValue", "", "func", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "r", "g", "b", "fillMetadata", "uhdrconverter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUHdrConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UHdrConverter.kt\ncom/oplus/gallery/jni/uhdr/UHdrConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n1#2:171\n*E\n"})
/* loaded from: classes9.dex */
public final class UHdrConverter {
    private static final String GAINMAP_GET_HDR_SCALE = "getHdrScale";
    private static final String GAINMAP_SET_HDR_SCALE = "setHdrScale";
    private static final String TAG = "UHdrConverter";
    private static final int UHDR_CONVERT_SUCCESS = 0;
    public static final UHdrConverter INSTANCE = new UHdrConverter();
    private static final Lazy getHdrScaleMethod$delegate = LazyKt.lazy(UHdrConverter$getHdrScaleMethod$2.INSTANCE);
    private static final Lazy setHdrScaleMethod$delegate = LazyKt.lazy(UHdrConverter$setHdrScaleMethod$2.INSTANCE);

    static {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            System.loadLibrary("UhdrUtils-jni");
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            Log.e(TAG, "loadLibrary UhdrUtils-jni failed: " + r0);
        }
    }

    private UHdrConverter() {
    }

    @RequiresApi(34)
    private final void fillMetadata(Gainmap gainmap, GainMapMeta gainMapMeta) {
        writeRGB(gainMapMeta.getRatioMin(), new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.gallery.jni.uhdr.UHdrConverter$fillMetadata$1
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setRatioMin(f, f2, f3);
            }
        });
        writeRGB(gainMapMeta.getRatioMax(), new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.gallery.jni.uhdr.UHdrConverter$fillMetadata$2
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setRatioMax(f, f2, f3);
            }
        });
        writeRGB(gainMapMeta.getGamma(), new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.gallery.jni.uhdr.UHdrConverter$fillMetadata$3
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setGamma(f, f2, f3);
            }
        });
        writeRGB(gainMapMeta.getEpsilonSdr(), new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.gallery.jni.uhdr.UHdrConverter$fillMetadata$4
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setEpsilonSdr(f, f2, f3);
            }
        });
        writeRGB(gainMapMeta.getEpsilonHdr(), new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.gallery.jni.uhdr.UHdrConverter$fillMetadata$5
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setEpsilonHdr(f, f2, f3);
            }
        });
        if (gainMapMeta.getDisplayRatioSdr() > 0.0f) {
            gainmap.setMinDisplayRatioForHdrTransition(gainMapMeta.getDisplayRatioSdr());
        }
        if (gainMapMeta.getDisplayRatioHdr() > 0.0f) {
            gainmap.setDisplayRatioForFullHdr(gainMapMeta.getDisplayRatioHdr());
        }
        setHdrScale(gainmap, gainMapMeta.getScale());
    }

    private final Method getGetHdrScaleMethod() {
        return (Method) getHdrScaleMethod$delegate.getValue();
    }

    private final float getHdrScale(Gainmap gainmap) {
        Float f;
        Method getHdrScaleMethod = getGetHdrScaleMethod();
        if (getHdrScaleMethod == null) {
            return -1.0f;
        }
        try {
            Result.Companion companion = Result.Companion;
            Object invoke = getHdrScaleMethod.invoke(gainmap, new Object[0]);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Float");
            f = Result.m99constructorimpl(Float.valueOf(((Float) invoke).floatValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            f = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(f);
        if (r4 != null) {
            Log.e(TAG, "getHdrScale call is failed", r4);
        }
        Float valueOf = Float.valueOf(-1.0f);
        if (Result.m105isFailureimpl(f)) {
            f = valueOf;
        }
        return ((Number) f).floatValue();
    }

    private final Method getSetHdrScaleMethod() {
        return (Method) setHdrScaleMethod$delegate.getValue();
    }

    private final native int mask2map(byte[] bArr, GainMapMeta gainMapMeta, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3);

    private final void setHdrScale(Gainmap gainmap, float f) {
        Object obj;
        Method setHdrScaleMethod = getSetHdrScaleMethod();
        if (setHdrScaleMethod != null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(setHdrScaleMethod.invoke(gainmap, Float.valueOf(f)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                Log.e(TAG, "setHdrScale call is failed", r2);
            }
        }
    }

    private final void writeRGB(float[] fArr, Function3<? super Float, ? super Float, ? super Float, Unit> function3) {
        if (fArr.length >= 3) {
            function3.invoke(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]));
        }
    }

    @RequiresApi(34)
    public final Gainmap localHdrToUltraHdr(byte[] bArr, Bitmap bitmap, Bitmap bitmap2) {
        Object obj;
        Object obj2;
        int mask2map;
        Intrinsics.checkNotNullParameter(bArr, "lHdrMetaData");
        Intrinsics.checkNotNullParameter(bitmap, "lHdrMask");
        Intrinsics.checkNotNullParameter(bitmap2, "source");
        Gainmap gainmap = null;
        if (bitmap.isRecycled() || bitmap2.isRecycled()) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        Bitmap bitmap3 = (Bitmap) obj;
        if (bitmap3 == null) {
            return null;
        }
        GainMapMeta gainMapMeta = new GainMapMeta(null, null, null, null, null, 0.0f, 0.0f, 0.0f, 255, null);
        try {
            mask2map = mask2map(bArr, gainMapMeta, bitmap, bitmap2, bitmap3);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        if (mask2map == 0) {
            Gainmap gainmap2 = new Gainmap(bitmap3);
            fillMetadata(gainmap2, gainMapMeta);
            obj2 = Result.m99constructorimpl(gainmap2);
            Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
            if (r1 != null) {
                Log.e(TAG, "convert failed: " + r1.getMessage(), r1);
                bitmap3.recycle();
            }
            if (!Result.m105isFailureimpl(obj2)) {
                gainmap = obj2;
            }
            return gainmap;
        }
        throw new IllegalStateException("mask2map failed with error code: " + mask2map);
    }
}
