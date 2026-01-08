package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.bv4;
import com.oplus.aiunit.vision.gbj;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.vn6;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: OLiveSaveFileTask.kt */
@SourceDebugExtension({"SMAP\nOLiveSaveFileTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveSaveFileTask.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/OLiveSaveFileTask\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,281:1\n29#2:282\n81#3:283\n*S KotlinDebug\n*F\n+ 1 OLiveSaveFileTask.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/OLiveSaveFileTask\n*L\n269#1:282\n269#1:283\n*E\n"})
/* loaded from: classes10.dex */
public final class cqd extends gbj {
    public final Context A;
    public final sua B;
    public final pqd C;
    public final String D;
    public final gbj.a E;

    /* compiled from: OLiveSaveFileTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAfterCopy> copy file failed. return failed";
        }
    }

    /* compiled from: OLiveSaveFileTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAfterCopy> file or uri is null.";
        }
    }

    /* compiled from: OLiveSaveFileTask.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z) {
            super(0);
            this.$result = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAfterCopy> updateExifData=" + this.$result;
        }
    }

    /* compiled from: OLiveSaveFileTask.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAfterCopy> create olive file failed. return failed";
        }
    }

    /* compiled from: OLiveSaveFileTask.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAfterCopy> mSaveFile is not exists! return failed";
        }
    }

    /* compiled from: OLiveSaveFileTask.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<saveAfterCopy> coverBitmap is null. return failed";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cqd(Context context, obj obj, sua sua, pqd pqd, String str, vn6.b bVar) {
        super(context, obj, null, bVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(obj, "saveFileTaskInfo");
        Intrinsics.checkNotNullParameter(sua, "imagePack");
        Intrinsics.checkNotNullParameter(pqd, "coverItem");
        Intrinsics.checkNotNullParameter(str, "sourceFilePath");
        this.A = context;
        this.B = sua;
        this.C = pqd;
        this.D = str;
        this.E = bVar;
    }

    public static ParcelFileDescriptor n(Context context, Uri uri, String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(context.getContentResolver().openFileDescriptor(uri, str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.K("OLiveSaveFileTask", "[getFileDescriptorSafely], open fd fail:" + r3.getMessage(), null);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (ParcelFileDescriptor) obj;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gbj, com.oplus.aiunit.vision.na1.b
    public final /* bridge */ /* synthetic */ Bitmap b(na1.d dVar) {
        j();
        return null;
    }

    @Override // com.oplus.aiunit.vision.gbj
    public final Bitmap j() {
        int i;
        boolean z;
        Unit unit;
        long currentTimeMillis = System.currentTimeMillis();
        String str = this.D;
        long t = new tt7(str).t();
        Bitmap bitmap = this.C.f8614a;
        if (bitmap != null) {
            i = bitmap.getAllocationByteCount();
        } else {
            i = 0;
        }
        boolean f2 = StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, (t + ((long) i)) * ((long) 2));
        gbj.a aVar = this.E;
        if (!f2) {
            if (aVar != null) {
                aVar.a(1);
            }
            return null;
        }
        tt7 tt7 = new tt7(str);
        if (!tt7.e()) {
            kg8.P("OLiveSaveFileTask", null, aqd.INSTANCE, 2);
            if (aVar != null) {
                aVar.a(3);
            }
            return null;
        }
        String f3 = tt7.n().f();
        String p = com.oplus.gallery.standard_lib.file.utils.a.p(str);
        StringBuffer stringBuffer = new StringBuffer(f3);
        stringBuffer.append(tt7.c);
        stringBuffer.append(this.f);
        stringBuffer.append(".");
        stringBuffer.append(p);
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        boolean r = OplusEnvironment.r(stringBuffer2);
        String e2 = OplusEnvironment.e();
        if (e2 != null) {
            z = StringsKt__StringsJVMKt.startsWith$default(stringBuffer2, e2, false, 2, null);
        } else {
            z = true;
        }
        tt7 tt72 = new tt7(stringBuffer2);
        try {
            Result.Companion companion = Result.Companion;
            bv4.a aVar2 = new bv4.a();
            aVar2.f2540a = tt7;
            aVar2.c = tt72;
            aVar2.b = Boolean.TRUE;
            aVar2.j = Boolean.valueOf(r).booleanValue();
            aVar2.k = Boolean.valueOf(z).booleanValue();
            aVar2.i = true;
            aVar2.h = new l85();
            bw7 a2 = fnc.a(this.A, new bv4(aVar2));
            if (a2 != null) {
                Intrinsics.checkNotNull(a2);
                kg8.i("OLiveSaveFileTask", new bqd(currentTimeMillis), 2);
                o(a2);
                unit = Unit.INSTANCE;
            } else if (aVar != null) {
                aVar.a(3);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Throwable, java.lang.String, java.lang.String[]] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x01a1  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x013a  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(com.oplus.aiunit.vision.bw7 r19) {
        /*
        // Method dump skipped, instructions count: 522
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cqd.o(com.oplus.aiunit.vision.bw7):void");
    }
}
