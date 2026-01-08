package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.tbl.exoplayer2.offline.DownloadService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DefaultAiIDPhotoEditor.kt */
/* loaded from: classes10.dex */
public final class k95 extends nk {

    /* compiled from: DefaultAiIDPhotoEditor.kt */
    @SourceDebugExtension({"SMAP\nDefaultAiIDPhotoEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultAiIDPhotoEditor.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/DefaultAiIDPhotoEditor$DefaultAiIDCropInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
    /* loaded from: classes10.dex */
    public static class a extends g40 {
        public final lz4 b;
        public final gy4 c;
        public final vy4 d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e60 e60, lz4 lz4, gy4 gy4) {
            super(e60);
            vy4 vy4;
            Intrinsics.checkNotNullParameter(e60, "aiIDStatus");
            this.b = lz4;
            this.c = gy4;
            uy4 uy4 = lz4.c;
            if (uy4 != null) {
                vy4 = new vy4(uy4.f11025a, uy4.b, uy4.c, uy4.d, uy4.e, null, 480);
            } else {
                vy4 = null;
            }
            this.d = vy4;
        }

        @Override // com.oplus.aiunit.vision.g40
        public final vy4 b() {
            return this.d;
        }
    }

    /* compiled from: DefaultAiIDPhotoEditor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends b60 {
        public final Bitmap b;
        public final Bitmap c;
        public final int[] d;
        public final float[] e;
        public final int f;
        public final int g;
        public final int[] h;
        public final float i;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, Bitmap bitmap2, int[] iArr, float[] fArr, int i, int i2, int[] iArr2, float f) {
            super(new e60(i, i2));
            Intrinsics.checkNotNullParameter(bitmap, DownloadService.KEY_FOREGROUND);
            Intrinsics.checkNotNullParameter(bitmap2, "alphaImg");
            Intrinsics.checkNotNullParameter(iArr, "preCropInfo");
            Intrinsics.checkNotNullParameter(fArr, "faceInfo");
            this.b = bitmap;
            this.c = bitmap2;
            this.d = iArr;
            this.e = fArr;
            this.f = i;
            this.g = i2;
            this.h = iArr2;
            this.i = f;
        }

        @Override // com.oplus.aiunit.vision.b60, com.oplus.aiunit.vision.a4j
        public final void a() {
            boolean z;
            kg8.e("DefaultAiIDPhotoEditor", "[release] DefaultAiIDPortraitInfo", null);
            boolean z2 = true;
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                z = bitmap.isRecycled();
            } else {
                z = true;
            }
            if (!z) {
                bitmap.recycle();
            }
            Bitmap bitmap2 = this.c;
            if (bitmap2 != null) {
                z2 = bitmap2.isRecycled();
            }
            if (!z2) {
                bitmap2.recycle();
            }
        }
    }

    /* compiled from: DefaultAiIDPhotoEditor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends c60 {
        public final wkh b;
        public final Bitmap c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(e60 e60, wkh wkh) {
            super(e60);
            Intrinsics.checkNotNullParameter(e60, "aiIDStatus");
            this.b = wkh;
            this.c = wkh.c;
        }

        @Override // com.oplus.aiunit.vision.c60, com.oplus.aiunit.vision.a4j
        public final void a() {
            kg8.e("DefaultAiIDPhotoEditor", "[release] DefaultAiIDPreCropInfo", null);
            wkh wkh = this.b;
            if (wkh != null) {
                wkh.f11731a = null;
                wkh.b = null;
            }
        }

        @Override // com.oplus.aiunit.vision.c60
        public final Bitmap b() {
            return this.c;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k95(nn7 nn7) {
        super(nn7);
        Intrinsics.checkNotNullParameter(nn7, "portraitGenerator");
    }

    @Override // com.oplus.aiunit.vision.nk
    public final void f() {
        Intrinsics.checkNotNullExpressionValue("IDPhotoSdkV2.0.1", "getSdkVersion(...)");
    }

    @Override // com.oplus.aiunit.vision.nk
    public final d60 g(Bitmap bitmap, g40 g40) {
        int i;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(g40, "cropInfo");
        if (!(g40 instanceof a)) {
            kg8.o("DefaultAiIDPhotoEditor", "[onAdjustForPrint] failed! cropInfo is not DefaultAiIDCropInfo", null);
            return null;
        }
        a aVar = (a) g40;
        lz4 lz4 = aVar.b;
        gy4 gy4 = aVar.c;
        if (lz4 == null || gy4 == null) {
            kg8.o("DefaultAiIDPhotoEditor", "[onAdjustForPrint] failed! croppedPortrait=" + aVar.b + ", cropConfig=" + gy4, null);
            return null;
        }
        try {
            lz4 lz42 = ((a) g40).b;
            Intrinsics.checkNotNull(lz42);
            int i2 = lz42.f6981a;
            lz4 lz43 = ((a) g40).b;
            Intrinsics.checkNotNull(lz43);
            Bitmap b2 = bwi.b(i2, lz43.b, bitmap);
            long j = ((a) g40).c.f;
            if (j > 0) {
                i = w52.e(b2, Bitmap.CompressFormat.JPEG, j, 2);
            } else {
                i = 100;
            }
            kg8.e("DefaultAiIDPhotoEditor", "[onAdjustForPrint] quality=" + i, null);
            Intrinsics.checkNotNull(b2);
            int i3 = ((a) g40).c.g;
            return new d60(b2, i);
        } catch (Exception e) {
            mq1.b("[onAdjustForPrint] failed! IDPhotoSdk error! e=", e, "DefaultAiIDPhotoEditor", null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.nk
    public final g40 h(c60 c60, gy4 gy4) {
        Intrinsics.checkNotNullParameter(c60, "preCropInfo");
        Intrinsics.checkNotNullParameter(gy4, "cropConfig");
        if (!(c60 instanceof c)) {
            kg8.o("DefaultAiIDPhotoEditor", "[onRenderBackgroundAndCrop] failed! portraitInfo is not DefaultAiIDPreCropInfo", null);
            return new g40(x7i.e());
        }
        wkh wkh = ((c) c60).b;
        if (wkh == null || wkh.d <= 0) {
            kg8.o("DefaultAiIDPhotoEditor", "[onRenderBackgroundAndCrop] failed! preCroppedPortrait invalid", null);
            return new g40(x7i.e());
        }
        try {
            lz4 a2 = w7a.a(gy4.c, ((c) c60).b);
            return new a(new e60(a2.d, a2.e), a2, gy4);
        } catch (Exception e) {
            kg8.o("DefaultAiIDPhotoEditor", "[onRenderBackgroundAndCrop] failed! IDPhotoSdk error! e=" + e, null);
            return new g40(x7i.e());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0103  */
    @Override // com.oplus.aiunit.vision.nk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.b60 i(android.graphics.Bitmap r12, java.util.Map<java.lang.String, java.lang.String> r13) {
        /*
        // Method dump skipped, instructions count: 303
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k95.i(android.graphics.Bitmap, java.util.Map):com.oplus.aiunit.vision.b60");
    }

    @Override // com.oplus.aiunit.vision.nk
    public final c60 j(b60 b60) {
        boolean z;
        Intrinsics.checkNotNullParameter(b60, "portraitInfo");
        if (!(b60 instanceof b)) {
            kg8.o("DefaultAiIDPhotoEditor", "[onPreCrop] failed! portraitInfo is not DefaultAiIDPortraitInfo", null);
            return new c60(x7i.e());
        }
        b bVar = (b) b60;
        Bitmap bitmap = bVar.c;
        boolean z2 = true;
        if (bitmap != null) {
            z = bitmap.isRecycled();
        } else {
            z = true;
        }
        Bitmap bitmap2 = bVar.c;
        Bitmap bitmap3 = bVar.b;
        if (!z) {
            if (bitmap3 != null) {
                z2 = bitmap3.isRecycled();
            }
            if (!z2) {
                try {
                    wkh b2 = w7a.b(bitmap3, bitmap2, bVar.e, bVar.f, bVar.g);
                    return new c(new e60(b2.h, b2.i), b2);
                } catch (Exception e) {
                    kg8.o("DefaultAiIDPhotoEditor", "[onPreCrop] failed! IDPhotoSdk error! e=" + e, null);
                    return new c60(x7i.e());
                }
            }
        }
        kg8.o("DefaultAiIDPhotoEditor", "[onPreCrop] foreground or alphaImg is invalid! cannot preCrop", null);
        bitmap2.recycle();
        bitmap3.recycle();
        return new c60(x7i.e());
    }
}
