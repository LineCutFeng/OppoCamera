package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;
import com.oplus.aiunit.vision.mui;

/* compiled from: ErrorRequestCoordinator.java */
/* loaded from: classes5.dex */
public final class a implements RequestCoordinator, mui {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1278a;
    @Nullable
    public final RequestCoordinator b;
    public volatile mui c;
    public volatile mui d;
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState e;
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f;

    public a(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.e = requestState;
        this.f = requestState;
        this.f1278a = obj;
        this.b = requestCoordinator;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.oplus.aiunit.vision.mui
    public final boolean a() {
        boolean z;
        synchronized (this.f1278a) {
            if (!this.c.a() && !this.d.a()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean b(mui mui) {
        boolean z;
        synchronized (this.f1278a) {
            RequestCoordinator requestCoordinator = this.b;
            if (requestCoordinator != null && !requestCoordinator.b(this)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void c(mui mui) {
        synchronized (this.f1278a) {
            if (!mui.equals(this.d)) {
                this.e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestState = this.f;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f = requestState2;
                    this.d.i();
                }
                return;
            }
            this.f = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.b;
            if (requestCoordinator != null) {
                requestCoordinator.c(this);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final void clear() {
        synchronized (this.f1278a) {
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.e = requestState;
            this.c.clear();
            if (this.f != requestState) {
                this.f = requestState;
                this.d.clear();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean d() {
        boolean z;
        synchronized (this.f1278a) {
            RequestCoordinator.RequestState requestState = this.e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
            if (requestState == requestState2 && this.f == requestState2) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean e(mui mui) {
        boolean z;
        boolean z2;
        synchronized (this.f1278a) {
            RequestCoordinator requestCoordinator = this.b;
            z = false;
            if (requestCoordinator != null && !requestCoordinator.e(this)) {
                z2 = false;
                if (z2 && mui.equals(this.c)) {
                    z = true;
                }
            }
            z2 = true;
            if (z2) {
                z = true;
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean f(mui mui) {
        if (!(mui instanceof a)) {
            return false;
        }
        a aVar = (a) mui;
        if (!this.c.f(aVar.c) || !this.d.f(aVar.d)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0015 A[Catch: all -> 0x003c, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:12:0x0015, B:14:0x001b, B:15:0x0022, B:17:0x002a, B:24:0x0038), top: B:29:0x0003 }] */
    @Override // com.bumptech.glide.request.RequestCoordinator
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g(com.oplus.aiunit.vision.mui r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f1278a
            monitor-enter(r0)
            com.bumptech.glide.request.RequestCoordinator r1 = r5.b     // Catch: all -> 0x003c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0012
            boolean r1 = r1.g(r5)     // Catch: all -> 0x003c
            if (r1 == 0) goto L_0x0010
            goto L_0x0012
        L_0x0010:
            r1 = r2
            goto L_0x0013
        L_0x0012:
            r1 = r3
        L_0x0013:
            if (r1 == 0) goto L_0x0038
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = r5.e     // Catch: all -> 0x003c
            com.bumptech.glide.request.RequestCoordinator$RequestState r4 = com.bumptech.glide.request.RequestCoordinator.RequestState.FAILED     // Catch: all -> 0x003c
            if (r1 == r4) goto L_0x0022
            com.oplus.aiunit.vision.mui r5 = r5.c     // Catch: all -> 0x003c
            boolean r5 = r6.equals(r5)     // Catch: all -> 0x003c
            goto L_0x0035
        L_0x0022:
            com.oplus.aiunit.vision.mui r1 = r5.d     // Catch: all -> 0x003c
            boolean r6 = r6.equals(r1)     // Catch: all -> 0x003c
            if (r6 == 0) goto L_0x0034
            com.bumptech.glide.request.RequestCoordinator$RequestState r5 = r5.f     // Catch: all -> 0x003c
            com.bumptech.glide.request.RequestCoordinator$RequestState r6 = com.bumptech.glide.request.RequestCoordinator.RequestState.SUCCESS     // Catch: all -> 0x003c
            if (r5 == r6) goto L_0x0032
            if (r5 != r4) goto L_0x0034
        L_0x0032:
            r5 = r3
            goto L_0x0035
        L_0x0034:
            r5 = r2
        L_0x0035:
            if (r5 == 0) goto L_0x0038
            r2 = r3
        L_0x0038:
            monitor-exit(r0)     // Catch: all -> 0x003c
            return r2
        L_0x003a:
            monitor-exit(r0)     // Catch: all -> 0x003c
            throw r5
        L_0x003c:
            r5 = move-exception
            goto L_0x003a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.g(com.oplus.aiunit.vision.mui):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.bumptech.glide.request.RequestCoordinator] */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // com.bumptech.glide.request.RequestCoordinator
    public final RequestCoordinator getRoot() {
        ?? r2;
        synchronized (this.f1278a) {
            RequestCoordinator requestCoordinator = this.b;
            this = this;
            if (requestCoordinator != null) {
                r2 = requestCoordinator.getRoot();
            }
        }
        return r2;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void h(mui mui) {
        synchronized (this.f1278a) {
            if (mui.equals(this.c)) {
                this.e = RequestCoordinator.RequestState.SUCCESS;
            } else if (mui.equals(this.d)) {
                this.f = RequestCoordinator.RequestState.SUCCESS;
            }
            RequestCoordinator requestCoordinator = this.b;
            if (requestCoordinator != null) {
                requestCoordinator.h(this);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final void i() {
        synchronized (this.f1278a) {
            RequestCoordinator.RequestState requestState = this.e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.e = requestState2;
                this.c.i();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean isComplete() {
        boolean z;
        synchronized (this.f1278a) {
            RequestCoordinator.RequestState requestState = this.e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
            if (!(requestState == requestState2 || this.f == requestState2)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f1278a) {
            RequestCoordinator.RequestState requestState = this.e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (!(requestState == requestState2 || this.f == requestState2)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.mui
    public final void pause() {
        synchronized (this.f1278a) {
            RequestCoordinator.RequestState requestState = this.e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState == requestState2) {
                this.e = RequestCoordinator.RequestState.PAUSED;
                this.c.pause();
            }
            if (this.f == requestState2) {
                this.f = RequestCoordinator.RequestState.PAUSED;
                this.d.pause();
            }
        }
    }
}
