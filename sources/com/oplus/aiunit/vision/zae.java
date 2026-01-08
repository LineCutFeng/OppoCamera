package com.oplus.aiunit.vision;

/* compiled from: OnRepairListenerProxy.java */
/* loaded from: classes10.dex */
public final class zae<T> implements yae<T> {

    /* renamed from: a  reason: collision with root package name */
    public final yae f12907a;

    /* compiled from: OnRepairListenerProxy.java */
    /* loaded from: classes10.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Object f12908a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(Object obj) {
            this.f12908a = obj;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: com.oplus.aiunit.vision.yae */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            zae.this.f12907a.onFinish(this.f12908a);
        }
    }

    /* compiled from: OnRepairListenerProxy.java */
    /* loaded from: classes10.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f12909a;
        public final /* synthetic */ String b;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(int i, String str) {
            this.f12909a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            zae.this.f12907a.onFail(this.f12909a, this.b);
        }
    }

    public zae(yae yae) {
        this.f12907a = yae;
    }

    @Override // com.oplus.aiunit.vision.yae
    public final void onFail(int i, String str) {
        if (this.f12907a != null) {
            t3c.a().post(new b(i, str));
        }
    }

    @Override // com.oplus.aiunit.vision.yae
    public final void onFinish(T t) {
        if (this.f12907a != null) {
            t3c.a().post(new a(t));
        }
    }
}
