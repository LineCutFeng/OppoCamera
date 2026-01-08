package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;

/* compiled from: FileProcessManager.kt */
@SourceDebugExtension({"SMAP\nFileProcessManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileProcessManager.kt\ncom/oplus/gallery/business_lib/fileprocessor/FileProcessManager\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,108:1\n32#2,2:109\n32#2,2:111\n*S KotlinDebug\n*F\n+ 1 FileProcessManager.kt\ncom/oplus/gallery/business_lib/fileprocessor/FileProcessManager\n*L\n65#1:109,2\n78#1:111,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wv7 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f11873a = LazyKt.lazy(a.INSTANCE);
    public static final CopyOnWriteArrayList<mp1> b = new CopyOnWriteArrayList<>();

    /* compiled from: FileProcessManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorCoroutineDispatcher invoke() {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new lwh("singleFileProcess", 0));
            Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return ExecutorsKt.from(newSingleThreadExecutor);
        }
    }

    @JvmStatic
    public static final mp1 a(int i, int i2) {
        Iterator<mp1> it = b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            mp1 next = it.next();
            if (i == next.f7267a && next.b.size() == 1 && next.b.get(0).intValue() == i2) {
                return next;
            }
        }
        return null;
    }

    public static ExecutorCoroutineDispatcher b(Dispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "<this>");
        return (ExecutorCoroutineDispatcher) f11873a.getValue();
    }

    @JvmStatic
    public static final void c(mp1 mp1) {
        CoroutineContext coroutineContext;
        b.add(mp1);
        y41 y41 = y41.f12395a;
        if (mp1.c) {
            coroutineContext = tfj.i(Dispatchers.INSTANCE);
        } else {
            coroutineContext = b(Dispatchers.INSTANCE);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, coroutineContext, null, new xv7(mp1, null), 2, null);
    }
}
