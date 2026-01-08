package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;
import com.oplus.aiunit.vision.mui;

/* compiled from: ThumbnailRequestCoordinator.java */
/* loaded from: classes5.dex */
public final class b implements RequestCoordinator, mui {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final RequestCoordinator f1279a;
    public final Object b;
    public volatile mui c;
    public volatile mui d;
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState e;
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f;
    @GuardedBy("requestLock")
    public boolean g;

    public b(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.e = requestState;
        this.f = requestState;
        this.b = obj;
        this.f1279a = requestCoordinator;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.oplus.aiunit.vision.mui
    public final boolean a() {
        boolean z;
        synchronized (this.b) {
            if (!this.d.a() && !this.c.a()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean b(mui mui) {
        boolean z;
        boolean z2;
        synchronized (this.b) {
            RequestCoordinator requestCoordinator = this.f1279a;
            z = false;
            if (requestCoordinator != null && !requestCoordinator.b(this)) {
                z2 = false;
                if (z2 && (mui.equals(this.c) || this.e != RequestCoordinator.RequestState.SUCCESS)) {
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

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void c(mui mui) {
        synchronized (this.b) {
            if (!mui.equals(this.c)) {
                this.f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.f1279a;
            if (requestCoordinator != null) {
                requestCoordinator.c(this);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final void clear() {
        synchronized (this.b) {
            this.g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.e = requestState;
            this.f = requestState;
            this.d.clear();
            this.c.clear();
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean d() {
        boolean z;
        synchronized (this.b) {
            if (this.e == RequestCoordinator.RequestState.CLEARED) {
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
        synchronized (this.b) {
            RequestCoordinator requestCoordinator = this.f1279a;
            z = false;
            if (requestCoordinator != null && !requestCoordinator.e(this)) {
                z2 = false;
                if (z2 && mui.equals(this.c) && this.e != RequestCoordinator.RequestState.PAUSED) {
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
        if (!(mui instanceof b)) {
            return false;
        }
        b bVar = (b) mui;
        if (this.c == null) {
            if (bVar.c != null) {
                return false;
            }
        } else if (!this.c.f(bVar.c)) {
            return false;
        }
        if (this.d == null) {
            if (bVar.d != null) {
                return false;
            }
        } else if (!this.d.f(bVar.d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean g(mui mui) {
        boolean z;
        boolean z2;
        synchronized (this.b) {
            RequestCoordinator requestCoordinator = this.f1279a;
            z = false;
            if (requestCoordinator != null && !requestCoordinator.g(this)) {
                z2 = false;
                if (z2 && mui.equals(this.c) && !a()) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.bumptech.glide.request.RequestCoordinator] */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // com.bumptech.glide.request.RequestCoordinator
    public final RequestCoordinator getRoot() {
        ?? r2;
        synchronized (this.b) {
            RequestCoordinator requestCoordinator = this.f1279a;
            this = this;
            if (requestCoordinator != null) {
                r2 = requestCoordinator.getRoot();
            }
        }
        return r2;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void h(mui mui) {
        synchronized (this.b) {
            if (mui.equals(this.d)) {
                this.f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.e = RequestCoordinator.RequestState.SUCCESS;
            RequestCoordinator requestCoordinator = this.f1279a;
            if (requestCoordinator != null) {
                requestCoordinator.h(this);
            }
            if (!this.f.isComplete()) {
                this.d.clear();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final void i() {
        RequestCoordinator.RequestState requestState;
        RequestCoordinator.RequestState requestState2;
        synchronized (this.b) {
            this.g = true;
            if (!(this.e == RequestCoordinator.RequestState.SUCCESS || this.f == (requestState2 = RequestCoordinator.RequestState.RUNNING))) {
                this.f = requestState2;
                this.d.i();
            }
            if (this.g && this.e != (requestState = RequestCoordinator.RequestState.RUNNING)) {
                this.e = requestState;
                this.c.i();
            }
            this.g = false;
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean isComplete() {
        boolean z;
        synchronized (this.b) {
            if (this.e == RequestCoordinator.RequestState.SUCCESS) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.mui
    public final boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            if (this.e == RequestCoordinator.RequestState.RUNNING) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.mui
    public final void pause() {
        synchronized (this.b) {
            if (!this.f.isComplete()) {
                this.f = RequestCoordinator.RequestState.PAUSED;
                this.d.pause();
            }
            if (!this.e.isComplete()) {
                this.e = RequestCoordinator.RequestState.PAUSED;
                this.c.pause();
            }
        }
    }
}
