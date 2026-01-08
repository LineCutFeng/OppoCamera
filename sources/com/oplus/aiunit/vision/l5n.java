package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;

/* compiled from: UnitModelLoader.java */
/* loaded from: classes5.dex */
public final class l5n<Model> implements w2d<Model, Model> {

    /* renamed from: a  reason: collision with root package name */
    public static final l5n<?> f6634a = new l5n<>();

    /* compiled from: UnitModelLoader.java */
    /* loaded from: classes5.dex */
    public static class a<Model> implements x2d<Model, Model> {

        /* renamed from: a  reason: collision with root package name */
        public static final a<?> f6635a = new a<>();

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Model, Model> d(pcd pcd) {
            return l5n.f6634a;
        }
    }

    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a<Model> a(@NonNull Model model, int i, int i2, @NonNull uie uie) {
        return new w2d.a<>(new isd(model), new b(model));
    }

    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Model model) {
        return true;
    }

    /* compiled from: UnitModelLoader.java */
    /* loaded from: classes5.dex */
    public static class b<Model> implements x35<Model> {

        /* renamed from: a  reason: collision with root package name */
        public final Model f6636a;

        public b(Model model) {
            this.f6636a = model;
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final Class<Model> a() {
            return (Class<Model>) this.f6636a.getClass();
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: Model, ? super Model */
        @Override // com.oplus.aiunit.vision.x35
        public final void e(@NonNull Priority priority, @NonNull x35.a<? super Model> aVar) {
            aVar.c((Model) this.f6636a);
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void b() {
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void cancel() {
        }
    }
}
