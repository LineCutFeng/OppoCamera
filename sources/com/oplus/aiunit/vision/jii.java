package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecoveryAIData.kt */
@SourceDebugExtension({"SMAP\nRecoveryAIData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoveryAIData.kt\ncom/oplus/gallery/phoneclonepage/br/ai/RecoveryAIData\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n13309#2,2:269\n1855#3,2:271\n1#4:273\n*S KotlinDebug\n*F\n+ 1 RecoveryAIData.kt\ncom/oplus/gallery/phoneclonepage/br/ai/RecoveryAIData\n*L\n114#1:269,2\n155#1:271,2\n*E\n"})
/* loaded from: classes9.dex */
public final class jii {
    public static final Lazy<jii> d = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList<nk1> f5911a = new CopyOnWriteArrayList<>();
    public final Object b = new Object();
    public volatile boolean c = true;

    /* compiled from: RecoveryAIData.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<jii> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final jii invoke() {
            return new jii();
        }
    }

    public static void a(Context context, String str, boolean z, boolean z2) {
        File externalFilesDir = context.getExternalFilesDir("backupRestore");
        if (externalFilesDir == null) {
            return;
        }
        if (z) {
            b(externalFilesDir);
            return;
        }
        kg8.b("RecoveryAIData", 3, "brFolder " + str);
        c(externalFilesDir, new File(externalFilesDir, str), z2);
    }

    public static void b(File file) {
        Object obj;
        Object obj2;
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    Intrinsics.checkNotNull(file2);
                    b(file2);
                    try {
                        Result.Companion companion = Result.Companion;
                        obj2 = Result.m99constructorimpl(Boolean.valueOf(file2.delete()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r2 = Result.m102exceptionOrNullimpl(obj2);
                    if (r2 != null) {
                        kk.c("deleteAllFiles isDirectory ", r2, "RecoveryAIData", null);
                    }
                } else if (file2.exists()) {
                    Intrinsics.checkNotNull(file2);
                    b(file2);
                    try {
                        Result.Companion companion3 = Result.Companion;
                        obj = Result.m99constructorimpl(Boolean.valueOf(file2.delete()));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable r22 = Result.m102exceptionOrNullimpl(obj);
                    if (r22 != null) {
                        kk.c("deleteAllFiles isFile ", r22, "RecoveryAIData", null);
                    }
                }
            }
        }
    }

    public static void c(File file, File file2, boolean z) {
        Object obj;
        Object obj2;
        File[] listFiles;
        File file3 = null;
        if (z) {
            if (file2.exists() && file2.isDirectory() && (listFiles = file2.listFiles()) != null) {
                for (File file4 : listFiles) {
                    if (file4.isFile()) {
                        file4.delete();
                    }
                }
            }
            d(file2);
            String parent = file2.getParent();
            if (parent != null) {
                file3 = new File(parent);
            }
            if (file3 != null) {
                d(file3);
                return;
            }
            return;
        }
        File[] listFiles2 = file.listFiles();
        if (listFiles2 != null) {
            for (File file5 : listFiles2) {
                if (file5.isDirectory()) {
                    if (!Intrinsics.areEqual(file5.getAbsolutePath(), file2.getAbsolutePath())) {
                        Intrinsics.checkNotNull(file5);
                        c(file5, file2, false);
                        try {
                            Result.Companion companion = Result.Companion;
                            obj2 = Result.m99constructorimpl(Boolean.valueOf(file5.delete()));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r3 = Result.m102exceptionOrNullimpl(obj2);
                        if (r3 != null) {
                            kk.c("deleteAllFilesIfContainerPickFile isDirectory ", r3, "RecoveryAIData", null);
                        }
                    }
                } else if (file5.exists()) {
                    try {
                        Result.Companion companion3 = Result.Companion;
                        obj = Result.m99constructorimpl(Boolean.valueOf(file5.delete()));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable r32 = Result.m102exceptionOrNullimpl(obj);
                    if (r32 != null) {
                        kk.c("deleteAllFiles isFile ", r32, "RecoveryAIData", null);
                    }
                }
            }
        }
    }

    public static void d(File file) {
        if (file.exists() && file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        Intrinsics.checkNotNull(file2);
                        d(file2);
                    } else {
                        file2.delete();
                    }
                }
            }
            file.delete();
        }
    }
}
