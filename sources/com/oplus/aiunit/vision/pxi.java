package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* compiled from: ResourceEncoderRegistry.java */
/* loaded from: classes5.dex */
public final class pxi {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f8735a = new ArrayList();

    /* compiled from: ResourceEncoderRegistry.java */
    /* loaded from: classes5.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Class<T> f8736a;
        public final oxi<T> b;

        public a(@NonNull Class<T> cls, @NonNull oxi<T> oxi) {
            this.f8736a = cls;
            this.b = oxi;
        }
    }

    @Nullable
    public final synchronized <Z> oxi<Z> a(@NonNull Class<Z> cls) {
        int size = this.f8735a.size();
        for (int i = 0; i < size; i++) {
            a aVar = (a) this.f8735a.get(i);
            if (aVar.f8736a.isAssignableFrom(cls)) {
                return (oxi<Z>) aVar.b;
            }
        }
        return null;
    }
}
