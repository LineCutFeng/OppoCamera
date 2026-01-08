package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* compiled from: DataFetcher.java */
/* loaded from: classes5.dex */
public interface x35<T> {

    /* compiled from: DataFetcher.java */
    /* loaded from: classes5.dex */
    public interface a<T> {
        void c(@Nullable T t);

        void d(@NonNull Exception exc);
    }

    @NonNull
    Class<T> a();

    void b();

    void cancel();

    void e(@NonNull Priority priority, @NonNull a<? super T> aVar);

    @NonNull
    DataSource getDataSource();
}
