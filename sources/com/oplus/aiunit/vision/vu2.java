package com.oplus.aiunit.vision;

import android.os.Process;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.caching.module.FileResultCode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.NoSuchFileException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* compiled from: CacheModuleImpl.kt */
/* loaded from: classes9.dex */
public final class vu2 implements uu2 {

    /* renamed from: a  reason: collision with root package name */
    public final String f11420a;
    public final String b;
    public final Lazy c = LazyKt.lazy(new d(this));
    public final Lazy d = LazyKt.lazy(new e(this));
    public final Lazy e = LazyKt.lazy(g.INSTANCE);
    public final Lazy f = LazyKt.lazy(f.INSTANCE);
    public final Lazy g = LazyKt.lazy(b.INSTANCE);
    public final Lazy h = LazyKt.lazy(c.INSTANCE);

    /* compiled from: CacheModuleImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $extension;
        final /* synthetic */ dw7<File> $fileResult;
        final /* synthetic */ String $prefix;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, dw7<File> dw7) {
            super(0);
            this.$prefix = str;
            this.$extension = str2;
            this.$fileResult = dw7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createFile] create cache File (prefix=" + this.$prefix + " extension=" + this.$extension + ") failed caused by: code=" + this.$fileResult.b + " msg=" + this.$fileResult.c + " throwable=" + this.$fileResult.d;
        }
    }

    /* compiled from: CacheModuleImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<qv2> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final qv2 invoke() {
            return new qv2();
        }
    }

    /* compiled from: CacheModuleImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<iu2> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final iu2 invoke() {
            return new iu2();
        }
    }

    /* compiled from: CacheModuleImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ vu2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(vu2 vu2) {
            super(0);
            this.this$0 = vu2;
        }

        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r5v5 int), (wrap: long : 0x0038: INVOKE  (r3v0 long A[REMOVE]) = (r1v1 java.util.Date) type: VIRTUAL call: java.util.Date.getTime():long)] */
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            vu2 vu2 = this.this$0;
            Pair<Date, Integer> a2 = ((qv2) vu2.f.getValue()).a();
            Date first = a2.getFirst();
            int intValue = a2.getSecond().intValue();
            int intValue2 = ((Number) vu2.e.getValue()).intValue();
            Intrinsics.checkNotNullParameter(first, "time");
            StringBuilder sb = new StringBuilder();
            sb.append(intValue2);
            sb.append(first.getTime());
            byte[] bytes = sb.toString().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            int hashCode = bytes.hashCode();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("p" + intValue2);
            sb2.append("_");
            sb2.append(hashCode);
            if (intValue > 0) {
                sb2.append("_");
                sb2.append(intValue);
            }
            String sb3 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
            return sb3;
        }
    }

    /* compiled from: CacheModuleImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ vu2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(vu2 vu2) {
            super(0);
            this.this$0 = vu2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.f11420a + IOUtils.DIR_SEPARATOR_UNIX + this.this$0.b + IOUtils.DIR_SEPARATOR_UNIX + ((String) this.this$0.c.getValue());
        }
    }

    /* compiled from: CacheModuleImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<qv2> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final qv2 invoke() {
            return new qv2();
        }
    }

    /* compiled from: CacheModuleImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(Process.myPid());
        }
    }

    public vu2(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "cacheDir");
        Intrinsics.checkNotNullParameter(str2, "module");
        this.f11420a = str;
        this.b = str2;
    }

    @Override // com.oplus.aiunit.vision.uu2
    public final void a(File file) {
        Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        ((iu2) this.h.getValue()).getClass();
        iu2.b(file);
    }

    @Override // com.oplus.aiunit.vision.uu2
    public final File b(String str, String str2) {
        dw7 dw7;
        dw7 dw72;
        Object obj;
        FileResultCode fileResultCode;
        boolean z;
        Object obj2;
        FileResultCode fileResultCode2;
        boolean z2;
        Intrinsics.checkNotNullParameter(str, "prefix");
        Intrinsics.checkNotNullParameter(str2, "extension");
        Lazy lazy = this.h;
        String str3 = (String) this.d.getValue();
        ((iu2) lazy.getValue()).getClass();
        Intrinsics.checkNotNullParameter(str3, "dirPath");
        if (StringsKt.isBlank(str3)) {
            dw7 = new dw7(null, FileResultCode.ILLEGAL_PATH, null, 13);
        } else {
            File file = new File(str3);
            try {
                Result.Companion companion = Result.Companion;
                if (file.isFile() && file.exists()) {
                    file.delete();
                }
                if (!file.exists()) {
                    file.mkdirs();
                }
                obj2 = Result.m99constructorimpl(new dw7(file, null, null, 14));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r7 = Result.m102exceptionOrNullimpl(obj2);
            Object obj3 = obj2;
            if (r7 != null) {
                if (r7 instanceof IllegalArgumentException) {
                    fileResultCode2 = FileResultCode.ILLEGAL_ARGUMENT_EXCEPTION;
                } else if (r7 instanceof SecurityException) {
                    fileResultCode2 = FileResultCode.SECURITY_ERROR;
                } else {
                    if (r7 instanceof FileNotFoundException) {
                        z2 = true;
                    } else {
                        z2 = r7 instanceof NoSuchFileException;
                    }
                    if (z2) {
                        fileResultCode2 = FileResultCode.FILE_NOT_FOUND;
                    } else if (r7 instanceof IOException) {
                        fileResultCode2 = FileResultCode.IO_ERROR;
                    } else if (r7 instanceof OutOfMemoryError) {
                        fileResultCode2 = FileResultCode.OUT_OF_MEMORY;
                    } else {
                        fileResultCode2 = FileResultCode.EXCEPTION;
                    }
                }
                obj3 = new dw7(null, fileResultCode2, r7, 5);
            }
            dw7 = (dw7) obj3;
        }
        if (dw7.b != FileResultCode.OK) {
            kg8.u("CacheModuleImpl", null, new wu2(this, dw7), 2);
        }
        File file2 = (File) dw7.f3446a;
        if (file2 == null) {
            return null;
        }
        Pair<Date, Integer> a2 = ((qv2) this.g.getValue()).a();
        Date first = a2.getFirst();
        int intValue = a2.getSecond().intValue();
        Intrinsics.checkNotNullParameter(first, "time");
        Intrinsics.checkNotNullParameter(str, "prefix");
        Intrinsics.checkNotNullParameter(str2, "extension");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_");
        Intrinsics.checkNotNullParameter(first, "time");
        Intrinsics.checkNotNullParameter("yyyyMMddHHmmssSSS", "format");
        String format = new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.getDefault()).format(first);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        sb.append(format);
        if (intValue > 0) {
            sb.append("-");
            sb.append(intValue);
        }
        sb.append(".");
        sb.append(str2);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        ((iu2) lazy.getValue()).getClass();
        Intrinsics.checkNotNullParameter(file2, MapBundleKey.MapObjKey.OBJ_DIR);
        Intrinsics.checkNotNullParameter(sb2, "name");
        if (StringsKt.isBlank(sb2)) {
            dw72 = new dw7(null, FileResultCode.ILLEGAL_PATH, null, 13);
        } else {
            File file3 = new File(file2, sb2);
            try {
                Result.Companion companion3 = Result.Companion;
                if (file3.exists()) {
                    if (file3.isFile()) {
                        file3.delete();
                    } else {
                        iu2.a(file3);
                    }
                }
                file3.createNewFile();
                obj = Result.m99constructorimpl(new dw7(file3, null, null, 14));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            Object obj4 = obj;
            if (r1 != null) {
                if (r1 instanceof IllegalArgumentException) {
                    fileResultCode = FileResultCode.ILLEGAL_ARGUMENT_EXCEPTION;
                } else if (r1 instanceof SecurityException) {
                    fileResultCode = FileResultCode.SECURITY_ERROR;
                } else {
                    if (r1 instanceof FileNotFoundException) {
                        z = true;
                    } else {
                        z = r1 instanceof NoSuchFileException;
                    }
                    if (z) {
                        fileResultCode = FileResultCode.FILE_NOT_FOUND;
                    } else if (r1 instanceof IOException) {
                        fileResultCode = FileResultCode.IO_ERROR;
                    } else if (r1 instanceof OutOfMemoryError) {
                        fileResultCode = FileResultCode.OUT_OF_MEMORY;
                    } else {
                        fileResultCode = FileResultCode.EXCEPTION;
                    }
                }
                obj4 = new dw7(null, fileResultCode, r1, 5);
            }
            dw72 = (dw7) obj4;
        }
        if (dw72.b != FileResultCode.OK) {
            kg8.u("CacheModuleImpl", null, new a(str, str2, dw72), 2);
        }
        return (File) dw72.f3446a;
    }

    @Override // com.oplus.aiunit.vision.uu2
    public final void clear() {
        String str = (String) this.d.getValue();
        ((iu2) this.h.getValue()).getClass();
        Intrinsics.checkNotNullParameter(str, "path");
        iu2.a(new File(str));
    }
}
