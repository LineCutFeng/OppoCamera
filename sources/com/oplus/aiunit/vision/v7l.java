package com.oplus.aiunit.vision;

/* compiled from: StateVerifier.java */
/* loaded from: classes5.dex */
public abstract class v7l {

    /* compiled from: StateVerifier.java */
    /* loaded from: classes5.dex */
    public static class a extends v7l {

        /* renamed from: a  reason: collision with root package name */
        public volatile boolean f11128a;

        public final void a() {
            if (this.f11128a) {
                throw new IllegalStateException("Already released");
            }
        }
    }
}
