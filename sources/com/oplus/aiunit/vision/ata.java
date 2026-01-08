package com.oplus.aiunit.vision;

import android.app.Application;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.foundation.exif.raw.b;
import java.io.FileInputStream;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageExifDataReader.kt */
@SourceDebugExtension({"SMAP\nImageExifDataReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageExifDataReader.kt\ncom/oplus/gallery/framework/editingability/codec/image/eixf/ImageExifDataReader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1855#2,2:125\n*S KotlinDebug\n*F\n+ 1 ImageExifDataReader.kt\ncom/oplus/gallery/framework/editingability/codec/image/eixf/ImageExifDataReader\n*L\n76#1:125,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ata {

    /* renamed from: a  reason: collision with root package name */
    public final Application f2074a;
    public final Uri b;
    public final String c;
    public b.c d;
    public boolean e;

    /* compiled from: ImageExifDataReader.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ata this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ata ata) {
            super(0);
            this.this$0 = ata;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadData, " + this.this$0.c + " not support exif reader, should not access source " + this.this$0.b;
        }
    }

    /* compiled from: ImageExifDataReader.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ParcelFileDescriptor $fd;
        final /* synthetic */ ata this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ParcelFileDescriptor parcelFileDescriptor, ata ata) {
            super(0);
            this.$fd = parcelFileDescriptor;
            this.this$0 = ata;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadData, size:" + this.$fd.getStatSize() + " not support exif reader, should not access source " + this.this$0.b;
        }
    }

    /* compiled from: ImageExifDataReader.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ ParcelFileDescriptor $fd;
        final /* synthetic */ ata $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ata ata, ParcelFileDescriptor parcelFileDescriptor) {
            super(0);
            this.$this_runCatching = ata;
            this.$fd = parcelFileDescriptor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$this_runCatching.d = com.oplus.gallery.foundation.exif.raw.b.t(this.$fd.getFileDescriptor());
        }
    }

    /* compiled from: ImageExifDataReader.kt */
    @SourceDebugExtension({"SMAP\nImageExifDataReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageExifDataReader.kt\ncom/oplus/gallery/framework/editingability/codec/image/eixf/ImageExifDataReader$loadData$3$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<b.c> {
        final /* synthetic */ ParcelFileDescriptor $fd;
        final /* synthetic */ ata $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ParcelFileDescriptor parcelFileDescriptor, ata ata) {
            super(0);
            this.$fd = parcelFileDescriptor;
            this.$this_runCatching = ata;
        }

        @Override // kotlin.jvm.functions.Function0
        public final b.c invoke() {
            FileInputStream fileInputStream = new FileInputStream(this.$fd.getFileDescriptor());
            try {
                b.c cVar = this.$this_runCatching.d;
                Pattern pattern = com.oplus.gallery.foundation.exif.raw.b.f13975a;
                th = null;
                return com.oplus.gallery.foundation.exif.raw.b.r(cVar, w51.g(fileInputStream));
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    /* compiled from: ImageExifDataReader.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadData, error: " + this.$it;
        }
    }

    /* compiled from: ImageExifDataReader.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ ata this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ata ata) {
            super(0);
            this.this$0 = ata;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadData, open file failed, should not access source " + this.this$0.b;
        }
    }

    public ata(Application application, Uri uri, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(uri, "source");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        this.f2074a = application;
        this.b = uri;
        this.c = str;
    }

    public final synchronized String a(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (!this.e) {
            b();
        }
        b.c cVar = this.d;
        String str2 = null;
        if (cVar == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1993127022:
                if (str.equals("FocalLengthIn35MM")) {
                    str2 = cVar.C;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case -1978566668:
                if (str.equals(ExifInterface.TAG_USER_COMMENT)) {
                    str2 = cVar.F;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case -1484604268:
                if (str.equals(ExifInterface.TAG_EXPOSURE_TIME)) {
                    str2 = cVar.m;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case -1375334260:
                if (str.equals("Latitude")) {
                    str2 = cVar.i;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case -968802669:
                if (str.equals(ExifInterface.TAG_WHITE_BALANCE)) {
                    str2 = cVar.A;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case -670861180:
                if (str.equals("LongitudeRef")) {
                    str2 = cVar.l;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case -666122239:
                if (str.equals(ExifInterface.TAG_IMAGE_LENGTH)) {
                    str2 = cVar.g;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 2390542:
                if (str.equals(ExifInterface.TAG_MAKE)) {
                    str2 = cVar.d;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 45218607:
                if (str.equals(ExifInterface.TAG_F_NUMBER)) {
                    str2 = cVar.n;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 74517257:
                if (str.equals(ExifInterface.TAG_MODEL)) {
                    str2 = cVar.e;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 228367792:
                if (str.equals(ExifInterface.TAG_ORIENTATION)) {
                    str2 = cVar.f13976a;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 542970187:
                if (str.equals(ExifInterface.TAG_IMAGE_WIDTH)) {
                    str2 = cVar.h;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 767426955:
                if (str.equals(ExifInterface.TAG_FOCAL_LENGTH)) {
                    str2 = cVar.B;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 896635188:
                if (str.equals("IsoSpeedRatings")) {
                    str2 = cVar.r;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 1225816288:
                if (str.equals(ExifInterface.TAG_DIGITAL_ZOOM_RATIO)) {
                    str2 = cVar.D;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 1340573953:
                if (str.equals("OriginDateTime")) {
                    str2 = cVar.c;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 1405146215:
                if (str.equals("LatitudeRef")) {
                    str2 = cVar.k;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 1857393595:
                if (str.equals(ExifInterface.TAG_DATETIME)) {
                    str2 = cVar.b;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            case 2141333903:
                if (str.equals("Longitude")) {
                    str2 = cVar.j;
                    break;
                } else {
                    f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                    break;
                }
            default:
                f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new zsa(str));
                break;
        }
        return str2;
    }

    public final void b() {
        ParcelFileDescriptor parcelFileDescriptor;
        Object obj;
        this.e = true;
        String str = this.c;
        if (!com.oplus.gallery.foundation.exif.raw.b.l(str)) {
            f96.a(kg8.f6299a, "Codec#ImageExifDataReader", new a(this));
            return;
        }
        p54.f8345a.getClass();
        Application application = this.f2074a;
        Intrinsics.checkNotNullParameter(application, "application");
        Uri uri = this.b;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter("Codec#ImageExifDataReader", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter("r", RequestParamConstant.RSP_KEY_MODE);
        try {
            Result.Companion companion = Result.Companion;
            parcelFileDescriptor = application.getContentResolver().openFileDescriptor(uri, "r");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new o54(c2));
            }
            parcelFileDescriptor = null;
        }
        if (parcelFileDescriptor == null) {
            f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new f(this));
        } else if (!com.oplus.gallery.foundation.exif.raw.b.k(parcelFileDescriptor.getStatSize(), str)) {
            f96.a(kg8.f6299a, "Codec#ImageExifDataReader", new b(parcelFileDescriptor, this));
        } else {
            try {
                kg8.a("Codec#ImageExifDataReader", "loadData", "readExif", new c(this, parcelFileDescriptor));
                if (t0d.m(str)) {
                    kg8.a("Codec#ImageExifDataReader", "loadData", "readRawExif", new d(parcelFileDescriptor, this));
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r7 = Result.m102exceptionOrNullimpl(obj);
            if (r7 != null) {
                f96.b(kg8.f6299a, "Codec#ImageExifDataReader", new e(r7));
            }
            parcelFileDescriptor.close();
        }
    }
}
