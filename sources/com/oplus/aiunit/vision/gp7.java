package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.faceapi.FaceAttribute;
import com.oplus.faceapi.FaceVerify;
import com.oplus.faceapi.model.FaceAttrInfo;
import com.oplus.facedetectionapi.model.FaceInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FaceScoreCalculator.kt */
/* loaded from: classes9.dex */
public final class gp7 implements AutoCloseable {

    /* compiled from: FaceScoreCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calcExpressionParams: isLoaded = false";
        }
    }

    /* compiled from: FaceScoreCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $faceInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(y15 y15) {
            super(0);
            this.$faceInfo = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calcExpressionParams: faceLandmark = " + this.$faceInfo.u + " , faceLandmarkVisible = " + this.$faceInfo.v;
        }
    }

    /* compiled from: FaceScoreCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $faceInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(y15 y15) {
            super(0);
            this.$faceInfo = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("calcExpressionParams: faceLandmark size = ");
            PointF[] pointFArr = this.$faceInfo.u;
            Integer num = null;
            sb.append(pointFArr != null ? Integer.valueOf(pointFArr.length) : null);
            sb.append(" , faceLandmarkVisible size = ");
            byte[] bArr = this.$faceInfo.v;
            if (bArr != null) {
                num = Integer.valueOf(bArr.length);
            }
            sb.append(num);
            return sb.toString();
        }
    }

    /* compiled from: FaceScoreCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getDeserializeFeature: isLoaded = false";
        }
    }

    /* compiled from: FaceScoreCalculator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getDeserializeFeature: feature is empty";
        }
    }

    public final vm7 a(y15 y15) {
        Integer num;
        Intrinsics.checkNotNullParameter(y15, "faceInfo");
        if (!x15.m()) {
            kg8.H("FaceScoreCalculator", 3, a.INSTANCE);
            return new vm7(0, 0, 0.0f, 0, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, 0, 0, 0, 0, 0, false, 0.0f, false, 0.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1, 511);
        }
        PointF[] pointFArr = y15.u;
        if (pointFArr == null || y15.v == null) {
            kg8.H("FaceScoreCalculator", 3, new b(y15));
            return new vm7(0, 0, 0.0f, 0, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, 0, 0, 0, 0, 0, false, 0.0f, false, 0.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1, 511);
        }
        Integer valueOf = Integer.valueOf(pointFArr.length);
        byte[] bArr = y15.v;
        if (bArr != null) {
            num = Integer.valueOf(bArr.length);
        } else {
            num = null;
        }
        if (!Intrinsics.areEqual(valueOf, num)) {
            kg8.H("FaceScoreCalculator", 3, new c(y15));
            return new vm7(0, 0, 0.0f, 0, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, 0, 0, 0, 0, 0, false, 0.0f, false, 0.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1, 511);
        }
        FaceInfo faceInfo = new FaceInfo();
        faceInfo.faceMorePoints = y15.u;
        faceInfo.occlusion = y15.v;
        FaceAttrInfo expressionPara = FaceAttribute.expressionPara(faceInfo);
        Intrinsics.checkNotNull(expressionPara);
        return jn7.a(expressionPara);
    }

    public final float[] c(byte[] bArr) {
        boolean z;
        Intrinsics.checkNotNullParameter(bArr, "feature");
        if (!x15.m()) {
            kg8.H("FaceScoreCalculator", 3, d.INSTANCE);
            return new float[0];
        }
        if (bArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.H("FaceScoreCalculator", 3, e.INSTANCE);
            return new float[0];
        }
        float[] deserializeFeature = FaceVerify.getDeserializeFeature(bArr);
        if (deserializeFeature == null) {
            return new float[0];
        }
        return deserializeFeature;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
