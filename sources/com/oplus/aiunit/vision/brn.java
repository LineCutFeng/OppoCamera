package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.openabilitypage.watermark.WaterMarkUriParser;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: WatermarkFileHelper.kt */
@SourceDebugExtension({"SMAP\nWatermarkFileHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkFileHelper.kt\ncom/oplus/gallery/openabilitypage/watermark/filesaver/WatermarkFileHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
/* loaded from: classes9.dex */
public final class brn {

    /* renamed from: a  reason: collision with root package name */
    public static final brn f2488a = new brn();
    public static final String b;
    public static final File c;
    public static final File d;
    public static final Lazy e;

    /* compiled from: WatermarkFileHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createFileByMimeType] mimeType = null";
        }
    }

    /* compiled from: WatermarkFileHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[createFileByMimeType] err message = "));
        }
    }

    /* compiled from: WatermarkFileHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<WaterMarkUriParser> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final WaterMarkUriParser invoke() {
            return new WaterMarkUriParser();
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        StringBuilder a2 = wdo.a(absolutePath);
        String str = File.separator;
        String a3 = vdo.a(a2, str, "smart_open_provider_watermark");
        b = a3;
        c = new File(fq.a(a3, str, "picture"));
        d = new File(fq.a(a3, str, "video"));
        e = LazyKt.lazy(c.INSTANCE);
    }

    public static File c(int i, String str, String str2, File file) {
        Object obj;
        String e2;
        boolean z;
        StringBuilder sb;
        File file2 = null;
        try {
            Result.Companion companion = Result.Companion;
            e2 = t0d.e(str2);
            if (e2.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                e2 = null;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (e2 == null) {
            kg8.s("WatermarkFileHelper", 3, null, crn.INSTANCE, 4);
            return null;
        }
        if (i == 0) {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        } else {
            sb = new StringBuilder();
            sb.append(str);
            sb.append('_');
            sb.append(i);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        }
        sb.append(e2);
        File file3 = new File(file, sb.toString());
        if (!file3.exists()) {
            file3.createNewFile();
        } else {
            file3 = c(i + 1, str, str2, file);
        }
        obj = Result.m99constructorimpl(file3);
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            kg8.s("WatermarkFileHelper", 3, null, new drn(r10), 4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            file2 = obj;
        }
        return file2;
    }

    public static File e(String str, String str2) {
        try {
            Result.Companion companion = Result.Companion;
            if (t0d.j(str)) {
                String str3 = "tmp_pic_" + str2 + '_' + System.currentTimeMillis();
                File file = c;
                if (!file.exists()) {
                    file.mkdirs();
                }
                return c(0, str3, str, file);
            } else if (t0d.n(str)) {
                String str4 = "tmp_video_" + str2 + '_' + System.currentTimeMillis();
                File file2 = d;
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                return c(0, str4, str, file2);
            } else {
                throw new UnsupportedOperationException("illegal mimeType. mimeType = " + str + ", fileNameTag = " + str2);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Object r6 = Result.m99constructorimpl(ResultKt.createFailure(th));
            Throwable r7 = Result.m102exceptionOrNullimpl(r6);
            if (r7 != null) {
                kg8.s("WatermarkFileHelper", 3, null, new b(r7), 4);
            }
            if (Result.m105isFailureimpl(r6)) {
                r6 = null;
            }
            return (File) r6;
        }
    }

    public final synchronized File a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "mimeType");
        Intrinsics.checkNotNullParameter(str2, "fileNameTag");
        return e(str, str2);
    }

    public final synchronized File b(Uri uri, String str, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(str, "fileNameTag");
        String b2 = WaterMarkUriParser.b((WaterMarkUriParser) e.getValue(), uri, str2);
        if (b2 == null) {
            kg8.s("WatermarkFileHelper", 3, null, a.INSTANCE, 4);
            return null;
        }
        return e(b2, str);
    }

    public final synchronized void d(File file) {
        Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Result.Companion companion = Result.Companion;
        if (file.exists()) {
            Object r6 = Result.m99constructorimpl(Boolean.valueOf(file.delete()));
            Throwable r0 = Result.m102exceptionOrNullimpl(r6);
            if (r0 != null) {
                kg8.s("WatermarkFileHelper", 3, null, new ern(r0), 4);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m105isFailureimpl(r6)) {
                r6 = bool;
            }
            ((Boolean) r6).booleanValue();
        }
    }
}
