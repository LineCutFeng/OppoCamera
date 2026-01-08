package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.gallery.pictureeditorpage.app.preview.section.CropPosition;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrImageStack.kt */
/* loaded from: classes10.dex */
public final class as9 extends xl7<gr9, vr9> {
    public final String d = "LocalHdrStack";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public as9(Context context) {
        super(context, "localhdr_");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.op
    public final String h() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.op
    public final Object i(Object obj, Object obj2) {
        Object obj3;
        gr9 gr9 = (gr9) obj;
        vr9 vr9 = (vr9) obj2;
        Intrinsics.checkNotNullParameter(vr9, "saveEntry");
        if (gr9 == null) {
            String str = vr9.b;
            try {
                Result.Companion companion = Result.Companion;
                long currentTimeMillis = System.currentTimeMillis();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ALPHA_8;
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                kg8.e("LocalHdrStack", "[loadAlpha8Bitmap] cost time:" + (System.currentTimeMillis() - currentTimeMillis) + ", bitmap:" + decodeFile, null);
                obj3 = Result.m99constructorimpl(decodeFile);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj3 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj3);
            if (r0 != null) {
                kg8.o("LocalHdrStack", "[loadAlpha8Bitmap] error", r0);
            }
            if (Result.m105isFailureimpl(obj3)) {
                obj3 = null;
            }
            Bitmap bitmap = (Bitmap) obj3;
            if (bitmap == null) {
                kg8.o("LocalHdrStack", "[loadEntry] error, because can't load gray bitmap", null);
                return null;
            }
            gr9 gr92 = new gr9(new up9(bitmap, vr9.c));
            CropPosition cropPosition = vr9.f11381a;
            Intrinsics.checkNotNullParameter(cropPosition, "<set-?>");
            gr92.h = cropPosition;
            gr92.g.set(vr9.d);
            gr9 = gr92;
        }
        return gr9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.op
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object j(java.lang.Object r9, java.lang.Object r10) {
        /*
            r8 = this;
            com.oplus.aiunit.vision.gr9 r9 = (com.oplus.aiunit.vision.gr9) r9
            com.oplus.aiunit.vision.vr9 r10 = (com.oplus.aiunit.vision.vr9) r10
            kotlin.Lazy r8 = r8.b
            java.lang.String r10 = "LocalHdrStack"
            r0 = 0
            if (r9 == 0) goto L_0x00a9
            com.oplus.aiunit.vision.up9 r1 = r9.f4714a
            if (r1 != 0) goto L_0x0011
            goto L_0x00a9
        L_0x0011:
            android.graphics.Bitmap r2 = r1.f10921a
            java.lang.String r3 = "[saveAlpha8Bitmap] cost time:"
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0070
            long r4 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0070
            java.lang.Object r8 = r8.getValue()     // Catch: all -> 0x0070
            com.oplus.aiunit.vision.ex7 r8 = (com.oplus.aiunit.vision.ex7) r8     // Catch: all -> 0x0070
            java.lang.String r8 = r8.d()     // Catch: all -> 0x0070
            com.oplus.aiunit.vision.pv7.i(r8)     // Catch: all -> 0x0070
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: all -> 0x0070
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: all -> 0x0070
            java.io.File r7 = new java.io.File     // Catch: all -> 0x0070
            r7.<init>(r8)     // Catch: all -> 0x0070
            r6.<init>(r7)     // Catch: all -> 0x0070
            com.oplus.aiunit.vision.ihe r7 = com.oplus.aiunit.vision.ihe.f5501a     // Catch: all -> 0x004a
            r7.getClass()     // Catch: all -> 0x004a
            boolean r2 = com.oplus.aiunit.vision.ihe.b(r2, r6)     // Catch: all -> 0x004a
            if (r2 != 0) goto L_0x004c
            java.lang.String r8 = "[saveAlpha8Bitmap] error ,compressAlpha8Bitmap return false"
            com.oplus.aiunit.vision.kg8.o(r10, r8, r0)     // Catch: all -> 0x004a
            kotlin.io.CloseableKt.closeFinally(r6, r0)     // Catch: all -> 0x0070
            r8 = r0
            goto L_0x008f
        L_0x004a:
            r8 = move-exception
            goto L_0x006a
        L_0x004c:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x004a
            kotlin.io.CloseableKt.closeFinally(r6, r0)     // Catch: all -> 0x0070
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x0070
            r2.<init>(r3)     // Catch: all -> 0x0070
            long r6 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0070
            long r6 = r6 - r4
            r2.append(r6)     // Catch: all -> 0x0070
            java.lang.String r2 = r2.toString()     // Catch: all -> 0x0070
            com.oplus.aiunit.vision.kg8.e(r10, r2, r0)     // Catch: all -> 0x0070
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)     // Catch: all -> 0x0070
            goto L_0x007b
        L_0x006a:
            throw r8     // Catch: all -> 0x006b
        L_0x006b:
            r2 = move-exception
            kotlin.io.CloseableKt.closeFinally(r6, r8)     // Catch: all -> 0x0070
            throw r2     // Catch: all -> 0x0070
        L_0x0070:
            r8 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
        L_0x007b:
            java.lang.Throwable r2 = kotlin.Result.m102exceptionOrNullimpl(r8)
            if (r2 == 0) goto L_0x0086
            java.lang.String r3 = "[saveAlpha8Bitmap] error"
            com.oplus.aiunit.vision.kg8.o(r10, r3, r2)
        L_0x0086:
            boolean r10 = kotlin.Result.m105isFailureimpl(r8)
            if (r10 == 0) goto L_0x008d
            r8 = r0
        L_0x008d:
            java.lang.String r8 = (java.lang.String) r8
        L_0x008f:
            if (r8 != 0) goto L_0x0092
            goto L_0x00bd
        L_0x0092:
            com.oplus.gallery.pictureeditorpage.app.preview.section.CropPosition r10 = r9.h
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.graphics.Rect r9 = r9.g
            r0.set(r9)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            com.oplus.aiunit.vision.vr9 r9 = new com.oplus.aiunit.vision.vr9
            com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack r1 = r1.b
            r9.<init>(r10, r8, r1, r0)
            r0 = r9
            goto L_0x00bd
        L_0x00a9:
            java.lang.String r9 = "[saveEntry] unSupport edit."
            com.oplus.aiunit.vision.kg8.e(r10, r9, r0)
            java.lang.Object r8 = r8.getValue()
            com.oplus.aiunit.vision.ex7 r8 = (com.oplus.aiunit.vision.ex7) r8
            java.lang.String r8 = r8.d()
            java.lang.String r9 = "getCurrentFilePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
        L_0x00bd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.as9.j(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
