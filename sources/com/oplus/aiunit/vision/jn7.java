package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.faceapi.model.FaceAttrInfo;
import com.oplus.facedetectionapi.model.FaceInfo;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FaceDataConvertor.kt */
@SourceDebugExtension({"SMAP\nFaceDataConvertor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceDataConvertor.kt\ncom/oplus/gallery/framework/abilities/scan2/face/FaceDataConvertorKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n11065#2:160\n11400#2,3:161\n11065#2:167\n11400#2,3:168\n11065#2:173\n11400#2,3:174\n11065#2:179\n11400#2,3:180\n11065#2:189\n11400#2,3:190\n37#3,2:164\n37#3,2:171\n37#3,2:177\n37#3,2:183\n37#3,2:193\n1#4:166\n1549#5:185\n1620#5,3:186\n*S KotlinDebug\n*F\n+ 1 FaceDataConvertor.kt\ncom/oplus/gallery/framework/abilities/scan2/face/FaceDataConvertorKt\n*L\n37#1:160\n37#1:161,3\n39#1:167\n39#1:168,3\n67#1:173\n67#1:174,3\n69#1:179\n69#1:180,3\n107#1:189\n107#1:190,3\n37#1:164,2\n39#1:171,2\n67#1:177,2\n69#1:183,2\n107#1:193,2\n95#1:185\n95#1:186,3\n*E\n"})
/* loaded from: classes9.dex */
public final class jn7 {
    public static final vm7 a(FaceAttrInfo faceAttrInfo) {
        Intrinsics.checkNotNullParameter(faceAttrInfo, "faceAttrInfo");
        int i = faceAttrInfo.age;
        int i2 = faceAttrInfo.sex;
        float f = faceAttrInfo.sexScore;
        int i3 = faceAttrInfo.attractive;
        boolean z = faceAttrInfo.hasEyeGlass;
        float f2 = faceAttrInfo.eyeGlassScore;
        boolean z2 = faceAttrInfo.hasSunGlass;
        float f3 = faceAttrInfo.sunGlassScore;
        boolean z3 = faceAttrInfo.isSmile;
        float f4 = faceAttrInfo.smileScore;
        boolean z4 = faceAttrInfo.hasMask;
        float f5 = faceAttrInfo.maskScore;
        int i4 = faceAttrInfo.race;
        int i5 = faceAttrInfo.skinLuma;
        int i6 = faceAttrInfo.skinQuality;
        int i7 = faceAttrInfo.cover;
        int i8 = faceAttrInfo.quality;
        boolean z5 = faceAttrInfo.isEyeOpen;
        float f6 = faceAttrInfo.eyeOpenScore;
        boolean z6 = faceAttrInfo.isMouthOpen;
        float f7 = faceAttrInfo.mouthOpenScore;
        boolean z7 = faceAttrInfo.hasBeard;
        float f8 = faceAttrInfo.beardScore;
        float f9 = faceAttrInfo.happyScore;
        float f10 = faceAttrInfo.surpriseScore;
        float f11 = faceAttrInfo.beauty;
        float f12 = faceAttrInfo.faceExpressionScore;
        int i9 = faceAttrInfo.emotion;
        return new vm7(i, i2, f, i3, z, f2, z2, f3, z3, f4, z4, f5, i4, i5, i6, i7, i8, z5, f6, z6, f7, z7, f8, f9, f10, f11, f12, faceAttrInfo.qualityScore, i9, faceAttrInfo.emotionScore, faceAttrInfo.expressionDetail, faceAttrInfo.mouthOpenInnerScore, faceAttrInfo.mouthOpenOuterScore, faceAttrInfo.visMouthRatio, faceAttrInfo.maxPupilCenterOffset, faceAttrInfo.avgPupilCenterOffset, faceAttrInfo.maxPupilEdgeOffset, faceAttrInfo.avgPupilAvgCorner, faceAttrInfo.mouthDownHScore, 0, ModuleType.TYPE_SYSTEM_SETTING);
    }

    public static final zn7 b(FaceInfo faceInfo) {
        Intrinsics.checkNotNullParameter(faceInfo, "info");
        zn7 zn7 = new zn7(0);
        Rect rect = new Rect();
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        zn7.b = rect;
        rect.set(faceInfo.faceRect);
        zn7.c = new Rect(faceInfo.attributeFaceRect);
        zn7.d = new Rect(faceInfo.detectionRect);
        PointF[] pointFArr = faceInfo.facePoints;
        if (pointFArr != null) {
            ArrayList arrayList = new ArrayList(pointFArr.length);
            for (PointF pointF : pointFArr) {
                arrayList.add(new PointF(pointF));
            }
            PointF[] pointFArr2 = (PointF[]) arrayList.toArray(new PointF[0]);
            if (pointFArr2 != null) {
                Intrinsics.checkNotNullParameter(pointFArr2, "<set-?>");
                zn7.e = pointFArr2;
            }
        }
        byte[] bArr = faceInfo.occlusion;
        if (bArr != null) {
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
            if (copyOf != null) {
                zn7.f = copyOf;
            }
        }
        PointF[] pointFArr3 = faceInfo.faceMorePoints;
        if (pointFArr3 != null) {
            ArrayList arrayList2 = new ArrayList(pointFArr3.length);
            for (PointF pointF2 : pointFArr3) {
                arrayList2.add(new PointF(pointF2));
            }
            PointF[] pointFArr4 = (PointF[]) arrayList2.toArray(new PointF[0]);
            if (pointFArr4 != null) {
                Intrinsics.checkNotNullParameter(pointFArr4, "<set-?>");
                zn7.g = pointFArr4;
            }
        }
        zn7.h = faceInfo.id;
        zn7.i = faceInfo.score;
        zn7.j = faceInfo.yaw;
        zn7.k = faceInfo.pitch;
        zn7.l = faceInfo.roll;
        zn7.m = faceInfo.eyeDist;
        zn7.p = faceInfo.factorInside;
        zn7.q = faceInfo.factorBeyond;
        zn7.s = faceInfo.factorRoll;
        zn7.o = faceInfo.factorSingle;
        zn7.n = faceInfo.factorSource;
        zn7.t = faceInfo.factorSpoof;
        zn7.r = faceInfo.factorTiny;
        zn7.u = faceInfo.happyScore;
        zn7.v = faceInfo.surpriseScore;
        zn7.w = faceInfo.age;
        zn7.x = faceInfo.eyeOpenWidth;
        zn7.y = faceInfo.facePixelMean;
        return zn7;
    }
}
