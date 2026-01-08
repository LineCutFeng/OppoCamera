package com.baidu.platform.comapi.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: BMEventBus.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f1163a = new a();
    private final Map<Class<?>, CopyOnWriteArraySet<b>> b = new HashMap();
    private final Map<Class<?>, Object> c = new HashMap();

    /* compiled from: BMEventBus.java */
    /* renamed from: com.baidu.platform.comapi.util.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0051a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f1165a;
        final /* synthetic */ Object b;

        public RunnableC0051a(b bVar, Object obj) {
            this.f1165a = bVar;
            this.b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a(this.f1165a, this.b);
        }
    }

    /* compiled from: BMEventBus.java */
    /* loaded from: classes.dex */
    public class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final c f1167a;

        @Override // com.baidu.platform.comapi.util.a.c
        public void a(Object obj) {
            this.f1167a.a(obj);
        }

        public boolean equals(Object obj) {
            return this.f1167a.equals(obj);
        }
    }

    /* compiled from: BMEventBus.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(Object obj);
    }

    private a() {
    }

    public static a a() {
        return f1163a;
    }

    public void a(Object obj) {
        CopyOnWriteArraySet<b> copyOnWriteArraySet;
        if (this.b.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.b.get(obj.getClass());
            }
            Iterator<b> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                MapTaskManager.postToMainThread(new RunnableC0051a(it.next(), obj), 0);
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(c cVar, Object obj) {
        cVar.a(obj);
    }
}
