package com.oplus.gallery.addon.graphics;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import com.google.android.material.internal.ViewUtils;
import com.oplus.aiunit.vision.q8j;
import com.oplus.media.OplusImageHdrImpl;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OplusImageHdrWrapper.kt */
@SourceDebugExtension({"SMAP\nOplusImageHdrWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OplusImageHdrWrapper.kt\ncom/oplus/gallery/addon/graphics/OplusImageHdrWrapperKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,460:1\n1#2:461\n*E\n"})
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final UltraHdrInfo f13293a = new UltraHdrInfo(new float[3], new float[3], new float[3], new float[3], new float[3], 0.0f, 0.0f, 0.0f, 0, 0, ViewUtils.EDGE_TO_EDGE_FLAGS, null);

    public static final float b(Gainmap gainmap) {
        Float f;
        Intrinsics.checkNotNullParameter(gainmap, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            Object invoke = gainmap.getClass().getMethod("getHdrScale", new Class[0]).invoke(gainmap, new Object[0]);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Float");
            f = Result.m99constructorimpl(Float.valueOf(((Float) invoke).floatValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            f = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(f);
        if (r0 != null) {
            q8j.f("OplusImageHdrImplWrapper", "getHdrScale call is failed", r0);
        }
        Float valueOf = Float.valueOf(-1.0f);
        if (Result.m105isFailureimpl(f)) {
            f = valueOf;
        }
        return ((Number) f).floatValue();
    }

    public static final void c(Gainmap gainmap, float f) {
        Object obj;
        Intrinsics.checkNotNullParameter(gainmap, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(gainmap.getClass().getMethod("setHdrScale", Float.TYPE).invoke(gainmap, Float.valueOf(f)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            q8j.f("OplusImageHdrImplWrapper", "setHdrScale call is failed", r6);
        }
    }

    @TargetApi(34)
    public static final Gainmap d(Bitmap bitmap, UltraHdrInfo ultraHdrInfo) {
        Intrinsics.checkNotNullParameter(ultraHdrInfo, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Gainmap gainmap = new Gainmap(bitmap);
        g(ultraHdrInfo.getRatioMin(), new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.aiunit.vision.jhe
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
        g(ultraHdrInfo.getRatioMax(), new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.aiunit.vision.khe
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
        g(ultraHdrInfo.getGamma(), new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.aiunit.vision.lhe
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
        g(ultraHdrInfo.getEpsilonSdr(), new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.aiunit.vision.mhe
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
        g(ultraHdrInfo.getEpsilonHdr(), new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.aiunit.vision.nhe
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
        if (ultraHdrInfo.getDisplayRatioSdr() > 0.0f) {
            gainmap.setMinDisplayRatioForHdrTransition(ultraHdrInfo.getDisplayRatioSdr());
        }
        if (ultraHdrInfo.getDisplayRatioHdr() > 0.0f) {
            gainmap.setDisplayRatioForFullHdr(ultraHdrInfo.getDisplayRatioHdr());
        }
        c(gainmap, ultraHdrInfo.getScale());
        return gainmap;
    }

    @TargetApi(34)
    public static final UltraHdrInfo e(Gainmap gainmap) {
        Intrinsics.checkNotNullParameter(gainmap, "<this>");
        float[] ratioMin = gainmap.getRatioMin();
        Intrinsics.checkNotNullExpressionValue(ratioMin, "getRatioMin(...)");
        float[] ratioMax = gainmap.getRatioMax();
        Intrinsics.checkNotNullExpressionValue(ratioMax, "getRatioMax(...)");
        float[] gamma = gainmap.getGamma();
        Intrinsics.checkNotNullExpressionValue(gamma, "getGamma(...)");
        float[] epsilonSdr = gainmap.getEpsilonSdr();
        Intrinsics.checkNotNullExpressionValue(epsilonSdr, "getEpsilonSdr(...)");
        float[] epsilonHdr = gainmap.getEpsilonHdr();
        Intrinsics.checkNotNullExpressionValue(epsilonHdr, "getEpsilonHdr(...)");
        return new UltraHdrInfo(ratioMin, ratioMax, gamma, epsilonSdr, epsilonHdr, gainmap.getMinDisplayRatioForHdrTransition(), gainmap.getDisplayRatioForFullHdr(), b(gainmap), 0, 0, ViewUtils.EDGE_TO_EDGE_FLAGS, null);
    }

    public static final UltraHdrInfo f(OplusImageHdrImpl.GainmapInfo gainmapInfo) {
        Intrinsics.checkNotNullParameter(gainmapInfo, "<this>");
        float[] fArr = gainmapInfo.mGainmapRatioMin;
        Intrinsics.checkNotNullExpressionValue(fArr, "mGainmapRatioMin");
        float[] fArr2 = gainmapInfo.mGainmapRatioMax;
        Intrinsics.checkNotNullExpressionValue(fArr2, "mGainmapRatioMax");
        float[] fArr3 = gainmapInfo.mGainmapGamma;
        Intrinsics.checkNotNullExpressionValue(fArr3, "mGainmapGamma");
        float[] fArr4 = gainmapInfo.mEpsilonSdr;
        Intrinsics.checkNotNullExpressionValue(fArr4, "mEpsilonSdr");
        float[] fArr5 = gainmapInfo.mEpsilonHdr;
        Intrinsics.checkNotNullExpressionValue(fArr5, "mEpsilonHdr");
        return new UltraHdrInfo(fArr, fArr2, fArr3, fArr4, fArr5, gainmapInfo.mDisplayRatioSdr, gainmapInfo.mDisplayRatioHdr, gainmapInfo.mHdrScale, gainmapInfo.mBaseImageType, gainmapInfo.mType);
    }

    public static final void g(float[] fArr, Function3<? super Float, ? super Float, ? super Float, Unit> function3) {
        if (fArr.length >= 3) {
            function3.invoke(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]));
        }
    }
}
