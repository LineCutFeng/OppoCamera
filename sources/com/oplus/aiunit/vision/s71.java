package com.oplus.aiunit.vision;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.x35;
import java.io.IOException;

/* compiled from: AssetPathFetcher.java */
/* loaded from: classes5.dex */
public abstract class s71<T> implements x35<T> {

    /* renamed from: a  reason: collision with root package name */
    public final String f9779a;
    public final AssetManager b;
    public T c;

    public s71(AssetManager assetManager, String str) {
        this.b = assetManager;
        this.f9779a = str;
    }

    @Override // com.oplus.aiunit.vision.x35
    public final void b() {
        T t = this.c;
        if (t != null) {
            try {
                c(t);
            } catch (IOException unused) {
            }
        }
    }

    public abstract void c(T t);

    public abstract T d(AssetManager assetManager, String str);

    @Override // com.oplus.aiunit.vision.x35
    public final void e(@NonNull Priority priority, @NonNull x35.a<? super T> aVar) {
        try {
            T d = d(this.b, this.f9779a);
            this.c = d;
            aVar.c(d);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            aVar.d(e);
        }
    }

    @Override // com.oplus.aiunit.vision.x35
    @NonNull
    public final DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override // com.oplus.aiunit.vision.x35
    public final void cancel() {
    }
}
