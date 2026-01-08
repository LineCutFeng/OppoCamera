package com.oplus.aiunit.vision;

import java.util.List;

/* compiled from: OnLoadingListenerProxy.java */
/* loaded from: classes11.dex */
public final class qae<T> implements pae<T> {

    /* renamed from: a  reason: collision with root package name */
    public final pae<T> f8888a;

    /* compiled from: OnLoadingListenerProxy.java */
    /* loaded from: classes11.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f8889a;
        public final /* synthetic */ List b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(int i, List list) {
            this.f8889a = i;
            this.b = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            qae.this.f8888a.j(this.f8889a, this.b);
        }
    }

    /* compiled from: OnLoadingListenerProxy.java */
    /* loaded from: classes11.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Object f8890a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(Object obj) {
            this.f8890a = obj;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: com.oplus.aiunit.vision.pae<T> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            qae.this.f8888a.o(this.f8890a);
        }
    }

    /* compiled from: OnLoadingListenerProxy.java */
    /* loaded from: classes11.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f8891a;
        public final /* synthetic */ Object b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c(int i, Object obj) {
            this.f8891a = i;
            this.b = obj;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: com.oplus.aiunit.vision.pae<T> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            qae.this.f8888a.b(this.f8891a, this.b);
        }
    }

    /* compiled from: OnLoadingListenerProxy.java */
    /* loaded from: classes11.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f8892a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d(int i) {
            this.f8892a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            qae.this.f8888a.e(this.f8892a);
        }
    }

    public qae(pae<T> pae) {
        this.f8888a = pae;
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void b(int i, T t) {
        if (this.f8888a != null) {
            t3c.a().post(new c(i, t));
        }
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void e(int i) {
        if (this.f8888a != null) {
            t3c.a().post(new d(i));
        }
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void j(int i, List<T> list) {
        if (this.f8888a != null) {
            t3c.a().post(new a(i, list));
        }
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void o(T t) {
        if (this.f8888a != null) {
            t3c.a().post(new b(t));
        }
    }
}
