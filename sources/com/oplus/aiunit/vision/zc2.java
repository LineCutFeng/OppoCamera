package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.x2b;
import com.oplus.breakpad.BreakpadManager;
import com.oplus.breakpad.SceneCrashInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FileTreeWalk;
import kotlin.io.FilesKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* compiled from: BreakpadMaster.kt */
@SourceDebugExtension({"SMAP\nBreakpadMaster.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BreakpadMaster.kt\ncom/oplus/breakpad/BreakpadMaster\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,492:1\n1313#2,2:493\n1774#3,3:495\n1777#3:499\n1#4:498\n*S KotlinDebug\n*F\n+ 1 BreakpadMaster.kt\ncom/oplus/breakpad/BreakpadMaster\n*L\n459#1:493,2\n470#1:495,3\n470#1:499\n*E\n"})
/* loaded from: classes7.dex */
public final class zc2 {
    public static Boolean e;

    /* renamed from: a  reason: collision with root package name */
    public static final zc2 f12928a = new zc2();
    public static final ConcurrentHashMap<String, List<SceneCrashInfo>> b = new ConcurrentHashMap<>();
    public static final ReentrantLock c = new ReentrantLock();
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final ConcurrentHashMap<String, Boolean> f = new ConcurrentHashMap<>();

    /* compiled from: BreakpadMaster.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function1<File, Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Boolean invoke(File file) {
            Intrinsics.checkNotNullParameter(file, "it");
            return Boolean.valueOf(file.isFile());
        }
    }

    /* compiled from: BreakpadMaster.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function1<File, Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final Boolean invoke(File file) {
            Intrinsics.checkNotNullParameter(file, "it");
            return Boolean.valueOf(CollectionsKt.listOf("cb").contains(FilesKt.getExtension(file)));
        }
    }

    public static String a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String a2 = vdo.a(sb, File.separator, "crashFolder");
        File file = new File(a2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return a2;
    }

    public static void b() {
        if (d.compareAndSet(false, true)) {
            ReentrantLock reentrantLock = c;
            reentrantLock.lock();
            try {
                kg8.e("BreakpadMaster", "initialize: with lock", null);
                BreakpadManager.registerBreakpad(null);
                zc2 zc2 = f12928a;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                zc2.getClass();
                BreakpadManager.setCrashFolder(a(context));
                c();
                kg8.e("BreakpadMaster", "initialize: finished", null);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public static void c() {
        int i;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        FileTreeWalk fileTreeWalk = FilesKt__FileTreeWalkKt.walk$default(new File(a(context)), null, 1, null);
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (File file : SequencesKt.filter(SequencesKt.filter(fileTreeWalk.maxDepth(1), a.INSTANCE), b.INSTANCE)) {
            f12928a.getClass();
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 0;
            aVar.b = 22;
            aVar.e.put("no-notify", "1");
            aVar.f = new uc2((SceneCrashInfo) ydb.c(FilesKt__FileReadWriteKt.readText$default(new File(file.getPath()), null, 1, null), SceneCrashInfo.class), 0);
            new x2b(aVar).a();
            arrayList.add(new File(file.getPath()));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File file2 = (File) it.next();
            if (file2.exists()) {
                file2.delete();
            }
        }
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            Iterator it2 = arrayList.iterator();
            i = 0;
            while (it2.hasNext()) {
                File file3 = (File) it2.next();
                boolean exists = file3.exists();
                if (exists) {
                    file3.delete();
                }
                if (exists && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        Integer valueOf = Integer.valueOf(i);
        if (valueOf.intValue() <= 0) {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            valueOf.intValue();
            u7n.b(null, 22, 0);
        }
    }

    public static void d(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        BreakpadManager.setFilePath(str);
    }
}
