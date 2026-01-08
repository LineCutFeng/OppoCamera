package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.framework.editingability.codec.CodecType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: ImageSoftwareDecoderImpl.kt */
@SourceDebugExtension({"SMAP\nImageSoftwareDecoderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSoftwareDecoderImpl.kt\ncom/oplus/gallery/framework/editingability/codec/image/ImageSoftwareDecoderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n1#2:150\n*E\n"})
/* loaded from: classes9.dex */
public final class txa extends fsa {
    public final String h = "Codec#ImageSoftwareDecoderImpl";
    public BitmapFactory.Options i;
    public int j;
    public boolean k;

    /* compiled from: ImageSoftwareDecoderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $limitLength;
        final /* synthetic */ BitmapFactory.Options $opts;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BitmapFactory.Options options, int i) {
            super(0);
            this.$opts = options;
            this.$limitLength = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "assembleSampleSize, source(w*h):" + this.$opts.outWidth + '*' + this.$opts.outHeight + " limitLength:" + this.$limitLength + " sampleSize:" + this.$opts.inSampleSize;
        }
    }

    /* compiled from: ImageSoftwareDecoderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $limitLength;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$limitLength = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resizeBitmap, limitLength=" + this.$limitLength;
        }
    }

    /* compiled from: ImageSoftwareDecoderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $limitLength;
        final /* synthetic */ txa this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Bitmap bitmap, int i, txa txa) {
            super(0);
            this.$bitmap = bitmap;
            this.$limitLength = i;
            this.this$0 = txa;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            Bitmap bitmap = this.$bitmap;
            int i = this.$limitLength;
            return oxa.b(bitmap, i, i, this.this$0.k);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public txa(String str, int i, int i2, float f) {
        super(str, i, i2, f);
        Intrinsics.checkNotNullParameter(str, Downloads.Impl.COLUMN_MIME_TYPE);
        CodecType codecType = CodecType.SOFTWARE;
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final void a() {
        BitmapFactory.Options options = this.f.c;
        if (options == null) {
            options = new BitmapFactory.Options();
        }
        Bitmap.Config config = a74.f1812a;
        options.inPreferredConfig = a74.f1812a;
        this.i = options;
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final void e() {
        float f;
        BitmapFactory.Options options = this.i;
        if (options != null) {
            r64 r64 = this.f;
            int i = r64.e;
            if (i <= 0) {
                i = options.outWidth;
            }
            int i2 = r64.f;
            if (i2 <= 0) {
                i2 = options.outHeight;
            }
            int coerceAtLeast = RangesKt.coerceAtLeast(i, i2);
            this.j = coerceAtLeast;
            this.k = this.f.d;
            int a2 = oxa.a(this.b, options.outWidth, options.outHeight, this.c, coerceAtLeast, this.d);
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            boolean z = this.k;
            int i5 = 1;
            if (a2 <= 0 || a2 <= 0) {
                f96.f(kg8.f6299a, "Codec#ImageResizeUtil", lxa.INSTANCE);
            } else {
                float f2 = (float) a2;
                float f3 = ((float) i3) / f2;
                float f4 = ((float) i4) / f2;
                if (z) {
                    f = RangesKt.coerceAtMost(f3, f4);
                } else {
                    f = RangesKt.coerceAtLeast(f3, f4);
                }
                int floor = (int) Math.floor((double) RangesKt.coerceAtMost(f, RangesKt.coerceAtLeast(f3, f4)));
                if (floor > 1) {
                    i5 = tgc.w(floor);
                    int i6 = i5 >> 1;
                    if (Math.abs(floor - i6) <= Math.abs(i5 - floor)) {
                        i5 = i6;
                    }
                }
            }
            options.inSampleSize = i5;
            f96.e(kg8.f6299a, this.h, new a(options, a2));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0065, code lost:
        if (r6 == null) goto L_0x0067;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.fsa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap f(boolean r11) {
        /*
            r10 = this;
            android.graphics.BitmapFactory$Options r0 = r10.i
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            com.oplus.aiunit.vision.b95 r2 = r10.e
            java.lang.String r3 = r10.h
            java.lang.String r4 = r10.f4263a
            r5 = 0
            if (r2 == 0) goto L_0x0067
            android.os.ParcelFileDescriptor r2 = r2.f2266a
            if (r2 == 0) goto L_0x0067
            java.io.FileDescriptor r2 = r2.getFileDescriptor()
            if (r2 == 0) goto L_0x0067
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: all -> 0x0046
            if (r11 != 0) goto L_0x0038
            boolean r6 = com.oplus.aiunit.vision.a74.a(r4)     // Catch: all -> 0x0046
            if (r6 == 0) goto L_0x0038
            android.graphics.BitmapRegionDecoder r2 = android.graphics.BitmapRegionDecoder.newInstance(r2, r5)     // Catch: all -> 0x0046
            android.graphics.Rect r6 = new android.graphics.Rect     // Catch: all -> 0x0046
            int r7 = r0.outWidth     // Catch: all -> 0x0046
            int r8 = r0.outHeight     // Catch: all -> 0x0046
            r6.<init>(r5, r5, r7, r8)     // Catch: all -> 0x0046
            android.graphics.Bitmap r6 = r2.decodeRegion(r6, r0)     // Catch: all -> 0x0046
            r2.recycle()     // Catch: all -> 0x0044
            goto L_0x003d
        L_0x0038:
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeFileDescriptor(r2, r1, r0)     // Catch: all -> 0x0046
            r6 = r2
        L_0x003d:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0044
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x0044
            goto L_0x0052
        L_0x0044:
            r2 = move-exception
            goto L_0x0048
        L_0x0046:
            r2 = move-exception
            r6 = r1
        L_0x0048:
            kotlin.Result$Companion r7 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x0052:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r2)
            if (r7 == 0) goto L_0x0062
            com.oplus.aiunit.vision.kg8 r8 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.vxa r9 = new com.oplus.aiunit.vision.vxa
            r9.<init>(r7)
            com.oplus.aiunit.vision.f96.b(r8, r3, r9)
        L_0x0062:
            kotlin.Result.m98boximpl(r2)
            if (r6 != 0) goto L_0x00be
        L_0x0067:
            com.oplus.aiunit.vision.b95 r10 = r10.e
            if (r10 == 0) goto L_0x00bd
            java.lang.String r10 = r10.b
            if (r10 == 0) goto L_0x00bd
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x009c
            if (r11 != 0) goto L_0x008e
            boolean r11 = com.oplus.aiunit.vision.a74.a(r4)     // Catch: all -> 0x009c
            if (r11 == 0) goto L_0x008e
            android.graphics.BitmapRegionDecoder r10 = android.graphics.BitmapRegionDecoder.newInstance(r10, r5)     // Catch: all -> 0x009c
            android.graphics.Rect r11 = new android.graphics.Rect     // Catch: all -> 0x009c
            int r2 = r0.outWidth     // Catch: all -> 0x009c
            int r4 = r0.outHeight     // Catch: all -> 0x009c
            r11.<init>(r5, r5, r2, r4)     // Catch: all -> 0x009c
            android.graphics.Bitmap r11 = r10.decodeRegion(r11, r0)     // Catch: all -> 0x009c
            r10.recycle()     // Catch: all -> 0x009a
            goto L_0x0093
        L_0x008e:
            android.graphics.Bitmap r10 = android.graphics.BitmapFactory.decodeFile(r10, r0)     // Catch: all -> 0x009c
            r11 = r10
        L_0x0093:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: all -> 0x009a
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)     // Catch: all -> 0x009a
            goto L_0x00a8
        L_0x009a:
            r10 = move-exception
            goto L_0x009e
        L_0x009c:
            r10 = move-exception
            r11 = r1
        L_0x009e:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)
        L_0x00a8:
            r6 = r11
            java.lang.Throwable r11 = kotlin.Result.m102exceptionOrNullimpl(r10)
            if (r11 == 0) goto L_0x00b9
            com.oplus.aiunit.vision.kg8 r2 = com.oplus.aiunit.vision.kg8.f6299a
            com.oplus.aiunit.vision.uxa r4 = new com.oplus.aiunit.vision.uxa
            r4.<init>(r11)
            com.oplus.aiunit.vision.f96.b(r2, r3, r4)
        L_0x00b9:
            kotlin.Result.m98boximpl(r10)
            goto L_0x00be
        L_0x00bd:
            r6 = r1
        L_0x00be:
            if (r6 == 0) goto L_0x00e0
            android.graphics.Bitmap$Config r10 = r0.inPreferredConfig
            java.lang.String r11 = "inPreferredConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)
            java.lang.String r11 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r11)
            java.lang.String r11 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r11)
            android.graphics.Bitmap$Config r11 = r6.getConfig()
            if (r11 != r10) goto L_0x00d9
            r1 = r6
            goto L_0x00e0
        L_0x00d9:
            android.graphics.Bitmap r1 = r6.copy(r10, r5)
            r6.recycle()
        L_0x00e0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.txa.f(boolean):android.graphics.Bitmap");
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final void g() {
        BitmapFactory.Options options = this.i;
        if (options != null) {
            options.inJustDecodeBounds = true;
            f(true);
            options.inJustDecodeBounds = false;
        }
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final String k() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.fsa
    public final Bitmap l(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (h01.c()) {
            bitmap.setGainmap(null);
        }
        int a2 = oxa.a(i(), bitmap.getWidth(), bitmap.getHeight(), h(), this.j, j());
        f96.e(kg8.f6299a, this.h, new b(a2));
        return (Bitmap) qi8.b("resizeBitmap", new c(bitmap, a2, this));
    }
}
