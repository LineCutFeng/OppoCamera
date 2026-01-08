package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.d07;
import com.oplus.aiunit.vision.dj;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageSessionManager.kt */
@SourceDebugExtension({"SMAP\nCollageSessionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageSessionManager.kt\ncom/oplus/gallery/framework/collageability/session/CollageSessionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1#2:103\n1855#3,2:104\n*S KotlinDebug\n*F\n+ 1 CollageSessionManager.kt\ncom/oplus/gallery/framework/collageability/session/CollageSessionManager\n*L\n81#1:104,2\n*E\n"})
/* loaded from: classes9.dex */
public final class hg4 implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5048a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final Lazy c = LazyKt.lazy(g.INSTANCE);
    public final LinkedHashMap d = new LinkedHashMap();
    public final ReentrantReadWriteLock.ReadLock e;

    /* compiled from: CollageSessionManager.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<d07> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final d07 invoke() {
            d07.a.f3068a.getClass();
            b07 b07 = d07.a.C0143a.b;
            Intrinsics.checkNotNullParameter(b07, "sharedEgl");
            return uk9.a(b07.b) ? new dik(b07) : new e07();
        }
    }

    static {
        kg8 kg8 = kg8.f6299a;
        a aVar = new Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.hg4.a
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
                invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "p4");
                kg8 kg82 = kg8.f6299a;
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                kg8.b.c(str, str2, th, i, function0);
            }
        };
        b bVar = new Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.hg4.b
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
                invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "p4");
                kg8 kg82 = kg8.f6299a;
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                kg8.b.c(str, str2, th, i, function0);
            }
        };
        c cVar = new Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.hg4.c
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
                invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "p4");
                kg8 kg82 = kg8.f6299a;
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                kg8.b.c(str, str2, th, i, function0);
            }
        };
        d dVar = new Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.hg4.d
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
                invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "p4");
                kg8 kg82 = kg8.f6299a;
                Intrinsics.checkNotNullParameter(function0, "msgBlock");
                kg8.b.g(str, str2, th, i, function0);
            }
        };
        e eVar = new Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.hg4.e
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
                invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "p4");
                kg8.L(str, str2, th, i, function0);
            }
        };
        f fVar = new Function5<String, String, Throwable, Integer, Function0<? extends String>, Unit>(kg8) { // from class: com.oplus.aiunit.vision.hg4.f
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, Integer num, Function0<? extends String> function0) {
                invoke(str, str2, th, num.intValue(), (Function0<String>) function0);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, String str2, Throwable th, int i, Function0<String> function0) {
                Intrinsics.checkNotNullParameter(function0, "p4");
                kg8.p(str, str2, th, i, function0);
            }
        };
        dj.b bVar2 = dj.f3296a;
        Function5<? super String, ? super String, ? super Throwable, ? super Integer, ? super Function0<String>, Unit> function5 = cj.f2810a;
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        cj.f2810a = aVar;
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        cj.b = bVar;
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        cj.c = cVar;
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        cj.d = dVar;
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        cj.e = eVar;
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        cj.f = fVar;
    }

    public hg4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5048a = context;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        Intrinsics.checkNotNullExpressionValue(reentrantReadWriteLock.readLock(), "readLock(...)");
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
        this.e = readLock;
    }

    /* JADX INFO: finally extract failed */
    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b.compareAndSet(false, true)) {
            ReentrantReadWriteLock.ReadLock readLock = this.e;
            readLock.lock();
            LinkedHashMap linkedHashMap = this.d;
            try {
                List<AutoCloseable> list = CollectionsKt.toList(linkedHashMap.values());
                linkedHashMap.clear();
                readLock.unlock();
                for (AutoCloseable autoCloseable : list) {
                    autoCloseable.close();
                }
                ((d07) this.c.getValue()).release();
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        }
    }

    public final void e6(fg4 fg4) {
        Intrinsics.checkNotNullParameter(fg4, "session");
        ReentrantReadWriteLock.ReadLock readLock = this.e;
        readLock.lock();
        try {
            fg4 fg42 = (fg4) this.d.remove(fg4.getId());
            if (fg42 != null) {
                fg42.close();
            }
        } finally {
            readLock.unlock();
        }
    }
}
