package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;
import java.io.File;
import java.io.FileNotFoundException;

/* compiled from: MediaStoreFileLoader.java */
/* loaded from: classes5.dex */
public final class nnc implements w2d<Uri, File> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7670a;

    /* compiled from: MediaStoreFileLoader.java */
    /* loaded from: classes5.dex */
    public static final class a implements x2d<Uri, File> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f7671a;

        public a(Context context) {
            this.f7671a = context;
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, File> d(pcd pcd) {
            return new nnc(this.f7671a);
        }
    }

    public nnc(Context context) {
        this.f7670a = context;
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.w2d$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a<File> a(@NonNull Uri uri, int i, int i2, @NonNull uie uie) {
        Uri uri2 = uri;
        return new w2d.a<>(new isd(uri2), new b(this.f7670a, uri2));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Uri uri) {
        return oa5.d(uri);
    }

    /* compiled from: MediaStoreFileLoader.java */
    /* loaded from: classes5.dex */
    public static class b implements x35<File> {
        public static final String[] c = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        public final Context f7672a;
        public final Uri b;

        public b(Context context, Uri uri) {
            this.f7672a = context;
            this.b = uri;
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final Class<File> a() {
            return File.class;
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void e(@NonNull Priority priority, @NonNull x35.a<? super File> aVar) {
            Cursor query = this.f7672a.getContentResolver().query(this.b, c, null, null, null);
            String str = null;
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        str = query.getString(query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    query.close();
                }
            }
            if (TextUtils.isEmpty(str)) {
                aVar.d(new FileNotFoundException("Failed to find file path for: " + this.b));
                return;
            }
            aVar.c(new File(str));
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
