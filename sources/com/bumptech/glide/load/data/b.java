package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.a;
import java.util.HashMap;

/* compiled from: DataRewinderRegistry.java */
/* loaded from: classes5.dex */
public final class b {
    public static final a b = new a();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f1254a = new HashMap();

    /* compiled from: DataRewinderRegistry.java */
    /* loaded from: classes5.dex */
    public class a implements a.AbstractC0057a<Object> {
        @Override // com.bumptech.glide.load.data.a.AbstractC0057a
        @NonNull
        public final Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.a.AbstractC0057a
        @NonNull
        public final a<Object> b(@NonNull Object obj) {
            return new C0058b(obj);
        }
    }

    /* compiled from: DataRewinderRegistry.java */
    /* renamed from: com.bumptech.glide.load.data.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0058b implements a<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final Object f1255a;

        public C0058b(@NonNull Object obj) {
            this.f1255a = obj;
        }

        @Override // com.bumptech.glide.load.data.a
        @NonNull
        public final Object c() {
            return this.f1255a;
        }

        @Override // com.bumptech.glide.load.data.a
        public final void b() {
        }
    }
}
