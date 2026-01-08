package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.core.provider.FontsContractCompat;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PictureWatermarkOperator.kt */
@SourceDebugExtension({"SMAP\nPictureWatermarkOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PictureWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/PictureWatermarkOperator\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,404:1\n29#2:405\n29#2:408\n29#2:410\n81#3:406\n81#3:409\n81#3:411\n1#4:407\n*S KotlinDebug\n*F\n+ 1 PictureWatermarkOperator.kt\ncom/oplus/gallery/openabilitypage/watermark/operator/PictureWatermarkOperator\n*L\n66#1:405\n134#1:408\n249#1:410\n66#1:406\n134#1:409\n249#1:411\n*E\n"})
/* loaded from: classes9.dex */
public final class m9h implements gqa {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f7092a = LazyKt.lazy(c.INSTANCE);

    /* compiled from: PictureWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeBitmapSafely] fileDescriptor is invalid. return null";
        }
    }

    /* compiled from: PictureWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lh0.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("[decodeBitmapSafely] cost = "), "ms");
        }
    }

    /* compiled from: PictureWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<yrn> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final yrn invoke() {
            return new yrn();
        }
    }

    /* compiled from: PictureWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasWatermark;
        final /* synthetic */ Uri $srcUri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, Uri uri) {
            super(0);
            this.$hasWatermark = z;
            this.$srcUri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hasWatermark] hasWatermark = " + this.$hasWatermark + ", src_uri = " + this.$srcUri;
        }
    }

    /* compiled from: PictureWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hasWatermark] IWatermarkAbility is null";
        }
    }

    /* compiled from: PictureWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $srcUri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Uri uri) {
            super(0);
            this.$srcUri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hasWatermark] openFileDescriptor by Uri err. src_uri = " + this.$srcUri;
        }
    }

    /* compiled from: PictureWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hasWatermark] src_uri is not Uri";
        }
    }

    /* compiled from: PictureWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;
        final /* synthetic */ Uri $dstUri;
        final /* synthetic */ Uri $srcUri;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, long j, Uri uri, Uri uri2) {
            super(0);
            this.$code = i;
            this.$startTime = j;
            this.$srcUri = uri;
            this.$dstUri = uri2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[removeWatermark] finish. result_code = ");
            sb.append(jz9.g(this.$code));
            sb.append(", cost = ");
            mu7.b(System.currentTimeMillis(), this.$startTime, sb, "ms, src_uri = ");
            sb.append(this.$srcUri);
            sb.append(", dst_uri = ");
            sb.append(this.$dstUri);
            return sb.toString();
        }
    }

    /* compiled from: PictureWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] dst_uri is not Uri";
        }
    }

    /* compiled from: PictureWatermarkOperator.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[removeWatermark] src_uri is not Uri";
        }
    }

    public static Bitmap c(ParcelFileDescriptor parcelFileDescriptor) {
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "parcelFileDescriptor");
        long currentTimeMillis = System.currentTimeMillis();
        if (!parcelFileDescriptor.getFileDescriptor().valid()) {
            kg8.s("PictureWatermarkOperator", 3, null, a.INSTANCE, 4);
            return null;
        }
        BitmapFactory.Options h2 = w85.h(parcelFileDescriptor.getFileDescriptor(), new BitmapFactory.Options());
        h2.inSampleSize = w85.c(4096.0f / ((float) RangesKt.coerceAtLeast(h2.outWidth, h2.outHeight)));
        Bitmap decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor(), null, h2);
        kg8.c("PictureWatermarkOperator", 3, new b(currentTimeMillis));
        return decodeFileDescriptor;
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:319:0x06a2 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x039f  */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x069f  */
    /* JADX WARNING: Removed duplicated region for block: B:326:0x06ca  */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x06cf  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.gqa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.os.Bundle a(android.os.Bundle r26) {
        /*
        // Method dump skipped, instructions count: 1783
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m9h.a(android.os.Bundle):android.os.Bundle");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: com.oplus.aiunit.vision.orn */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable, android.util.Size] */
    @Override // com.oplus.aiunit.vision.gqa
    public final Bundle b(Bundle bundle) {
        Uri uri;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(bundle, "input");
        Parcelable parcelable = bundle.getParcelable("src_uri");
        th = 0;
        if (parcelable instanceof Uri) {
            uri = (Uri) parcelable;
        } else {
            uri = th;
        }
        if (uri == null) {
            Bundle a2 = uic.a(FontsContractCompat.Columns.RESULT_CODE, 257);
            kg8.s("PictureWatermarkOperator", 3, th, g.INSTANCE, 4);
            return a2;
        }
        Context context = zt4.f13129a;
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
            autoCloseable = galleryApplication.a(aqa.class);
        } else {
            autoCloseable = th;
        }
        try {
            aqa aqa = (aqa) autoCloseable;
            if (aqa == null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt(FontsContractCompat.Columns.RESULT_CODE, 769);
                kg8.s("PictureWatermarkOperator", 3, th, e.INSTANCE, 4);
                return bundle2;
            }
            eqa eqa = aqa.x(uri, OpenFileMode.MODE_READ);
            if (eqa == null) {
                Bundle bundle3 = new Bundle();
                bundle3.putInt(FontsContractCompat.Columns.RESULT_CODE, 257);
                kg8.s("PictureWatermarkOperator", 3, th, new f(uri), 4);
                CloseableKt.closeFinally(eqa, th);
                return bundle3;
            }
            boolean i2 = ((orn) eqa).f8(th).i();
            CloseableKt.closeFinally(eqa, th);
            AutoCloseableKt.closeFinally(autoCloseable, th);
            Bundle bundle4 = new Bundle();
            bundle4.putInt(FontsContractCompat.Columns.RESULT_CODE, 0);
            bundle4.putBoolean("watermark_result", i2);
            kg8.c("PictureWatermarkOperator", 3, new d(i2, uri));
            return bundle4;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
