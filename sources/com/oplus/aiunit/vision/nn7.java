package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FaceDetectPortraitGeneratorWrapper.kt */
@SourceDebugExtension({"SMAP\nFaceDetectPortraitGeneratorWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceDetectPortraitGeneratorWrapper.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/FaceDetectPortraitGeneratorWrapper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,112:1\n29#2:113\n81#3:114\n*S KotlinDebug\n*F\n+ 1 FaceDetectPortraitGeneratorWrapper.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/FaceDetectPortraitGeneratorWrapper\n*L\n40#1:113\n40#1:114\n*E\n"})
/* loaded from: classes10.dex */
public final class nn7 implements s2a {

    /* renamed from: a  reason: collision with root package name */
    public final s2a f7666a;

    /* compiled from: FaceDetectPortraitGeneratorWrapper.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.FaceDetectPortraitGeneratorWrapper", f = "FaceDetectPortraitGeneratorWrapper.kt", i = {1, 1, 1}, l = {69, 73}, m = "generateInternal", n = {"originBitmap", "cropPositionInfo", "cropBitmap"}, s = {"L$0", "L$1", "L$2"})
    /* loaded from: classes10.dex */
    public static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ nn7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(nn7 nn7, Continuation<? super a> continuation) {
            super(continuation);
            this.this$0 = nn7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.b(null, null, null, this);
        }
    }

    public nn7(ip3 ip3) {
        Intrinsics.checkNotNullParameter(ip3, "portraitGenerator");
        this.f7666a = ip3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.s2a
    public final Object a(Bitmap bitmap, String str, ContinuationImpl continuationImpl) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        List<Rect> list;
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(faa.class);
        } else {
            autoCloseable = th;
        }
        faa faa = (faa) autoCloseable;
        if (faa != null) {
            try {
                faa = faa.D6();
                list = faa.G7(bitmap).f8137a;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            list = th;
        }
        n4c.a(currentTimeMillis, new StringBuilder("[generate] startFaceDetectTime cost="), "FaceDetectPortraitGeneratorWrapper");
        List<Rect> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        s2a s2a = this.f7666a;
        if (z) {
            kg8.K("FaceDetectPortraitGeneratorWrapper", "[generate] no face, commit to cloud to check again", th);
            return s2a.a(bitmap, str, continuationImpl);
        } else if (list.size() > 1) {
            kg8.K("FaceDetectPortraitGeneratorWrapper", "[generate] has many faces, size=" + list.size() + ", commit to cloud to check again", th);
            return s2a.a(bitmap, str, continuationImpl);
        } else {
            Rect rect = list.get(0);
            kg8.e("FaceDetectPortraitGeneratorWrapper", "has face rect=" + rect, th);
            return b(bitmap, str, rect, continuationImpl);
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : 0x00ec: IGET  (r2v3 int A[REMOVE]) = (r4v3 android.graphics.Rect) android.graphics.Rect.left int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x00f6: IGET  (r3v1 int A[REMOVE]) = (r4v3 android.graphics.Rect) android.graphics.Rect.top int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x00fe: IGET  (r3v2 int A[REMOVE]) = (r4v3 android.graphics.Rect) android.graphics.Rect.right int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x0106: IGET  (r2v5 int A[REMOVE]) = (r4v3 android.graphics.Rect) android.graphics.Rect.bottom int)] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00dc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(android.graphics.Bitmap r19, java.lang.String r20, android.graphics.Rect r21, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, java.lang.String>> r22) {
        /*
        // Method dump skipped, instructions count: 295
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nn7.b(android.graphics.Bitmap, java.lang.String, android.graphics.Rect, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
