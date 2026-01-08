package com.oplus.aiuint.open.bestface;

import android.graphics.Bitmap;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoBestFaceClient.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoBestFaceClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoBestFaceClient.kt\ncom/oplus/aiuint/open/bestface/GroupPhotoBestFaceClient$faceDetector$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,167:1\n2634#2:168\n1#3:169\n13644#4,3:170\n*S KotlinDebug\n*F\n+ 1 GroupPhotoBestFaceClient.kt\ncom/oplus/aiuint/open/bestface/GroupPhotoBestFaceClient$faceDetector$1\n*L\n64#1:168\n64#1:169\n84#1:170,3\n*E\n"})
/* loaded from: classes6.dex */
public final class GroupPhotoBestFaceClient$faceDetector$1 implements AIConnector.Action<List<GroupPhotoFeature>> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ String $imageTag;
    public final /* synthetic */ String $isBaseImage;
    public final /* synthetic */ GroupPhotoOrientation $orientation;
    public final /* synthetic */ GroupPhotoBestFaceClient this$0;

    public GroupPhotoBestFaceClient$faceDetector$1(Bitmap bitmap, GroupPhotoBestFaceClient groupPhotoBestFaceClient, String str, String str2, GroupPhotoOrientation groupPhotoOrientation) {
        this.$bitmap = bitmap;
        this.this$0 = groupPhotoBestFaceClient;
        this.$isBaseImage = str;
        this.$imageTag = str2;
        this.$orientation = groupPhotoOrientation;
    }

    /* access modifiers changed from: private */
    public static final boolean run$lambda$10$lambda$9(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public List<GroupPhotoFeature> failure(ErrorCode errorCode, String str) {
        return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0058, code lost:
        if (java.lang.Integer.min(r1.width(), r1.height()) < 80) goto L_0x005a;
     */
    @Override // com.oplus.aiunit.core.AIConnector.Action
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature> run() {
        /*
            r13 = this;
            android.graphics.Bitmap r0 = r13.$bitmap
            com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient r1 = r13.this$0
            com.oplus.aiunit.core.base.FrameDetector r1 = com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient.access$getDetector(r1)
            java.lang.String r2 = "null cannot be cast to non-null type com.oplus.aiuint.open.bestface.GroupPhotoBestFaceDetector"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            com.oplus.aiuint.open.bestface.GroupPhotoBestFaceDetector r1 = (com.oplus.aiuint.open.bestface.GroupPhotoBestFaceDetector) r1
            java.lang.String r2 = r13.$isBaseImage
            java.lang.String r3 = r13.$imageTag
            com.oplus.aiuint.open.bestface.GroupPhotoOrientation r4 = r13.$orientation
            java.util.List r0 = r1.faceDetector(r0, r2, r3, r4)
            android.graphics.Bitmap r9 = r13.$bitmap
            com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient r13 = r13.this$0
            java.util.Iterator r10 = r0.iterator()
        L_0x0021:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L_0x008f
            java.lang.Object r1 = r10.next()
            r11 = r1
            com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature r11 = (com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature) r11
            android.graphics.Rect r1 = r11.getFaceRect()
            r12 = 0
            if (r1 == 0) goto L_0x005a
            java.lang.String r2 = com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient.access$getTAG(r13)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "rect: "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            com.oplus.aiunit.core.utils.AILog.d(r2, r3)
            int r2 = r1.width()
            int r3 = r1.height()
            int r2 = java.lang.Integer.min(r2, r3)
            r3 = 80
            if (r2 >= r3) goto L_0x005b
        L_0x005a:
            r1 = r12
        L_0x005b:
            r11.setFaceRect(r1)
            android.graphics.Rect r2 = r11.getFaceRect()
            if (r2 == 0) goto L_0x0072
            com.oplus.aiuint.open.bestface.plugin.GroupPhotoUtil r1 = com.oplus.aiuint.open.bestface.plugin.GroupPhotoUtil.INSTANCE
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 28
            r8 = 0
            r3 = r9
            android.graphics.Rect r1 = com.oplus.aiuint.open.bestface.plugin.GroupPhotoUtil.outScaleFaceRect$default(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x0073
        L_0x0072:
            r1 = r12
        L_0x0073:
            r11.setFaceRect(r1)
            android.graphics.PointF[] r1 = r11.getFacePoints()
            if (r1 == 0) goto L_0x008b
            android.graphics.Rect r2 = r11.getFaceRect()
            if (r2 == 0) goto L_0x008a
            com.oplus.aiuint.open.bestface.plugin.GroupPhotoUtil r3 = com.oplus.aiuint.open.bestface.plugin.GroupPhotoUtil.INSTANCE
            android.graphics.PointF[] r12 = r3.scalePoint(r1, r2)
            if (r12 != 0) goto L_0x008b
        L_0x008a:
            r12 = r1
        L_0x008b:
            r11.setFacePoints(r12)
            goto L_0x0021
        L_0x008f:
            com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient$faceDetector$1$run$2$1 r13 = com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient$faceDetector$1$run$2$1.INSTANCE
            com.oplus.aiunit.vision.za9 r1 = new com.oplus.aiunit.vision.za9
            r2 = 0
            r1.<init>(r13, r2)
            r0.removeIf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiuint.open.bestface.GroupPhotoBestFaceClient$faceDetector$1.run():java.util.List");
    }
}
