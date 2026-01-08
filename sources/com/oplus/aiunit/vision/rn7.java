package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.faceapi.utils.ColorConvertUtil;
import com.oplus.facedetectionapi.FaceDetect;
import com.oplus.facedetectionapi.model.CvPixelFormat;
import com.oplus.facedetectionapi.model.FaceInfo;
import com.oplus.facedetectionapi.model.FaceOrientation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FaceDetector.kt */
@SourceDebugExtension({"SMAP\nFaceDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceDetector.kt\ncom/oplus/gallery/framework/abilities/scan2/face/FaceDetector\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,138:1\n13309#2,2:139\n*S KotlinDebug\n*F\n+ 1 FaceDetector.kt\ncom/oplus/gallery/framework/abilities/scan2/face/FaceDetector\n*L\n75#1:139,2\n*E\n"})
/* loaded from: classes9.dex */
public final class rn7 implements daa {

    /* renamed from: a  reason: collision with root package name */
    public FaceDetect f9544a;

    @Override // com.oplus.aiunit.vision.daa
    public final synchronized oo7 G7(Bitmap bitmap) {
        boolean z;
        FaceInfo[] faceInfoArr;
        int i;
        oo7 oo7;
        boolean z2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (this.f9544a == null) {
            c();
        }
        Result.Companion companion = Result.Companion;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * 4;
        int i3 = i2 * height;
        byte[] bArr = new byte[i3];
        ColorConvertUtil.getBGRFromBitmap(bitmap, bArr);
        boolean z3 = true;
        if (i3 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new oo7(0);
        }
        FaceDetect faceDetect = this.f9544a;
        if (faceDetect != null) {
            faceInfoArr = faceDetect.detect(bArr, CvPixelFormat.BGR888, width, height, i2, FaceOrientation.UP);
        } else {
            faceInfoArr = null;
        }
        FaceDetect faceDetect2 = this.f9544a;
        if (faceDetect2 != null) {
            i = faceDetect2.getDetectResultCode();
        } else {
            i = 0;
        }
        kg8.i("FaceDetector", new qn7(i), 2);
        if (faceInfoArr != null) {
            if (faceInfoArr.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                z3 = false;
            }
        }
        if (z3) {
            kg8.G(3, "FaceDetector", "[detect] no face");
            oo7 = new oo7(0);
        } else {
            ArrayList arrayList = new ArrayList();
            for (FaceInfo faceInfo : faceInfoArr) {
                arrayList.add(faceInfo.faceRect);
            }
            oo7 = new oo7(arrayList, i);
        }
        return oo7;
    }

    @Override // com.oplus.aiunit.vision.daa
    public final synchronized zn7[] M5(Bitmap bitmap) {
        Object obj;
        zn7[] zn7Arr;
        FaceInfo[] detect;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (this.f9544a == null) {
            c();
        }
        obj = null;
        Result.Companion companion = Result.Companion;
        FaceDetect faceDetect = this.f9544a;
        if (faceDetect == null || (detect = faceDetect.detect(bitmap)) == null) {
            zn7Arr = null;
        } else {
            Intrinsics.checkNotNull(detect);
            Intrinsics.checkNotNullParameter(detect, "infoList");
            ArrayList arrayList = new ArrayList(detect.length);
            for (FaceInfo faceInfo : detect) {
                arrayList.add(jn7.b(faceInfo));
            }
            zn7Arr = (zn7[]) arrayList.toArray(new zn7[0]);
        }
        Object r7 = Result.m99constructorimpl(zn7Arr);
        Throwable r1 = Result.m102exceptionOrNullimpl(r7);
        if (r1 != null) {
            kg8.G(3, "FaceDetector", "detect error:" + r1);
        }
        if (!Result.m105isFailureimpl(r7)) {
            obj = r7;
        }
        return (zn7[]) obj;
    }

    public final synchronized HashMap a(Bitmap bitmap) {
        HashMap hashMap;
        FaceInfo[] faceInfoArr;
        boolean z;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (this.f9544a == null) {
            c();
        }
        hashMap = new HashMap();
        Result.Companion companion = Result.Companion;
        FaceDetect faceDetect = this.f9544a;
        if (faceDetect != null) {
            faceInfoArr = faceDetect.detect(bitmap);
        } else {
            faceInfoArr = null;
        }
        boolean z2 = true;
        if (faceInfoArr != null) {
            if (faceInfoArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                z2 = false;
            }
        }
        if (!z2) {
            Iterator it = ArrayIteratorKt.iterator(faceInfoArr);
            while (it.hasNext()) {
                FaceInfo faceInfo = (FaceInfo) it.next();
                Rect rect = faceInfo.faceRect;
                PointF[] pointFArr = faceInfo.facePoints;
                if (!rect.isEmpty()) {
                    Intrinsics.checkNotNull(rect);
                    Intrinsics.checkNotNull(pointFArr);
                    hashMap.put(rect, ArraysKt.asList(pointFArr));
                }
            }
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
        if (r5 != null) {
            kg8.G(3, "FaceDetector", "detect error:" + r5);
        }
        return hashMap;
    }

    public final synchronized void c() {
        x15.k();
        this.f9544a = new FaceDetect();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        FaceDetect faceDetect = this.f9544a;
        if (faceDetect != null) {
            faceDetect.release();
        }
        this.f9544a = null;
    }
}
