package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import com.oplus.vfxsdk.naive.parse.COEView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsCOEAnimation.kt */
@SourceDebugExtension({"SMAP\nAbsCOEAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsCOEAnimation.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/ui/coe/animations/AbsCOEAnimation\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,211:1\n13424#2,3:212\n*S KotlinDebug\n*F\n+ 1 AbsCOEAnimation.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/ui/coe/animations/AbsCOEAnimation\n*L\n131#1:212,3\n*E\n"})
/* loaded from: classes10.dex */
public abstract class gl {

    /* renamed from: a  reason: collision with root package name */
    public final String f4621a;

    public gl(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f4621a = str;
    }

    public static void e(fj2 fj2, aj2 aj2, String str, up9 up9) {
        int i;
        UHdrMetadataPack uHdrMetadataPack;
        UltraHdrInfo metadata;
        Intrinsics.checkNotNullParameter(fj2, "coeViewWrapper");
        Intrinsics.checkNotNullParameter(aj2, "result");
        Intrinsics.checkNotNullParameter(str, "keySuffix");
        Intrinsics.checkNotNullParameter(up9, "hdrDrawable");
        Intrinsics.checkNotNullParameter(up9, "<this>");
        if (new wi8(up9.f(), up9.getMetadata(), false).m == 1) {
            i = 1;
        } else {
            i = 0;
        }
        fj2.getClass();
        Intrinsics.checkNotNullParameter("uSingleChannel", "paraName");
        COERenderer renderer = fj2.f4161a.getRenderer();
        if (renderer != null) {
            renderer.setParameter(1, "uSingleChannel", Integer.valueOf(i));
        }
        Bitmap bitmap = up9.f10921a;
        Intrinsics.checkNotNullParameter(bitmap, "alphaBitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = (iArr[i3] >> 24) & 255;
            iArr2[i3] = Color.argb(255, i4, i4, i4);
        }
        createBitmap.setPixels(iArr2, 0, width, 0, 0, width, height);
        fj2.d("uGainmap".concat(str), fj2.a(createBitmap, true));
        IHdrMetadataPack iHdrMetadataPack = up9.b;
        if (iHdrMetadataPack instanceof UHdrMetadataPack) {
            uHdrMetadataPack = (UHdrMetadataPack) iHdrMetadataPack;
        } else {
            uHdrMetadataPack = null;
        }
        if (!(uHdrMetadataPack == null || (metadata = uHdrMetadataPack.getMetadata()) == null)) {
            String concat = "uLogRatioMin".concat(str);
            float[] ratioMin = metadata.getRatioMin();
            float[] fArr = new float[ratioMin.length];
            int length = ratioMin.length;
            int i5 = 0;
            int i6 = 0;
            while (i5 < length) {
                fArr[i6] = (float) Math.log((double) ratioMin[i5]);
                i5++;
                i6++;
            }
            fj2.c(concat, fArr);
            String concat2 = "uLogRatioMax".concat(str);
            float[] ratioMax = metadata.getRatioMax();
            float[] fArr2 = new float[ratioMax.length];
            int length2 = ratioMax.length;
            int i7 = 0;
            int i8 = 0;
            while (i7 < length2) {
                fArr2[i8] = (float) Math.log((double) ratioMax[i7]);
                i7++;
                i8++;
            }
            fj2.c(concat2, fArr2);
            fj2.c("uGainmapGamma".concat(str), metadata.getGamma());
            fj2.c("uEpsilonSdr".concat(str), metadata.getEpsilonSdr());
            fj2.c("uEpsilonHdr".concat(str), metadata.getEpsilonHdr());
            String concat3 = "uLogDisplaySdrRatio".concat(str);
            float log = (float) Math.log((double) metadata.getDisplayRatioSdr());
            Intrinsics.checkNotNullParameter(concat3, "paraName");
            COEView cOEView = fj2.f4161a;
            COERenderer renderer2 = cOEView.getRenderer();
            if (renderer2 != null) {
                renderer2.setParameter(1, concat3, Float.valueOf(log));
            }
            String concat4 = "uLogDisplayHdrRatio".concat(str);
            float log2 = (float) Math.log((double) metadata.getDisplayRatioHdr());
            Intrinsics.checkNotNullParameter(concat4, "paraName");
            COERenderer renderer3 = cOEView.getRenderer();
            if (renderer3 != null) {
                renderer3.setParameter(1, concat4, Float.valueOf(log2));
            }
        }
    }

    public static void g(fj2 fj2, aj2 aj2) {
        Intrinsics.checkNotNullParameter(fj2, "coeViewWrapper");
        Intrinsics.checkNotNullParameter(aj2, "result");
        fj2.b("PicCenterUV", aj2.f1950a);
        fj2.b("PicSize", aj2.b);
    }

    public void a(xi2 xi2) {
        Intrinsics.checkNotNullParameter(xi2, "params");
    }

    public abstract void d(fj2 fj2, aj2 aj2);

    public void f(fj2 fj2, aj2 aj2) {
        Intrinsics.checkNotNullParameter(fj2, "coeViewWrapper");
        Intrinsics.checkNotNullParameter(aj2, "result");
    }

    public void b() {
    }

    public void c() {
    }
}
