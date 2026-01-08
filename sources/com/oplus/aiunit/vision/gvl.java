package com.oplus.aiunit.vision;

import android.content.Context;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.abilities.caching.module.FileResultCode;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.NoSuchFileException;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: TemporaryFileCache.kt */
@SourceDebugExtension({"SMAP\nTemporaryFileCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemporaryFileCache.kt\ncom/oplus/gallery/framework/abilities/caching/TemporaryFileCache\n+ 2 CacheFileOperator.kt\ncom/oplus/gallery/framework/abilities/caching/module/CacheFileOperator$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n148#2:123\n149#2,18:125\n1#3:124\n*S KotlinDebug\n*F\n+ 1 TemporaryFileCache.kt\ncom/oplus/gallery/framework/abilities/caching/TemporaryFileCache\n*L\n112#1:123\n112#1:125,18\n112#1:124\n*E\n"})
/* loaded from: classes9.dex */
public final class gvl implements g5a.d {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4808a;
    public final Lazy b = LazyKt.lazy(new a(this));
    public final Lazy c = LazyKt.lazy(e.INSTANCE);
    public final Lazy d = LazyKt.lazy(new b(this));

    /* compiled from: TemporaryFileCache.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ gvl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gvl gvl) {
            super(0);
            this.this$0 = gvl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.f4808a.getCacheDir().getAbsolutePath() + "/cachingability";
        }
    }

    /* compiled from: TemporaryFileCache.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<xu2> {
        final /* synthetic */ gvl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gvl gvl) {
            super(0);
            this.this$0 = gvl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xu2 invoke() {
            return new xu2((String) this.this$0.b.getValue());
        }
    }

    /* compiled from: TemporaryFileCache.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ dw7<Boolean> $fileResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(dw7<Boolean> dw7) {
            super(0);
            this.$fileResult = dw7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clear] deleteAllModuleIfNeeded fail, code=" + this.$fileResult.b + " msg=" + this.$fileResult.c + " throwable=" + this.$fileResult.d;
        }
    }

    /* compiled from: TemporaryFileCache.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<String, Boolean> {
        final /* synthetic */ gvl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(gvl gvl) {
            super(1);
            this.this$0 = gvl;
        }

        public final Boolean invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "moduleName");
            return Boolean.valueOf(((xu2) this.this$0.d.getValue()).a(str) == null);
        }
    }

    /* compiled from: TemporaryFileCache.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<iu2> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final iu2 invoke() {
            return new iu2();
        }
    }

    public gvl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4808a = context;
    }

    @Override // com.oplus.aiunit.vision.g5a.d
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "module");
        xu2 xu2 = (xu2) this.d.getValue();
        xu2.getClass();
        Intrinsics.checkNotNullParameter(str, "module");
        ReentrantReadWriteLock.ReadLock readLock = xu2.d;
        readLock.lock();
        LinkedHashMap linkedHashMap = xu2.b;
        try {
            uu2 uu2 = (uu2) linkedHashMap.get(str);
            if (uu2 != null) {
                uu2.clear();
                uu2 uu22 = (uu2) linkedHashMap.remove(str);
            }
        } finally {
            readLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.g5a.d
    public final uu2 b(String str) {
        Intrinsics.checkNotNullParameter(str, "module");
        Lazy lazy = this.d;
        uu2 a2 = ((xu2) lazy.getValue()).a(str);
        if (a2 == null) {
            xu2 xu2 = (xu2) lazy.getValue();
            xu2.getClass();
            Intrinsics.checkNotNullParameter(str, "module");
            ReentrantReadWriteLock.ReadLock readLock = xu2.d;
            readLock.lock();
            try {
                a2 = new vu2(xu2.f12272a, str);
                xu2.b.put(str, a2);
            } finally {
                readLock.unlock();
            }
        }
        return a2;
    }

    @Override // com.oplus.aiunit.vision.g5a.d
    public final void clear() {
        dw7 dw7;
        dw7 dw72;
        FileResultCode fileResultCode;
        boolean z;
        String str = (String) this.b.getValue();
        d dVar = new d(this);
        Lazy lazy = this.c;
        ((iu2) lazy.getValue()).getClass();
        Intrinsics.checkNotNullParameter(str, "path");
        if (StringsKt.isBlank(str)) {
            dw7 = new dw7(null, FileResultCode.ILLEGAL_PATH, null, 13);
        } else {
            dw7 = iu2.c(new File(str));
        }
        if (dw7.b == FileResultCode.OK) {
            File[] listFiles = new File(str).listFiles();
            if (listFiles == null) {
                dw7 = new dw7(null, null, null, 15);
            } else {
                hvl hvl = new hvl(listFiles, this, dVar);
                ((iu2) lazy.getValue()).getClass();
                Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_DIR);
                Intrinsics.checkNotNullParameter(hvl, "block");
                try {
                    Result.Companion companion = Result.Companion;
                    RandomAccessFile randomAccessFile = new RandomAccessFile(str.concat("/.lock"), "rw");
                    FileLock lock = randomAccessFile.getChannel().lock();
                    hvl.invoke();
                    Unit unit = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(lock, null);
                    CloseableKt.closeFinally(randomAccessFile, null);
                    dw72 = Result.m99constructorimpl(new dw7(Boolean.TRUE, null, null, 14));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    dw72 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(dw72);
                if (r0 != null) {
                    if (r0 instanceof IllegalArgumentException) {
                        fileResultCode = FileResultCode.ILLEGAL_ARGUMENT_EXCEPTION;
                    } else if (r0 instanceof SecurityException) {
                        fileResultCode = FileResultCode.SECURITY_ERROR;
                    } else {
                        if (r0 instanceof FileNotFoundException) {
                            z = true;
                        } else {
                            z = r0 instanceof NoSuchFileException;
                        }
                        if (z) {
                            fileResultCode = FileResultCode.FILE_NOT_FOUND;
                        } else if (r0 instanceof IOException) {
                            fileResultCode = FileResultCode.IO_ERROR;
                        } else if (r0 instanceof OutOfMemoryError) {
                            fileResultCode = FileResultCode.OUT_OF_MEMORY;
                        } else {
                            fileResultCode = FileResultCode.EXCEPTION;
                        }
                    }
                    dw72 = new dw7(null, fileResultCode, r0, 5);
                }
                dw7 = (dw7) dw72;
            }
        }
        if (dw7.b != FileResultCode.OK) {
            kg8.i("TemporaryFileCache", new c(dw7), 2);
        }
    }
}
