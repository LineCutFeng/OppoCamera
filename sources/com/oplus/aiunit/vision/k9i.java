package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* compiled from: QMediaStoreUriLoader.java */
@RequiresApi(29)
/* loaded from: classes5.dex */
public final class k9i<DataT> implements w2d<Uri, DataT> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6238a;
    public final w2d<File, DataT> b;
    public final w2d<Uri, DataT> c;
    public final Class<DataT> d;

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes5.dex */
    public static abstract class a<DataT> implements x2d<Uri, DataT> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f6239a;
        public final Class<DataT> b;

        public a(Context context, Class<DataT> cls) {
            this.f6239a = context;
            this.b = cls;
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, DataT> d(@NonNull pcd pcd) {
            Class<DataT> cls = this.b;
            return new k9i(this.f6239a, pcd.b(File.class, cls), pcd.b(Uri.class, cls), cls);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    /* loaded from: classes5.dex */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    @RequiresApi(29)
    /* loaded from: classes5.dex */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* compiled from: QMediaStoreUriLoader.java */
    /* loaded from: classes5.dex */
    public static final class d<DataT> implements x35<DataT> {
        public static final String[] k = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        public final Context f6240a;
        public final w2d<File, DataT> b;
        public final w2d<Uri, DataT> c;
        public final Uri d;
        public final int e;
        public final int f;
        public final uie g;
        public final Class<DataT> h;
        public volatile boolean i;
        @Nullable
        public volatile x35<DataT> j;

        public d(Context context, w2d<File, DataT> w2d, w2d<Uri, DataT> w2d2, Uri uri, int i, int i2, uie uie, Class<DataT> cls) {
            this.f6240a = context.getApplicationContext();
            this.b = w2d;
            this.c = w2d2;
            this.d = uri;
            this.e = i;
            this.f = i2;
            this.g = uie;
            this.h = cls;
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final Class<DataT> a() {
            return this.h;
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void b() {
            x35<DataT> x35 = this.j;
            if (x35 != null) {
                x35.b();
            }
        }

        @Nullable
        public final x35<DataT> c() {
            w2d.a<DataT> aVar;
            boolean z;
            Throwable th;
            boolean isExternalStorageLegacy = Environment.isExternalStorageLegacy();
            Cursor cursor = null;
            Context context = this.f6240a;
            uie uie = this.g;
            int i = this.f;
            int i2 = this.e;
            if (isExternalStorageLegacy) {
                Uri uri = this.d;
                try {
                    Cursor query = context.getContentResolver().query(uri, k, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                String string = query.getString(query.getColumnIndexOrThrow("_data"));
                                if (!TextUtils.isEmpty(string)) {
                                    File file = new File(string);
                                    query.close();
                                    aVar = this.b.a(file, i2, i, uie);
                                } else {
                                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                Uri uri2 = this.d;
                boolean z2 = true;
                if (!oa5.d(uri2) || !uri2.getPathSegments().contains("picker")) {
                    z = false;
                } else {
                    z = true;
                }
                w2d<Uri, DataT> w2d = this.c;
                if (z) {
                    aVar = w2d.a(uri2, i2, i, uie);
                } else {
                    if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                        z2 = false;
                    }
                    if (z2) {
                        uri2 = MediaStore.setRequireOriginal(uri2);
                    }
                    aVar = w2d.a(uri2, i2, i, uie);
                }
            }
            if (aVar != null) {
                return aVar.c;
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void cancel() {
            this.i = true;
            x35<DataT> x35 = this.j;
            if (x35 != null) {
                x35.cancel();
            }
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void e(@NonNull Priority priority, @NonNull x35.a<? super DataT> aVar) {
            try {
                x35<DataT> c = c();
                if (c == null) {
                    aVar.d(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
                    return;
                }
                this.j = c;
                if (this.i) {
                    cancel();
                } else {
                    c.e(priority, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.d(e);
            }
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public k9i(Context context, w2d<File, DataT> w2d, w2d<Uri, DataT> w2d2, Class<DataT> cls) {
        this.f6238a = context.getApplicationContext();
        this.b = w2d;
        this.c = w2d2;
        this.d = cls;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a a(@NonNull Uri uri, int i, int i2, @NonNull uie uie) {
        Uri uri2 = uri;
        return new w2d.a(new isd(uri2), new d(this.f6238a, this.b, this.c, uri2, i, i2, uie, this.d));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Uri uri) {
        return oa5.d(uri);
    }
}
