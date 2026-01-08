package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapRegionDecoder.kt */
/* loaded from: classes10.dex */
public final class g52 implements qja {

    /* renamed from: a  reason: collision with root package name */
    public final uke f4422a;
    public int b;
    public int c;
    public ad2 d;
    public int e;
    public int f;

    /* compiled from: BitmapRegionDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ BitmapFactory.Options $options;
        final /* synthetic */ Rect $rect;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Rect rect, BitmapFactory.Options options, long j) {
            super(0);
            this.$rect = rect;
            this.$options = options;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("decodeRegion. rect=");
            sb.append(this.$rect);
            sb.append(", inSampleSize=");
            BitmapFactory.Options options = this.$options;
            sb.append(options != null ? Integer.valueOf(options.inSampleSize) : null);
            sb.append(", consume=");
            return gg8.a(System.currentTimeMillis(), this.$time, sb);
        }
    }

    public g52(FileDescriptor fileDescriptor) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        this.f4422a = kni.a(fileDescriptor);
    }

    @Override // com.oplus.aiunit.vision.qja
    public final String a() {
        return "BitmapRegionDecoder";
    }

    @Override // com.oplus.aiunit.vision.qja
    public final void b() {
        boolean z;
        uke uke;
        BitmapRegionDecoder bitmapRegionDecoder;
        uke uke2 = this.f4422a;
        if (uke2 == null || uke2.f6395a) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            synchronized (this) {
                int i = this.b;
                if (!(i == 1 || i == 2 || (uke = this.f4422a) == null || (bitmapRegionDecoder = uke.b) == null)) {
                    bitmapRegionDecoder.recycle();
                }
                this.b = 2;
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ooa
    public final ad2 c() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.ooa
    public final void d(ad2 ad2) {
        Intrinsics.checkNotNullParameter(ad2, "tombstone");
        this.d = ad2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.qja
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa e(android.graphics.Rect r13, android.graphics.BitmapFactory.Options r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 213
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g52.e(android.graphics.Rect, android.graphics.BitmapFactory$Options, boolean):com.oplus.aiunit.vision.dsa");
    }

    public final void finalize() {
        b();
    }

    @Override // com.oplus.aiunit.vision.qja
    public final int getHeight() {
        uke uke = this.f4422a;
        if (uke != null) {
            synchronized (this) {
                if (this.b == 2) {
                    return 0;
                }
                this.b = 1;
                this.c++;
                if (this.f <= 0 && !uke.b.isRecycled()) {
                    this.f = uke.b.getHeight();
                }
                synchronized (this) {
                    int i = this.c - 1;
                    this.c = i;
                    if (this.b != 2) {
                        this.b = 3;
                    } else if (i == 0) {
                        b();
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.qja
    public final int getWidth() {
        uke uke = this.f4422a;
        if (uke != null) {
            synchronized (this) {
                if (this.b == 2) {
                    return 0;
                }
                this.b = 1;
                this.c++;
                if (this.e <= 0 && !uke.b.isRecycled()) {
                    this.e = uke.b.getWidth();
                }
                synchronized (this) {
                    int i = this.c - 1;
                    this.c = i;
                    if (this.b != 2) {
                        this.b = 3;
                    } else if (i == 0) {
                        b();
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        return this.e;
    }

    public g52(FileInputStream fileInputStream) {
        uke uke;
        Intrinsics.checkNotNullParameter(fileInputStream, "inputStream");
        Intrinsics.checkNotNullParameter("image/jpeg", "mimeType");
        if (kni.c("image/jpeg")) {
            uke = new uke(fileInputStream);
            uke.f6395a = kni.b("image/jpeg");
        } else {
            uke = null;
        }
        this.f4422a = uke;
    }

    public g52(String str) {
        uke uke;
        Intrinsics.checkNotNullParameter(str, "filePath");
        if (str != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try {
                BitmapFactory.decodeFile(str, options);
            } catch (Exception e) {
                kg8.m("RegionDecoder", 3, e, new ijb(1));
            }
            if (kni.c(options.outMimeType)) {
                uke = new uke(str);
                uke.f6395a = kni.b(options.outMimeType);
                this.f4422a = uke;
            }
        }
        uke = null;
        this.f4422a = uke;
    }

    public g52(byte[] bArr, int i) {
        uke uke;
        Intrinsics.checkNotNullParameter(bArr, "data");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeByteArray(bArr, 0, i, options);
        } catch (Exception e) {
            kg8.m("RegionDecoder", 3, e, new gjb(3));
        }
        if (kni.c(options.outMimeType)) {
            uke = new uke(bArr, i);
            uke.f6395a = kni.b(options.outMimeType);
        } else {
            uke = null;
        }
        this.f4422a = uke;
    }
}
