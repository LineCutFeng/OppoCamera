package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.bri;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: ExportFastCShotImageManager.kt */
@SourceDebugExtension({"SMAP\nExportFastCShotImageManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportFastCShotImageManager.kt\ncom/oplus/gallery/business_lib/cshot/ExportFastCShotImageManager\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,303:1\n17#2,6:304\n1#3:310\n*S KotlinDebug\n*F\n+ 1 ExportFastCShotImageManager.kt\ncom/oplus/gallery/business_lib/cshot/ExportFastCShotImageManager\n*L\n173#1:304,6\n*E\n"})
/* loaded from: classes8.dex */
public final class bi7 {

    /* renamed from: a  reason: collision with root package name */
    public static final bi7 f2379a = new bi7();
    public static final Bitmap.CompressFormat b = Bitmap.CompressFormat.JPEG;
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ExportFastCShotImageManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return OplusEnvironment.g() + y11.g.g;
        }
    }

    /* compiled from: ExportFastCShotImageManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<createQuickFileInGallery> directory is not exist, created failed, skip create image.";
        }
    }

    /* compiled from: ExportFastCShotImageManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<createTempQuickFile> saveBitmap cost time=" + this.$it;
        }
    }

    /* compiled from: ExportFastCShotImageManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ tt7 $dstFile;
        final /* synthetic */ tt7 $dstTempFileDirectory;
        final /* synthetic */ long $startSaveTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, tt7 tt7, tt7 tt72) {
            super(0);
            this.$startSaveTime = j;
            this.$dstFile = tt7;
            this.$dstTempFileDirectory = tt72;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<createTempQuickFile> cost time=");
            long j = this.$startSaveTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, " dstFile=");
            sb.append(this.$dstFile);
            sb.append(", dstTempFileDirectory=");
            sb.append(this.$dstTempFileDirectory);
            return sb.toString();
        }
    }

    /* compiled from: ExportFastCShotImageManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getQuickImageFromCamera> parse filePath error, use srcFilePath!";
        }
    }

    /* compiled from: ExportFastCShotImageManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<String> $srcFilePath;
        final /* synthetic */ String $title;
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.ObjectRef<String> objectRef, String str, Uri uri) {
            super(0);
            this.$srcFilePath = objectRef;
            this.$title = str;
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<getQuickImageFromCamera>, srcFilePath=");
            xr4.c(que.b, this.$srcFilePath.element, sb, ", title=");
            sb.append(this.$title);
            sb.append(", uri=");
            sb.append(this.$uri);
            return sb.toString();
        }
    }

    /* compiled from: ExportFastCShotImageManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j, Ref.ObjectRef<Bitmap> objectRef) {
            super(0);
            this.$startTime = j;
            this.$bitmap = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<getQuickImageFromCamera> cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ", bitmap.width=");
            Bitmap bitmap = this.$bitmap.element;
            Integer num = null;
            sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
            sb.append(" height=");
            Bitmap bitmap2 = this.$bitmap.element;
            if (bitmap2 != null) {
                num = Integer.valueOf(bitmap2.getHeight());
            }
            sb.append(num);
            return sb.toString();
        }
    }

    /* compiled from: ExportFastCShotImageManager.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<replaceToNewFileIfExists> cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    @JvmStatic
    public static final tt7 a(Context context, cq1 cq1, Bitmap bitmap, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cq1, "imageInfo");
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        long currentTimeMillis = System.currentTimeMillis();
        f2379a.getClass();
        tt7 tt7 = new tt7((String) c.getValue());
        if (!pv7.r(tt7)) {
            kg8.s("ExportFastCShotImageManager", 3, null, b.INSTANCE, 4);
            return null;
        }
        tt7 tt72 = new tt7(cq1.f);
        Uri fromFile = Uri.fromFile(tt72.b);
        StringBuilder a2 = d61.a(tt72.j(), '_');
        a2.append(Thread.currentThread().getId());
        tt7 tt73 = new tt7(tt7.b, a2.toString());
        long currentTimeMillis2 = System.currentTimeMillis();
        l52.a(bitmap, bitmap.getColorSpace(), tt73, b, 100);
        kg8.c("ExportFastCShotImageManager", 5, new c(System.currentTimeMillis() - currentTimeMillis2));
        Uri fromFile2 = Uri.fromFile(tt73.b);
        Intrinsics.checkNotNull(fromFile);
        Intrinsics.checkNotNull(fromFile2);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        b.c cVar = new b.c();
        cVar.F = "Oplus_33554432";
        ParcelFileDescriptor b2 = b(context, fromFile, OpenFileMode.MODE_READ.getMode());
        if (b2 != null) {
            b.c t = com.oplus.gallery.foundation.exif.raw.b.t(b2.getFileDescriptor());
            if (t != null) {
                cVar = t;
            }
            yfa.a(b2);
        } else {
            kg8.c("ExportFastCShotImageManager", 3, ei7.INSTANCE);
        }
        cVar.F = "Oplus_33554432";
        cVar.h = String.valueOf(width);
        cVar.g = String.valueOf(height);
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        cVar.b = com.oplus.gallery.foundation.exif.raw.b.b(instance).toString();
        ParcelFileDescriptor b3 = b(context, fromFile2, OpenFileMode.MODE_READ_AND_WRITE.getMode());
        if (b3 != null) {
            com.oplus.gallery.foundation.exif.raw.b.D(b3.getFileDescriptor(), cVar);
            yfa.a(b3);
        } else {
            kg8.H("ExportFastCShotImageManager", 3, fi7.INSTANCE);
        }
        kg8.c("ExportFastCShotImageManager", 5, new d(currentTimeMillis, tt73, tt7));
        return tt73;
    }

    public static ParcelFileDescriptor b(Context context, Uri uri, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(str, RequestParamConstant.RSP_KEY_MODE);
        qi8.d("getFileDescriptorSafely");
        try {
            Result.Companion companion = Result.Companion;
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, str);
            qi8.g();
            obj = Result.m99constructorimpl(openFileDescriptor);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.G(3, "ExportFastCShotImageManager", "<getFileDescriptorSafely>, open fd fail:" + r2.getMessage());
            qi8.g();
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (ParcelFileDescriptor) obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r18v0, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v18, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v19, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.graphics.Bitmap] */
    @JvmStatic
    public static final Bitmap c(Context context, String str, long j) {
        T t;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "filePath");
        long currentTimeMillis = System.currentTimeMillis();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = str;
        if (StringsKt__StringsKt.contains$default(str, ".trashed-", false, 2, (Object) null)) {
            String H = com.oplus.gallery.standard_lib.file.utils.a.H((String) objectRef2.element);
            String str2 = H;
            if (H == null) {
                kg8.H("ExportFastCShotImageManager", 3, e.INSTANCE);
                str2 = (String) objectRef2.element;
            }
            Intrinsics.checkNotNull(str2);
            t = str2;
        } else {
            t = (String) objectRef2.element;
        }
        objectRef2.element = t;
        com.oplus.gallery.business_lib.model.data.fastcapture.a aVar = new com.oplus.gallery.business_lib.model.data.fastcapture.a((String) objectRef2.element, 0, 0, 0, 0, j);
        aVar.a();
        String z = com.oplus.gallery.standard_lib.file.utils.a.z((String) objectRef2.element);
        if (z != null) {
            Uri b2 = aVar.b(context);
            kg8.c("ExportFastCShotImageManager", 5, new f(objectRef2, z, b2));
            objectRef.element = bl5.h(z, b2, m6m.e(m6m.b()), false);
            kg8.c("ExportFastCShotImageManager", 5, new g(currentTimeMillis, objectRef));
        }
        return (Bitmap) objectRef.element;
    }

    @JvmStatic
    public static final boolean d(Uri uri, tt7 tt7, ContentValues contentValues, long j) {
        Object obj;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(tt7, "saveFile");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        try {
            Result.Companion companion = Result.Companion;
            long parseId = ContentUris.parseId(uri);
            contentValues.put("mime_type", "image/jpeg");
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new s7a(contentValues, parseId, tt7, j) { // from class: com.oplus.aiunit.vision.ai7

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ ContentValues f1942a;
                public final /* synthetic */ long b;
                public final /* synthetic */ tt7 c;
                public final /* synthetic */ long d;

                {
                    this.f1942a = r1;
                    this.b = r2;
                    this.c = r4;
                    this.d = r5;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj2) {
                    Void r6 = (Void) obj2;
                    ContentValues contentValues2 = this.f1942a;
                    Intrinsics.checkNotNullParameter(contentValues2, "$contentValues");
                    tt7 tt72 = this.c;
                    Intrinsics.checkNotNullParameter(tt72, "$saveFile");
                    contentValues2.put(GalleryOpenProvider.COLUMN_MEDIA_ID, Long.valueOf(this.b));
                    contentValues2.put("_data", tt72.f());
                    contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt72.t()));
                    contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, tt72.j());
                    contentValues2.put("title", a.y(tt72));
                    contentValues2.put("media_type", (Integer) 1);
                    contentValues2.put("bucket_id", a.c(tt72));
                    contentValues2.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.g(tt72));
                    contentValues2.put("is_pending", (Integer) 0);
                    contentValues2.put(GalleryOpenProvider.COLUMN_VOLUME_NAME, a.q(tt72.f()));
                    contentValues2.put("relative_path", a.t(tt72.f(), true));
                    long j2 = this.d;
                    long j3 = j2 / ((long) 1000);
                    contentValues2.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(j3));
                    contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(j3));
                    contentValues2.put("datetaken", Long.valueOf(j2));
                    return contentValues2;
                }
            };
            aVar.e.put("no-notify", "1");
            kg8.c("ExportFastCShotImageManager", 5, new ci7(new x2b(aVar).a()));
            obj = Result.m99constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            kg8.s("ExportFastCShotImageManager", 3, null, new di7(r10), 4);
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    @JvmStatic
    public static final bw7 e(Context context, tt7 tt7, tt7 tt72, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tt7, "targetFile");
        Intrinsics.checkNotNullParameter(tt72, "srcFile");
        long currentTimeMillis = System.currentTimeMillis();
        qi8.d("replaceToNewFileIfExists");
        ContentValues contentValues = new ContentValues();
        long j2 = j / ((long) 1000);
        contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(j2));
        contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(j2));
        bri.a aVar = new bri.a();
        aVar.f2485a = tt72;
        aVar.c = tt7;
        aVar.f = true;
        aVar.g = true;
        aVar.b = Boolean.TRUE;
        aVar.e = contentValues;
        bri bri = new bri(aVar);
        Intrinsics.checkNotNullExpressionValue(bri, "builder(...)");
        qi8.g();
        bw7 e2 = pnc.e(context, bri);
        kg8.c("ExportFastCShotImageManager", 5, new h(currentTimeMillis));
        return e2;
    }
}
