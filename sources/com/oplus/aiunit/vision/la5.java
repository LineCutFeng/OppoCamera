package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import com.oplus.aiunit.vision.znc;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.tbluniformeditor.meicam.utils.NveEffectUtil;
import java.io.FileOutputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DefaultImageStoringAdapter.kt */
@SourceDebugExtension({"SMAP\nDefaultImageStoringAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultImageStoringAdapter.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/save/DefaultImageStoringAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
/* loaded from: classes8.dex */
public final class la5 implements znc.c {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f6678a;
    public final qlc b;
    public final String c;
    public final String d;
    public final Bitmap.CompressFormat e;
    public final Function1<ContentValues, Unit> h;
    public final Function1<Integer, Unit> i;
    public final int f = 100;
    public final int g = 1;
    public long j = System.currentTimeMillis();
    public znc.b k = new znc.b(Double.NaN, Double.NaN);

    /* compiled from: DefaultImageStoringAdapter.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6679a;

        static {
            int[] iArr = new int[Bitmap.CompressFormat.values().length];
            try {
                iArr[Bitmap.CompressFormat.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.CompressFormat.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bitmap.CompressFormat.WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Bitmap.CompressFormat.WEBP_LOSSY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Bitmap.CompressFormat.WEBP_LOSSLESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f6679a = iArr;
        }
    }

    public la5(Bitmap bitmap, qlc qlc, String str, String str2, u9g u9g) {
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        bitmap.getWidth();
        bitmap.getHeight();
        ka5 ka5 = ka5.INSTANCE;
        Intrinsics.checkNotNullParameter(bitmap, "image");
        Intrinsics.checkNotNullParameter(str, "storeDirectory");
        Intrinsics.checkNotNullParameter(str2, "storeName");
        Intrinsics.checkNotNullParameter(compressFormat, "compressFormat");
        Intrinsics.checkNotNullParameter(ka5, "onStoringRecordColumns");
        Intrinsics.checkNotNullParameter(u9g, "onStoringError");
        this.f6678a = bitmap;
        this.b = qlc;
        this.c = str;
        this.d = str2;
        this.e = compressFormat;
        this.h = ka5;
        this.i = u9g;
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final int a() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final String b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final void c(ExifInterface exifInterface) {
        Intrinsics.checkNotNullParameter(exifInterface, "exif");
        long j = this.j;
        znc.b bVar = this.k;
        b.A(j, exifInterface, new double[]{bVar.f13070a, bVar.b});
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final void d(ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(contentValues, "values");
        this.h.invoke(contentValues);
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final boolean e(FileOutputStream fileOutputStream) {
        Intrinsics.checkNotNullParameter(fileOutputStream, "output");
        return this.f6678a.compress(this.e, this.f, fileOutputStream);
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final znc.d f(znc.d dVar) {
        long j;
        znc.b bVar;
        Intrinsics.checkNotNullParameter(dVar, "metaData");
        Long l = dVar.c;
        if (l != null) {
            j = l.longValue();
        } else {
            j = this.j;
        }
        this.j = j;
        znc.b bVar2 = dVar.d;
        if (bVar2 != null) {
            bVar = new znc.b(bVar2.f13070a, bVar2.b);
        } else {
            bVar = this.k;
        }
        this.k = bVar;
        return new znc.d(Long.valueOf(j), 59);
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final String g() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final long h() {
        return (long) this.f6678a.getAllocationByteCount();
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final String i() {
        int i = a.f6679a[this.e.ordinal()];
        if (i == 1) {
            return "jpeg";
        }
        if (i == 2) {
            return NveEffectUtil.FILTER_PNG_SUFFIX;
        }
        if (i == 3 || i == 4 || i == 5) {
            return "webp";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final long j(long j) {
        return j & -1;
    }

    @Override // com.oplus.aiunit.vision.znc.c
    public final void onError(int i) {
        this.i.invoke(Integer.valueOf(i));
    }
}
