package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;

/* compiled from: RequestManager.kt */
/* loaded from: classes10.dex */
public final class hvi {

    /* renamed from: a  reason: collision with root package name */
    public a f5241a;
    public final Lazy b;

    /* compiled from: RequestManager.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a();
    }

    /* compiled from: RequestManager.kt */
    /* loaded from: classes10.dex */
    public static final class b<Element> {

        /* renamed from: a  reason: collision with root package name */
        public final int f5242a;
        public final ArrayList<Element> b;
        public final Object c;

        public b() {
            this(0);
        }

        public b(int i) {
            this.f5242a = 1;
            this.b = new ArrayList<>();
            this.c = new Object();
        }
    }

    public hvi() {
        this(0);
    }

    public hvi(int i) {
        this.f5241a = null;
        this.b = LazyKt.lazy(gvi.INSTANCE);
    }
}
