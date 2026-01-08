package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CacheCleanUpTask.kt */
@SourceDebugExtension({"SMAP\nCacheCleanUpTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheCleanUpTask.kt\ncom/oplus/gallery/foundation/cache/diskcache/cleanup/CacheCleanUpTask\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n17#2,6:124\n17#2,5:130\n22#2:137\n17#2,6:140\n32#3,2:135\n1855#4,2:138\n*S KotlinDebug\n*F\n+ 1 CacheCleanUpTask.kt\ncom/oplus/gallery/foundation/cache/diskcache/cleanup/CacheCleanUpTask\n*L\n37#1:124,6\n65#1:130,5\n65#1:137\n107#1:140,6\n66#1:135,2\n85#1:138,2\n*E\n"})
/* loaded from: classes9.dex */
public final class bu2 implements e5a {

    /* renamed from: a  reason: collision with root package name */
    public final d5a f2522a;
    public long b = -1;
    public int c;

    /* compiled from: CacheCleanUpTask.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $costTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$costTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return tmc.a(new StringBuilder("[run] finish cache clean up, cost "), this.$costTime, " ms");
        }
    }

    public bu2(qn1 qn1) {
        Intrinsics.checkNotNullParameter(qn1, "cacheCleanUpStrategy");
        this.f2522a = qn1;
    }

    public final String a() {
        return "CacheCleanUpTask_" + this.f2522a.getTag();
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        Object obj;
        long j;
        boolean z;
        Object obj2;
        d5a d5a = this.f2522a;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            tt7 c = d5a.c();
            if (!c.e()) {
                kg8.u(a(), null, new yt2(c), 2);
            } else {
                long currentTimeMillis2 = System.currentTimeMillis();
                File file = c.b;
                Intrinsics.checkNotNullExpressionValue(file, "getFile(...)");
                Iterator<File> it = FilesKt__FileTreeWalkKt.walk$default(file, null, 1, null).iterator();
                while (it.hasNext()) {
                    File next = it.next();
                    if (next.isFile()) {
                        arrayList.add(new tt7(next));
                    }
                }
                kg8.i(a(), new zt2(c, System.currentTimeMillis() - currentTimeMillis2), 2);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.u(a(), null, new au2(r6), 2);
        }
        if (arrayList.isEmpty()) {
            kg8.P(a(), null, new ut2(this), 2);
            j = -1;
        } else {
            Iterator it2 = arrayList.iterator();
            long j2 = 0;
            while (it2.hasNext()) {
                j2 += ((tt7) it2.next()).t();
            }
            j = j2;
        }
        this.b = j;
        this.c = arrayList.size();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            tt7 tt7 = (tt7) it3.next();
            Intrinsics.checkNotNullParameter(tt7, "cacheFileToCheck");
            try {
                Result.Companion companion3 = Result.Companion;
                z = d5a.a(tt7, this.b, this.c);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                if (vp1.c(th2) != null) {
                    kg8.u(a(), null, new vt2(tt7), 2);
                }
                z = false;
            }
            if (z) {
                Intrinsics.checkNotNullParameter(tt7, "cacheFileToClean");
                try {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    d5a.b(tt7);
                    kg8.i(a(), new wt2(System.currentTimeMillis() - currentTimeMillis3, tt7), 2);
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion5 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m102exceptionOrNullimpl(obj2) != null) {
                    kg8.u(a(), null, new xt2(tt7), 2);
                }
            }
        }
        kg8.i(a(), new a(System.currentTimeMillis() - currentTimeMillis), 2);
    }
}
