package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.yrn;
import com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkFileOperation.kt */
@SourceDebugExtension({"SMAP\nWatermarkFileOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkFileOperation.kt\ncom/oplus/gallery/openabilitypage/watermark/filesaver/ImageWatermarkFileOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,633:1\n1#2:634\n*E\n"})
/* loaded from: classes9.dex */
public final class rya extends lrn {
    public final Bitmap c;
    public final Function1<File, Boolean> d;
    public File e;
    public final Lazy f = LazyKt.lazy(sya.INSTANCE);

    /* compiled from: WatermarkFileOperation.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9691a;

        static {
            int[] iArr = new int[WaterMarkUriParser.UriFormType.values().length];
            try {
                iArr[WaterMarkUriParser.UriFormType.GALLERY_INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WaterMarkUriParser.UriFormType.OTHER_APP_INTERNAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9691a = iArr;
        }
    }

    /* compiled from: WatermarkFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ WaterMarkUriParser.UriFormType $uriFormType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(WaterMarkUriParser.UriFormType uriFormType) {
            super(0);
            this.$uriFormType = uriFormType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onRun]  unsupported uriFormType = " + this.$uriFormType;
        }
    }

    /* compiled from: WatermarkFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onRun] Failed to trim video range";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rya(Uri uri, Uri uri2, Bitmap bitmap, yrn.d.b bVar) {
        super(uri, uri2);
        Intrinsics.checkNotNullParameter(uri, "srcUri");
        Intrinsics.checkNotNullParameter(uri2, "dstUri");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bVar, "onBeforeExport");
        this.c = bitmap;
        this.d = bVar;
    }

    @Override // com.oplus.aiunit.vision.lrn
    public final boolean X(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, File file) {
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "srcPfd");
        Intrinsics.checkNotNullParameter(parcelFileDescriptor2, "dstPfd");
        Intrinsics.checkNotNullParameter(file, "resultFile");
        if (!oc7.g(this.b)) {
            return super.X(parcelFileDescriptor, parcelFileDescriptor2, file);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.lrn, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        String str;
        File file;
        if (this.e != null) {
            String path = this.b.getPath();
            File file2 = this.e;
            if (file2 != null) {
                str = file2.getAbsolutePath();
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(path, str) && (file = this.e) != null) {
                brn.f2488a.d(file);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008f  */
    @Override // com.oplus.aiunit.vision.lrn
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.File k() {
        /*
            r11 = this;
            kotlin.Lazy r0 = r11.f
            java.lang.Object r1 = r0.getValue()
            com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser r1 = (com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser) r1
            r1.getClass()
            android.net.Uri r1 = r11.b
            java.lang.String r2 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            boolean r2 = com.oplus.aiunit.vision.oc7.g(r1)
            r3 = 1
            if (r2 == 0) goto L_0x0035
            java.lang.String r2 = r1.getPath()
            if (r2 == 0) goto L_0x002f
            com.oplus.aiunit.vision.brn r4 = com.oplus.aiunit.vision.brn.f2488a
            r4.getClass()
            java.lang.String r4 = com.oplus.aiunit.vision.brn.b
            boolean r2 = kotlin.text.StringsKt.K(r2, r4)
            if (r2 != r3) goto L_0x002f
            r2 = r3
            goto L_0x0030
        L_0x002f:
            r2 = 0
        L_0x0030:
            if (r2 == 0) goto L_0x0035
            com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser$UriFormType r2 = com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser.UriFormType.GALLERY_INTERNAL
            goto L_0x0040
        L_0x0035:
            boolean r2 = com.oplus.aiunit.vision.oc7.h(r1)
            if (r2 == 0) goto L_0x003e
            com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser$UriFormType r2 = com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser.UriFormType.SYS_MEDIA_STORE
            goto L_0x0040
        L_0x003e:
            com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser$UriFormType r2 = com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser.UriFormType.OTHER_APP_INTERNAL
        L_0x0040:
            int[] r4 = com.oplus.aiunit.vision.rya.a.f9691a
            int r5 = r2.ordinal()
            r4 = r4[r5]
            java.lang.String r5 = "image/jpeg"
            r6 = 100
            android.graphics.Bitmap r7 = r11.c
            if (r4 == r3) goto L_0x008f
            r1 = 4
            r3 = 3
            java.lang.String r8 = "ImageWatermarkFileOperation"
            r9 = 0
            r10 = 2
            if (r4 == r10) goto L_0x0061
            com.oplus.aiunit.vision.rya$b r0 = new com.oplus.aiunit.vision.rya$b
            r0.<init>(r2)
            com.oplus.aiunit.vision.kg8.s(r8, r3, r9, r0, r1)
            goto L_0x00ab
        L_0x0061:
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser r0 = (com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser) r0
            android.net.Uri r2 = r11.f6891a
            java.lang.String r0 = com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser.b(r0, r2, r5)
            if (r0 != 0) goto L_0x0075
            com.oplus.aiunit.vision.rya$c r11 = com.oplus.aiunit.vision.rya.c.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r8, r3, r9, r11, r1)
            return r9
        L_0x0075:
            com.oplus.aiunit.vision.brn r1 = com.oplus.aiunit.vision.brn.f2488a
            java.lang.String r2 = "save_bp"
            java.io.File r1 = r1.a(r0, r2)
            r11.e = r1
            android.graphics.ColorSpace r1 = r7.getColorSpace()
            com.oplus.aiunit.vision.tt7 r2 = new com.oplus.aiunit.vision.tt7
            java.io.File r3 = r11.e
            r2.<init>(r3)
            com.oplus.aiunit.vision.k52.d(r7, r0, r1, r6, r2)
            goto L_0x00ab
        L_0x008f:
            java.lang.String r0 = r1.getPath()
            java.lang.String r0 = com.oplus.aiunit.vision.t0d.b(r0, r5)
            java.io.File r1 = androidx.core.net.UriKt.toFile(r1)
            r11.e = r1
            android.graphics.ColorSpace r1 = r7.getColorSpace()
            com.oplus.aiunit.vision.tt7 r2 = new com.oplus.aiunit.vision.tt7
            java.io.File r3 = r11.e
            r2.<init>(r3)
            com.oplus.aiunit.vision.k52.d(r7, r0, r1, r6, r2)
        L_0x00ab:
            java.io.File r11 = r11.e
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rya.k():java.io.File");
    }

    @Override // com.oplus.aiunit.vision.lrn
    public final void m(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2) {
        File file;
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "srcPfd");
        Intrinsics.checkNotNullParameter(parcelFileDescriptor2, "dstPfd");
        if (!oc7.g(this.b) && (file = this.e) != null) {
            this.d.invoke(file);
        }
    }
}
