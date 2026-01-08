package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.os.Build;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UltraHdrInfo.kt */
@SourceDebugExtension({"SMAP\nUltraHdrInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UltraHdrInfo.kt\ncom/oplus/gallery/cobox/codec/hdr/UltraHdrInfo\n+ 2 SupportExt.kt\ncom/oplus/gallery/cobox/codec/misc/SupportExtKt\n*L\n1#1,101:1\n27#2,3:102\n*S KotlinDebug\n*F\n+ 1 UltraHdrInfo.kt\ncom/oplus/gallery/cobox/codec/hdr/UltraHdrInfo\n*L\n69#1:102,3\n*E\n"})
/* loaded from: classes8.dex */
public final class y3n {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f12394a;
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final float f;
    public final float g;
    public final float h;

    public y3n(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(fArr, "ratioMin");
        Intrinsics.checkNotNullParameter(fArr2, "ratioMax");
        Intrinsics.checkNotNullParameter(fArr3, "gamma");
        Intrinsics.checkNotNullParameter(fArr4, "epsilonSdr");
        Intrinsics.checkNotNullParameter(fArr5, "epsilonHdr");
        this.f12394a = fArr;
        this.b = fArr2;
        this.c = fArr3;
        this.d = fArr4;
        this.e = fArr5;
        this.f = f;
        this.g = f2;
        this.h = f3;
    }

    public static void b(float[] fArr, Function3 function3) {
        if (fArr.length >= 3) {
            function3.invoke(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]));
        }
    }

    public final Gainmap a(Bitmap bitmap) {
        Object obj;
        Intrinsics.checkNotNullParameter(bitmap, "gainContent");
        if (Build.VERSION.SDK_INT < 34) {
            return null;
        }
        Gainmap gainmap = new Gainmap(bitmap);
        b(this.f12394a, new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.aiunit.vision.y3n.a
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
        b(this.b, new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.aiunit.vision.y3n.b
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
        b(this.c, new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.aiunit.vision.y3n.c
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
        b(this.d, new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.aiunit.vision.y3n.d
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
        b(this.e, new Function3<Float, Float, Float, Unit>(gainmap) { // from class: com.oplus.aiunit.vision.y3n.e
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
        float f = this.f;
        if (f > 0.0f) {
            gainmap.setMinDisplayRatioForHdrTransition(f);
        }
        float f2 = this.g;
        if (f2 > 0.0f) {
            gainmap.setDisplayRatioForFullHdr(f2);
        }
        float f3 = this.h;
        Intrinsics.checkNotNullParameter(gainmap, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(gainmap.getClass().getMethod("setHdrScale", new Class[0]).invoke(gainmap, Float.valueOf(f3)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 == null) {
            return gainmap;
        }
        cj.g("UltraHdrInfo", null, new x3n(r4));
        return gainmap;
    }
}
