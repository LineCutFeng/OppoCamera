package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.e7e;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.File;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkFileSaver.kt */
/* loaded from: classes9.dex */
public final class yrn {

    /* compiled from: WatermarkFileSaver.kt */
    /* loaded from: classes9.dex */
    public interface a {
        boolean a();
    }

    /* compiled from: WatermarkFileSaver.kt */
    /* loaded from: classes9.dex */
    public static final class b implements a {

        /* renamed from: a  reason: collision with root package name */
        public final String f12686a;

        /* compiled from: WatermarkFileSaver.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return vdo.a(new StringBuilder("[save] err, from  = "), this.this$0.f12686a, ". return false");
            }
        }

        public b(String str) {
            Intrinsics.checkNotNullParameter(str, TypedValues.TransitionType.S_FROM);
            this.f12686a = str;
        }

        @Override // com.oplus.aiunit.vision.yrn.a
        public final boolean a() {
            kg8.s("NullSaver", 3, null, new a(this), 4);
            return false;
        }
    }

    /* compiled from: WatermarkFileSaver.kt */
    @SourceDebugExtension({"SMAP\nWatermarkFileSaver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkFileSaver.kt\ncom/oplus/gallery/openabilitypage/watermark/filesaver/WatermarkFileSaver$OliveSaver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c implements a {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f12687a;
        public final Uri b;
        public final String c;
        public final String d;
        public final String e;
        public final e7e.a f;

        /* compiled from: WatermarkFileSaver.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isSaveSuccess;
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, boolean z) {
                super(0);
                this.$startTime = j;
                this.$isSaveSuccess = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[save.olive] cost = ");
                mu7.b(System.currentTimeMillis(), this.$startTime, sb, "ms, isSaveSuccess = ");
                sb.append(this.$isSaveSuccess);
                return sb.toString();
            }
        }

        /* compiled from: WatermarkFileSaver.kt */
        @SourceDebugExtension({"SMAP\nWatermarkFileSaver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkFileSaver.kt\ncom/oplus/gallery/openabilitypage/watermark/filesaver/WatermarkFileSaver$OliveSaver$save$isSaveSuccess$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,178:1\n29#2:179\n81#3:180\n36#4:181\n*S KotlinDebug\n*F\n+ 1 WatermarkFileSaver.kt\ncom/oplus/gallery/openabilitypage/watermark/filesaver/WatermarkFileSaver$OliveSaver$save$isSaveSuccess$1\n*L\n134#1:179\n134#1:180\n135#1:181\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function1<File, Boolean> {
            public static final b INSTANCE = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: finally extract failed */
            public final Boolean invoke(File file) {
                orn x;
                Intrinsics.checkNotNullParameter(file, "it");
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Context applicationContext = context.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                AutoCloseable a2 = galleryApplication != null ? galleryApplication.a(aqa.class) : null;
                try {
                    aqa aqa = (aqa) a2;
                    if (!(aqa == null || (x = aqa.x(Uri.fromFile(file), OpenFileMode.MODE_READ_AND_WRITE)) == null)) {
                        x.n(null, null);
                        x.m(null);
                        CloseableKt.closeFinally(x, null);
                    }
                    AutoCloseableKt.closeFinally(a2, null);
                    return Boolean.TRUE;
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                    }
                }
            }
        }

        public c(Uri uri, Uri uri2, String str, String str2, String str3, e7e.a aVar) {
            Intrinsics.checkNotNullParameter(uri, "srcUri");
            Intrinsics.checkNotNullParameter(uri2, "dstUri");
            Intrinsics.checkNotNullParameter(str, "picturePath");
            Intrinsics.checkNotNullParameter(str2, "videoPath");
            Intrinsics.checkNotNullParameter(aVar, "oliveInfo");
            this.f12687a = uri;
            this.b = uri2;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = aVar;
        }

        /* JADX INFO: finally extract failed */
        @Override // com.oplus.aiunit.vision.yrn.a
        public final boolean a() {
            long currentTimeMillis = System.currentTimeMillis();
            e7e e7e = new e7e(this.f12687a, this.b, this.c, this.d, this.e, this.f, b.INSTANCE);
            try {
                boolean n = e7e.n();
                CloseableKt.closeFinally(e7e, null);
                kg8.c("OliveSaver", 3, new a(currentTimeMillis, n));
                return n;
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
    }

    /* compiled from: WatermarkFileSaver.kt */
    @SourceDebugExtension({"SMAP\nWatermarkFileSaver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkFileSaver.kt\ncom/oplus/gallery/openabilitypage/watermark/filesaver/WatermarkFileSaver$PictureSaver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d implements a {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f12688a;
        public final Bitmap b;
        public final Uri c;

        /* compiled from: WatermarkFileSaver.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isSaveSuccess;
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, boolean z) {
                super(0);
                this.$startTime = j;
                this.$isSaveSuccess = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[save.picture] cost = ");
                mu7.b(System.currentTimeMillis(), this.$startTime, sb, "ms, isSaveSuccess = ");
                sb.append(this.$isSaveSuccess);
                return sb.toString();
            }
        }

        /* compiled from: WatermarkFileSaver.kt */
        @SourceDebugExtension({"SMAP\nWatermarkFileSaver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkFileSaver.kt\ncom/oplus/gallery/openabilitypage/watermark/filesaver/WatermarkFileSaver$PictureSaver$save$isSaveSuccess$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,178:1\n29#2:179\n81#3:180\n36#4:181\n*S KotlinDebug\n*F\n+ 1 WatermarkFileSaver.kt\ncom/oplus/gallery/openabilitypage/watermark/filesaver/WatermarkFileSaver$PictureSaver$save$isSaveSuccess$1\n*L\n102#1:179\n102#1:180\n103#1:181\n*E\n"})
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function1<File, Boolean> {
            public static final b INSTANCE = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: finally extract failed */
            public final Boolean invoke(File file) {
                orn x;
                Intrinsics.checkNotNullParameter(file, "it");
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                Context applicationContext = context.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                AutoCloseable a2 = galleryApplication != null ? galleryApplication.a(aqa.class) : null;
                try {
                    aqa aqa = (aqa) a2;
                    if (!(aqa == null || (x = aqa.x(Uri.fromFile(file), OpenFileMode.MODE_READ_AND_WRITE)) == null)) {
                        x.n(null, null);
                        x.m(null);
                        CloseableKt.closeFinally(x, null);
                    }
                    AutoCloseableKt.closeFinally(a2, null);
                    return Boolean.TRUE;
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                    }
                }
            }
        }

        public d(Uri uri, Bitmap bitmap, Uri uri2) {
            Intrinsics.checkNotNullParameter(uri, "srcUri");
            Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
            Intrinsics.checkNotNullParameter(uri2, "dstUri");
            this.f12688a = uri;
            this.b = bitmap;
            this.c = uri2;
        }

        /* JADX INFO: finally extract failed */
        @Override // com.oplus.aiunit.vision.yrn.a
        public final boolean a() {
            long currentTimeMillis = System.currentTimeMillis();
            rya rya = new rya(this.f12688a, this.c, this.b, b.INSTANCE);
            try {
                boolean n = rya.n();
                CloseableKt.closeFinally(rya, null);
                kg8.c("PictureSaver", 3, new a(currentTimeMillis, n));
                return n;
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        }
    }

    /* compiled from: WatermarkFileSaver.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $dstUri;
        final /* synthetic */ Uri $srcUri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Uri uri, Uri uri2) {
            super(0);
            this.$srcUri = uri;
            this.$dstUri = uri2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[asOlive] unsupported Uri, srcUri = " + this.$srcUri + ", dstUri = " + this.$dstUri;
        }
    }

    /* compiled from: WatermarkFileSaver.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $coverSrcUri;
        final /* synthetic */ Uri $videoSrcUri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Uri uri, Uri uri2) {
            super(0);
            this.$coverSrcUri = uri;
            this.$videoSrcUri = uri2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[asOlive] unsupported Uri, coverSrcUri = " + this.$coverSrcUri + ", videoSrcUri = " + this.$videoSrcUri;
        }
    }

    /* compiled from: WatermarkFileSaver.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[asPicture] srcBitmap isRecycled = true";
        }
    }

    public static a a(Uri uri, Uri uri2, Uri uri3, Uri uri4, Uri uri5, e7e.a aVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "srcUri");
        Intrinsics.checkNotNullParameter(uri2, "dstUri");
        Intrinsics.checkNotNullParameter(uri3, "coverSrcUri");
        Intrinsics.checkNotNullParameter(uri4, "videoSrcUri");
        Intrinsics.checkNotNullParameter(aVar, "oliveInfo");
        String str = null;
        if (!oc7.f(uri) || !oc7.f(uri2)) {
            kg8.s("WatermarkFileSaver", 3, null, new e(uri, uri2), 4);
            return new b("asOlive");
        }
        if (oc7.g(uri3)) {
            String path = uri3.getPath();
            boolean z2 = false;
            if (path == null || path.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && oc7.g(uri4)) {
                String path2 = uri4.getPath();
                if (path2 == null || path2.length() == 0) {
                    z2 = true;
                }
                if (!z2) {
                    String valueOf = String.valueOf(uri3.getPath());
                    String valueOf2 = String.valueOf(uri4.getPath());
                    if (uri5 != null) {
                        str = uri5.getPath();
                    }
                    return new c(uri, uri2, valueOf, valueOf2, String.valueOf(str), aVar);
                }
            }
        }
        kg8.s("WatermarkFileSaver", 3, null, new f(uri3, uri4), 4);
        return new b("asOlive");
    }

    public static a b(Uri uri, Bitmap bitmap, Uri uri2) {
        Intrinsics.checkNotNullParameter(uri, "srcUri");
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(uri2, "dstUri");
        if (!bitmap.isRecycled()) {
            return new d(uri, bitmap, uri2);
        }
        kg8.s("WatermarkFileSaver", 3, null, g.INSTANCE, 4);
        return new b("asPicture");
    }
}
