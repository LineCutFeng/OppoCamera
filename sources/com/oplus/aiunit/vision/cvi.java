package com.oplus.aiunit.vision;

import android.util.LruCache;
import java.util.Queue;

/* compiled from: RequestFireWall.java */
/* loaded from: classes11.dex */
public final class cvi {

    /* renamed from: a  reason: collision with root package name */
    public final int f3008a;
    public final long b;
    public final LruCache<String, Queue<Long>> c = new LruCache<>(100);

    /* compiled from: RequestFireWall.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f3009a = Math.max(120, 0);
        public final long b = Math.max(120000L, 0L);
    }

    public cvi(a aVar) {
        this.f3008a = aVar.f3009a;
        this.b = aVar.b;
    }
}
