package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* compiled from: ModelLoader.java */
/* loaded from: classes5.dex */
public interface w2d<Model, Data> {

    /* compiled from: ModelLoader.java */
    /* loaded from: classes5.dex */
    public static class a<Data> {

        /* renamed from: a  reason: collision with root package name */
        public final heb f11534a;
        public final List<heb> b;
        public final x35<Data> c;

        public a() {
            throw null;
        }

        public a(@NonNull heb heb, @NonNull x35<Data> x35) {
            List<heb> emptyList = Collections.emptyList();
            im5.b(heb);
            this.f11534a = heb;
            im5.b(emptyList);
            this.b = emptyList;
            im5.b(x35);
            this.c = x35;
        }
    }

    @Nullable
    a<Data> a(@NonNull Model model, int i, int i2, @NonNull uie uie);

    boolean b(@NonNull Model model);
}
