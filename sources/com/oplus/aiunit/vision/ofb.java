package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;

/* compiled from: KeywordCacheDataObserver.java */
/* loaded from: classes7.dex */
public final class ofb {

    /* renamed from: a  reason: collision with root package name */
    public ut0 f8024a;
    public final yu0 b;
    public final CopyOnWriteArrayList c;

    public ofb(yu0 yu0) {
        Object obj;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.c = copyOnWriteArrayList;
        this.b = yu0;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(yu0.f12715a.getAll());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            yzb.i("AndesPrivateRepository", "[getAll] fail", r3);
            obj = CollectionsKt.emptyList();
        }
        List list = (List) obj;
        String f = yzb.f(currentTimeMillis);
        int size = list.size();
        yzb.a("AndesPrivateRepository", "[getAll] finish, " + f + ", entries.size: " + size);
        copyOnWriteArrayList.addAll(list);
        ArrayList a2 = vu0.a(this.c);
        a2.addAll(ot0.d(pq4.f8611a.K));
        nb7.h(a2, false);
    }
}
