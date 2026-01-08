package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.ocs.gallery.galleryService.OptionsParcelable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OpenThumbnailManager.kt */
@SourceDebugExtension({"SMAP\nOpenThumbnailManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenThumbnailManager.kt\ncom/oplus/gallery/openabilitypage/thumbnal/OpenThumbnailManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,226:1\n29#2:227\n81#3:228\n*S KotlinDebug\n*F\n+ 1 OpenThumbnailManager.kt\ncom/oplus/gallery/openabilitypage/thumbnal/OpenThumbnailManager\n*L\n90#1:227\n90#1:228\n*E\n"})
/* loaded from: classes9.dex */
public final class lde {

    /* renamed from: a  reason: collision with root package name */
    public static final int f6719a = m6m.d(0);

    /* compiled from: OpenThumbnailManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $id;
        final /* synthetic */ int $mediaType;
        final /* synthetic */ long $modify;
        final /* synthetic */ BitmapFactory.Options $option;
        final /* synthetic */ int $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, long j, int i2, int i3, BitmapFactory.Options options) {
            super(0);
            this.$id = i;
            this.$modify = j;
            this.$mediaType = i2;
            this.$type = i3;
            this.$option = options;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeThumbnailRequest id:" + this.$id + ", modify:" + this.$modify + ", mediaType:" + this.$mediaType + ", type:" + this.$type + ", OptionsParcelable:" + this.$option;
        }
    }

    /* compiled from: OpenThumbnailManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $thumbnailType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$thumbnailType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeThumbnailRequest thumbnailType:" + this.$thumbnailType;
        }
    }

    /* compiled from: OpenThumbnailManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $newFileTime;
        final /* synthetic */ fue $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(fue fue, long j) {
            super(0);
            this.$path = fue;
            this.$newFileTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("executeThumbnailRequest path:");
            sb.append(this.$path);
            sb.append(", cost time:");
            long j = this.$newFileTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: OpenThumbnailManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $found;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$found = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeThumbnailRequest thumbnail cache is " + this.$found;
        }
    }

    /* compiled from: OpenThumbnailManager.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("executeThumbnailRequest get thumbnail, cost time:");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: OpenThumbnailManager.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeThumbnailRequest thumbnail cache is not find";
        }
    }

    /* compiled from: OpenThumbnailManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Exception $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Exception exc) {
            super(0);
            this.$e = exc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeThumbnailRequest exception:" + this.$e;
        }
    }

    /* compiled from: OpenThumbnailManager.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $id;
        final /* synthetic */ int $mediaType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, int i2) {
            super(0);
            this.$id = i;
            this.$mediaType = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeThumbnailRequest, id is: " + this.$id + " mediaType is: " + this.$mediaType;
        }
    }

    /* compiled from: OpenThumbnailManager.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i) {
            super(0);
            this.$type = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "executeThumbnailRequest, thumbnail type error type is: " + this.$type;
        }
    }

    @JvmStatic
    public static final Bitmap a(int i2, String str, long j, int i3, int i4, OptionsParcelable optionsParcelable) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (optionsParcelable == null) {
            options = null;
        } else {
            options.inBitmap = optionsParcelable.getInBitmap();
            options.inMutable = optionsParcelable.getInMutable();
            options.inJustDecodeBounds = optionsParcelable.getInJustDecodeBounds();
            options.inSampleSize = optionsParcelable.getInSampleSize();
            options.inPreferredConfig = optionsParcelable.getInPreferredConfig();
            options.inPremultiplied = optionsParcelable.getInPremultiplied();
            options.inDensity = optionsParcelable.getInDensity();
            options.inTargetDensity = optionsParcelable.getInTargetDensity();
            options.inScreenDensity = optionsParcelable.getInScreenDensity();
            options.inScaled = optionsParcelable.getInScaled();
            options.outWidth = optionsParcelable.getOutWidth();
            options.outHeight = optionsParcelable.getOutHeight();
            options.outMimeType = optionsParcelable.getOutMimeType();
            options.outConfig = optionsParcelable.getOutConfig();
            options.inTempStorage = optionsParcelable.getInTempStorage();
        }
        return b(i2, str, j, i3, i4, options).b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x0135 A[Catch: Exception -> 0x00b7, all -> 0x01d4, TryCatch #1 {Exception -> 0x00b7, blocks: (B:20:0x005c, B:21:0x0063, B:24:0x006f, B:26:0x0081, B:29:0x00ba, B:31:0x0108, B:33:0x010e, B:35:0x0114, B:36:0x0119, B:38:0x011f, B:40:0x0125, B:42:0x012b, B:44:0x0135, B:46:0x013b, B:50:0x0144, B:51:0x014c, B:53:0x0156, B:54:0x015c, B:56:0x0162, B:57:0x0168, B:58:0x016b, B:59:0x019c), top: B:66:0x0055, outer: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0156 A[Catch: Exception -> 0x00b7, all -> 0x01d4, TryCatch #1 {Exception -> 0x00b7, blocks: (B:20:0x005c, B:21:0x0063, B:24:0x006f, B:26:0x0081, B:29:0x00ba, B:31:0x0108, B:33:0x010e, B:35:0x0114, B:36:0x0119, B:38:0x011f, B:40:0x0125, B:42:0x012b, B:44:0x0135, B:46:0x013b, B:50:0x0144, B:51:0x014c, B:53:0x0156, B:54:0x015c, B:56:0x0162, B:57:0x0168, B:58:0x016b, B:59:0x019c), top: B:66:0x0055, outer: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x015c A[Catch: Exception -> 0x00b7, all -> 0x01d4, TryCatch #1 {Exception -> 0x00b7, blocks: (B:20:0x005c, B:21:0x0063, B:24:0x006f, B:26:0x0081, B:29:0x00ba, B:31:0x0108, B:33:0x010e, B:35:0x0114, B:36:0x0119, B:38:0x011f, B:40:0x0125, B:42:0x012b, B:44:0x0135, B:46:0x013b, B:50:0x0144, B:51:0x014c, B:53:0x0156, B:54:0x015c, B:56:0x0162, B:57:0x0168, B:58:0x016b, B:59:0x019c), top: B:66:0x0055, outer: #0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x016b A[Catch: Exception -> 0x00b7, all -> 0x01d4, TryCatch #1 {Exception -> 0x00b7, blocks: (B:20:0x005c, B:21:0x0063, B:24:0x006f, B:26:0x0081, B:29:0x00ba, B:31:0x0108, B:33:0x010e, B:35:0x0114, B:36:0x0119, B:38:0x011f, B:40:0x0125, B:42:0x012b, B:44:0x0135, B:46:0x013b, B:50:0x0144, B:51:0x014c, B:53:0x0156, B:54:0x015c, B:56:0x0162, B:57:0x0168, B:58:0x016b, B:59:0x019c), top: B:66:0x0055, outer: #0 }] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.a6m b(int r24, java.lang.String r25, long r26, int r28, int r29, android.graphics.BitmapFactory.Options r30) {
        /*
        // Method dump skipped, instructions count: 531
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lde.b(int, java.lang.String, long, int, int, android.graphics.BitmapFactory$Options):com.oplus.aiunit.vision.a6m");
    }
}
