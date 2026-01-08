package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;

/* compiled from: LocalUriFetcher.java */
/* loaded from: classes5.dex */
public abstract class kxb<T> implements x35<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f6508a;
    public final ContentResolver b;
    public T c;

    public kxb(ContentResolver contentResolver, Uri uri) {
        this.b = contentResolver;
        this.f6508a = uri;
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

    public abstract Object d(ContentResolver contentResolver, Uri uri);

    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.x35
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(@androidx.annotation.NonNull com.bumptech.glide.Priority r2, @androidx.annotation.NonNull com.oplus.aiunit.vision.x35.a<? super T> r3) {
        /*
            r1 = this;
            android.net.Uri r2 = r1.f6508a     // Catch: FileNotFoundException -> 0x000e
            android.content.ContentResolver r0 = r1.b     // Catch: FileNotFoundException -> 0x000e
            java.lang.Object r2 = r1.d(r0, r2)     // Catch: FileNotFoundException -> 0x000e
            r1.c = r2     // Catch: FileNotFoundException -> 0x000e
            r3.c(r2)     // Catch: FileNotFoundException -> 0x000e
            goto L_0x0020
        L_0x000e:
            r1 = move-exception
            r2 = 3
            java.lang.String r0 = "LocalUriFetcher"
            boolean r2 = android.util.Log.isLoggable(r0, r2)
            if (r2 == 0) goto L_0x001d
            java.lang.String r2 = "Failed to open Uri"
            android.util.Log.d(r0, r2, r1)
        L_0x001d:
            r3.d(r1)
        L_0x0020:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kxb.e(com.bumptech.glide.Priority, com.oplus.aiunit.vision.x35$a):void");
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
