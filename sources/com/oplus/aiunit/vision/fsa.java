package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import com.android.providers.downloads.Downloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: IDecoder.kt */
/* loaded from: classes9.dex */
public abstract class fsa implements i8a<b95, a95> {
    public static final r64 g = new r64(0);

    /* renamed from: a  reason: collision with root package name */
    public final String f4263a;
    public final float b;
    public final int c;
    public final int d;
    public b95 e;
    public r64 f = g;

    /* compiled from: IDecoder.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ r64 $info;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(r64 r64) {
            super(0);
            this.$info = r64;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "configure, codec info: " + this.$info;
        }
    }

    /* compiled from: IDecoder.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $sampleBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap) {
            super(0);
            this.$sampleBitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("decode, sample(w*h): ");
            mqa.a(this.$sampleBitmap, sb, " * ");
            sb.append(this.$sampleBitmap.getHeight());
            return sb.toString();
        }
    }

    /* compiled from: IDecoder.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $resizeBitmap;
        final /* synthetic */ Bitmap $sampleBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Bitmap bitmap, Bitmap bitmap2) {
            super(0);
            this.$resizeBitmap = bitmap;
            this.$sampleBitmap = bitmap2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("decode, resize(w*h): ");
            Bitmap bitmap = this.$resizeBitmap;
            Integer num = null;
            sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
            sb.append(" * ");
            Bitmap bitmap2 = this.$resizeBitmap;
            if (bitmap2 != null) {
                num = Integer.valueOf(bitmap2.getHeight());
            }
            sb.append(num);
            sb.append(" sample: ");
            sb.append(this.$sampleBitmap.isRecycled());
            return sb.toString();
        }
    }

    public fsa(String str, int i, int i2, float f) {
        Intrinsics.checkNotNullParameter(str, Downloads.Impl.COLUMN_MIME_TYPE);
        this.f4263a = str;
        this.b = f;
        this.c = i;
        this.d = i2;
    }

    public abstract void a();

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x003c  */
    @Override // com.oplus.aiunit.vision.i8a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.a95 b() {
        /*
            r4 = this;
            com.oplus.aiunit.vision.b95 r0 = r4.e
            r1 = 0
            if (r0 != 0) goto L_0x0011
            com.oplus.aiunit.vision.kg8 r0 = com.oplus.aiunit.vision.kg8.f6299a
            java.lang.String r2 = r4.k()
            com.oplus.aiunit.vision.gsa r3 = com.oplus.aiunit.vision.gsa.INSTANCE
            com.oplus.aiunit.vision.f96.b(r0, r2, r3)
            goto L_0x0031
        L_0x0011:
            android.os.ParcelFileDescriptor r2 = r0.f2266a
            r3 = 1
            if (r2 != 0) goto L_0x0032
            java.lang.String r0 = r0.b
            if (r0 == 0) goto L_0x0023
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0021
            goto L_0x0023
        L_0x0021:
            r0 = r1
            goto L_0x0024
        L_0x0023:
            r0 = r3
        L_0x0024:
            if (r0 == 0) goto L_0x0032
            com.oplus.aiunit.vision.kg8 r0 = com.oplus.aiunit.vision.kg8.f6299a
            java.lang.String r2 = r4.k()
            com.oplus.aiunit.vision.hsa r3 = com.oplus.aiunit.vision.hsa.INSTANCE
            com.oplus.aiunit.vision.f96.b(r0, r2, r3)
        L_0x0031:
            r3 = r1
        L_0x0032:
            r0 = 7
            r2 = 0
            if (r3 != 0) goto L_0x003c
            com.oplus.aiunit.vision.a95 r4 = new com.oplus.aiunit.vision.a95
            r4.<init>(r2, r0)
            goto L_0x0075
        L_0x003c:
            r4.a()
            r4.g()
            r4.e()
            android.graphics.Bitmap r1 = r4.f(r1)
            if (r1 != 0) goto L_0x0051
            com.oplus.aiunit.vision.a95 r4 = new com.oplus.aiunit.vision.a95
            r4.<init>(r2, r0)
            goto L_0x0075
        L_0x0051:
            com.oplus.aiunit.vision.kg8 r0 = com.oplus.aiunit.vision.kg8.f6299a
            java.lang.String r2 = r4.k()
            com.oplus.aiunit.vision.fsa$b r3 = new com.oplus.aiunit.vision.fsa$b
            r3.<init>(r1)
            com.oplus.aiunit.vision.f96.a(r0, r2, r3)
            android.graphics.Bitmap r2 = r4.l(r1)
            java.lang.String r4 = r4.k()
            com.oplus.aiunit.vision.fsa$c r3 = new com.oplus.aiunit.vision.fsa$c
            r3.<init>(r2, r1)
            com.oplus.aiunit.vision.f96.a(r0, r4, r3)
            com.oplus.aiunit.vision.a95 r4 = new com.oplus.aiunit.vision.a95
            r0 = 6
            r4.<init>(r2, r0)
        L_0x0075:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fsa.b():com.oplus.aiunit.vision.a95");
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void c(r64 r64) {
        Intrinsics.checkNotNullParameter(r64, "info");
        this.f = r64;
        f96.a(kg8.f6299a, k(), new a(r64));
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void d(b95 b95) {
        Intrinsics.checkNotNullParameter(b95, "source");
        this.e = b95;
    }

    public abstract void e();

    public abstract Bitmap f(boolean z);

    public abstract void g();

    public final int h() {
        return this.c;
    }

    public final float i() {
        return this.b;
    }

    public final int j() {
        return this.d;
    }

    public abstract String k();

    public abstract Bitmap l(Bitmap bitmap);

    @Override // com.oplus.aiunit.vision.i8a
    public final void stop() {
        ParcelFileDescriptor parcelFileDescriptor;
        b95 b95 = this.e;
        if (!(b95 == null || (parcelFileDescriptor = b95.f2266a) == null)) {
            parcelFileDescriptor.close();
        }
        this.e = null;
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void release() {
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void reset() {
    }

    @Override // com.oplus.aiunit.vision.i8a
    public final void start() {
    }
}
