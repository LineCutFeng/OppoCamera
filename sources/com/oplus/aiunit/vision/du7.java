package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.oplus.dmp.sdk.BusinessConstants;
import java.io.BufferedWriter;
import java.io.File;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: FileChannel.kt */
@SourceDebugExtension({"SMAP\nFileChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileChannel.kt\ncom/oplus/gallery/foundation/util/debug/logger/FileChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,358:1\n152#1,25:359\n152#1,25:384\n152#1,25:409\n152#1,25:434\n152#1,25:459\n159#1,18:484\n169#1,8:502\n1#2:510\n13374#3,3:511\n*S KotlinDebug\n*F\n+ 1 FileChannel.kt\ncom/oplus/gallery/foundation/util/debug/logger/FileChannel\n*L\n88#1:359,25\n103#1:384,25\n118#1:409,25\n133#1:434,25\n148#1:459,25\n152#1:484,18\n162#1:502,8\n301#1:511,3\n*E\n"})
/* loaded from: classes9.dex */
public final class du7 {
    public final DateTimeFormatter b;
    public final DateTimeFormatter c;
    public File g;
    public BufferedWriter h;

    /* renamed from: a  reason: collision with root package name */
    public final String f3418a = "android_log";
    public final String d = String.valueOf(Process.myPid());
    public a e = a.NORMAL;
    public final Lazy f = LazyKt.lazy(new eu7(this));
    public final boolean i = true;

    /* compiled from: FileChannel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ERROR = new a("ERROR", 0);
        public static final a NORMAL = new a("NORMAL", 1);

        private static final /* synthetic */ a[] $values() {
            return new a[]{ERROR, NORMAL};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: FileChannel.kt */
    /* loaded from: classes9.dex */
    public static final class b implements Comparator<File> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(File file, File file2) {
            File file3 = file;
            File file4 = file2;
            Intrinsics.checkNotNullParameter(file3, BusinessConstants.AI_RECALL_RESOURCE_FILE);
            Intrinsics.checkNotNullParameter(file4, "newFile");
            if (file3.lastModified() < file4.lastModified()) {
                return 1;
            }
            if (file3.lastModified() == file4.lastModified()) {
                return 0;
            }
            return -1;
        }
    }

    /* compiled from: FileChannel.kt */
    /* loaded from: classes9.dex */
    public final class c implements Handler.Callback {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:39:0x00c4  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x00c8  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00d5 A[Catch: IOException -> 0x00f2, TryCatch #0 {IOException -> 0x00f2, blocks: (B:44:0x00d1, B:46:0x00d5, B:48:0x00d9, B:50:0x00df, B:51:0x00eb), top: B:55:0x00d1 }] */
        /* JADX WARNING: Removed duplicated region for block: B:51:0x00eb A[Catch: IOException -> 0x00f2, TRY_LEAVE, TryCatch #0 {IOException -> 0x00f2, blocks: (B:44:0x00d1, B:46:0x00d5, B:48:0x00d9, B:50:0x00df, B:51:0x00eb), top: B:55:0x00d1 }] */
        @Override // android.os.Handler.Callback
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean handleMessage(android.os.Message r10) {
            /*
            // Method dump skipped, instructions count: 258
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.du7.c.handleMessage(android.os.Message):boolean");
        }
    }

    public du7() {
        Intrinsics.checkNotNullParameter("android_log", "fileDir");
        DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern("MM-dd HH:mm:ss.SSSSSS");
        Intrinsics.checkNotNullExpressionValue(ofPattern, "ofPattern(...)");
        this.b = ofPattern;
        DateTimeFormatter ofPattern2 = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss.SSS");
        Intrinsics.checkNotNullExpressionValue(ofPattern2, "ofPattern(...)");
        this.c = ofPattern2;
    }

    public static final String a(du7 du7) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(externalCacheDir.getAbsolutePath());
        return vdo.a(sb, File.separator, "Log");
    }

    public static String e(String str) {
        List list;
        String str2;
        if (TextUtils.isEmpty(str) || str == null || (list = StringsKt__StringsKt.split$default(str, new String[]{".txt"}, false, 0, 6, (Object) null)) == null || (str2 = (String) list.get(0)) == null) {
            return "";
        }
        return str2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x006b, code lost:
        if (r4 == null) goto L_0x006d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.lang.String r4, java.lang.Throwable r5, kotlin.jvm.functions.Function0<java.lang.String> r6) {
        /*
            r3 = this;
            java.lang.String r0 = "msgBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r3.i
            if (r0 != 0) goto L_0x000a
            return
        L_0x000a:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            java.time.LocalDateTime r1 = java.time.LocalDateTime.now()
            java.time.format.DateTimeFormatter r2 = r3.b
            java.lang.String r1 = r1.format(r2)
            r0.<init>(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            java.lang.String r2 = r3.d
            r0.append(r2)
            r0.append(r1)
            int r1 = android.os.Process.myTid()
            r0.append(r1)
            java.lang.String r1 = " D "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = ": "
            r0.append(r4)
            java.lang.Object r4 = r6.invoke()
            java.lang.String r4 = (java.lang.String) r4
            r0.append(r4)
            if (r5 == 0) goto L_0x006d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r5.getMessage()
            r4.append(r6)
            r6 = 32
            r4.append(r6)
            java.lang.StackTraceElement[] r5 = r5.getStackTrace()
            java.lang.String r6 = "getStackTrace(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            r6 = 0
            java.lang.Object r5 = kotlin.collections.ArraysKt.getOrNull(r5, r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            if (r4 != 0) goto L_0x006f
        L_0x006d:
            java.lang.String r4 = ""
        L_0x006f:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            android.os.Handler r5 = r3.d()
            r6 = 1
            android.os.Message r4 = android.os.Message.obtain(r5, r6, r4)
            r4.sendToTarget()
            android.os.Handler r4 = r3.d()
            r5 = 2
            r4.removeMessages(r5)
            android.os.Handler r3 = r3.d()
            r0 = 5000(0x1388, double:2.4703E-320)
            r3.sendEmptyMessageDelayed(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.du7.b(java.lang.String, java.lang.Throwable, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x006b, code lost:
        if (r4 == null) goto L_0x006d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.lang.String r4, java.lang.Throwable r5, kotlin.jvm.functions.Function0<java.lang.String> r6) {
        /*
            r3 = this;
            java.lang.String r0 = "msgBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r3.i
            if (r0 != 0) goto L_0x000a
            return
        L_0x000a:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            java.time.LocalDateTime r1 = java.time.LocalDateTime.now()
            java.time.format.DateTimeFormatter r2 = r3.b
            java.lang.String r1 = r1.format(r2)
            r0.<init>(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            java.lang.String r2 = r3.d
            r0.append(r2)
            r0.append(r1)
            int r1 = android.os.Process.myTid()
            r0.append(r1)
            java.lang.String r1 = " E "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = ": "
            r0.append(r4)
            java.lang.Object r4 = r6.invoke()
            java.lang.String r4 = (java.lang.String) r4
            r0.append(r4)
            if (r5 == 0) goto L_0x006d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r5.getMessage()
            r4.append(r6)
            r6 = 32
            r4.append(r6)
            java.lang.StackTraceElement[] r5 = r5.getStackTrace()
            java.lang.String r6 = "getStackTrace(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            r6 = 0
            java.lang.Object r5 = kotlin.collections.ArraysKt.getOrNull(r5, r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            if (r4 != 0) goto L_0x006f
        L_0x006d:
            java.lang.String r4 = ""
        L_0x006f:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            android.os.Handler r5 = r3.d()
            r6 = 1
            android.os.Message r4 = android.os.Message.obtain(r5, r6, r4)
            r4.sendToTarget()
            android.os.Handler r4 = r3.d()
            r5 = 2
            r4.removeMessages(r5)
            android.os.Handler r3 = r3.d()
            r0 = 5000(0x1388, double:2.4703E-320)
            r3.sendEmptyMessageDelayed(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.du7.c(java.lang.String, java.lang.Throwable, kotlin.jvm.functions.Function0):void");
    }

    @VisibleForTesting
    public final Handler d() {
        return (Handler) this.f.getValue();
    }

    public final void f(boolean z) {
        File[] fileArr;
        String parent;
        File file = this.g;
        if (file == null || (parent = file.getParent()) == null) {
            fileArr = null;
        } else {
            fileArr = new File(parent).listFiles();
        }
        if (fileArr != null) {
            Arrays.sort(fileArr, new b());
            ci5.a(ddo.a("trimFiles before delete isForceDelete = ", z, " files size = "), fileArr.length, "FileChannel");
            int length = fileArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                File file2 = fileArr[i];
                int i3 = i2 + 1;
                if (i2 >= 9 || (z && i2 == fileArr.length - 1)) {
                    Log.w("FileChannel", "[trimFiles] delete log ".concat(e(file2.getName())));
                    file2.delete();
                }
                i++;
                i2 = i3;
            }
            Unit unit = Unit.INSTANCE;
            ci5.a(new StringBuilder("trimFiles after delete files size = "), fileArr.length, "FileChannel");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x006b, code lost:
        if (r4 == null) goto L_0x006d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(java.lang.String r4, java.lang.Throwable r5, kotlin.jvm.functions.Function0<java.lang.String> r6) {
        /*
            r3 = this;
            java.lang.String r0 = "msgBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r3.i
            if (r0 != 0) goto L_0x000a
            return
        L_0x000a:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            java.time.LocalDateTime r1 = java.time.LocalDateTime.now()
            java.time.format.DateTimeFormatter r2 = r3.b
            java.lang.String r1 = r1.format(r2)
            r0.<init>(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            java.lang.String r2 = r3.d
            r0.append(r2)
            r0.append(r1)
            int r1 = android.os.Process.myTid()
            r0.append(r1)
            java.lang.String r1 = " V "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = ": "
            r0.append(r4)
            java.lang.Object r4 = r6.invoke()
            java.lang.String r4 = (java.lang.String) r4
            r0.append(r4)
            if (r5 == 0) goto L_0x006d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r5.getMessage()
            r4.append(r6)
            r6 = 32
            r4.append(r6)
            java.lang.StackTraceElement[] r5 = r5.getStackTrace()
            java.lang.String r6 = "getStackTrace(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            r6 = 0
            java.lang.Object r5 = kotlin.collections.ArraysKt.getOrNull(r5, r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            if (r4 != 0) goto L_0x006f
        L_0x006d:
            java.lang.String r4 = ""
        L_0x006f:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            android.os.Handler r5 = r3.d()
            r6 = 1
            android.os.Message r4 = android.os.Message.obtain(r5, r6, r4)
            r4.sendToTarget()
            android.os.Handler r4 = r3.d()
            r5 = 2
            r4.removeMessages(r5)
            android.os.Handler r3 = r3.d()
            r0 = 5000(0x1388, double:2.4703E-320)
            r3.sendEmptyMessageDelayed(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.du7.g(java.lang.String, java.lang.Throwable, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x006b, code lost:
        if (r4 == null) goto L_0x006d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(java.lang.String r4, java.lang.Throwable r5, kotlin.jvm.functions.Function0<java.lang.String> r6) {
        /*
            r3 = this;
            java.lang.String r0 = "msgBlock"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r3.i
            if (r0 != 0) goto L_0x000a
            return
        L_0x000a:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            java.time.LocalDateTime r1 = java.time.LocalDateTime.now()
            java.time.format.DateTimeFormatter r2 = r3.b
            java.lang.String r1 = r1.format(r2)
            r0.<init>(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            java.lang.String r2 = r3.d
            r0.append(r2)
            r0.append(r1)
            int r1 = android.os.Process.myTid()
            r0.append(r1)
            java.lang.String r1 = " W "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = ": "
            r0.append(r4)
            java.lang.Object r4 = r6.invoke()
            java.lang.String r4 = (java.lang.String) r4
            r0.append(r4)
            if (r5 == 0) goto L_0x006d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = r5.getMessage()
            r4.append(r6)
            r6 = 32
            r4.append(r6)
            java.lang.StackTraceElement[] r5 = r5.getStackTrace()
            java.lang.String r6 = "getStackTrace(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            r6 = 0
            java.lang.Object r5 = kotlin.collections.ArraysKt.getOrNull(r5, r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            if (r4 != 0) goto L_0x006f
        L_0x006d:
            java.lang.String r4 = ""
        L_0x006f:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            android.os.Handler r5 = r3.d()
            r6 = 1
            android.os.Message r4 = android.os.Message.obtain(r5, r6, r4)
            r4.sendToTarget()
            android.os.Handler r4 = r3.d()
            r5 = 2
            r4.removeMessages(r5)
            android.os.Handler r3 = r3.d()
            r0 = 5000(0x1388, double:2.4703E-320)
            r3.sendEmptyMessageDelayed(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.du7.h(java.lang.String, java.lang.Throwable, kotlin.jvm.functions.Function0):void");
    }
}
