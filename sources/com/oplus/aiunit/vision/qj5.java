package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.w2d;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: DirectResourceLoader.java */
/* loaded from: classes5.dex */
public final class qj5<DataT> implements w2d<Integer, DataT> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9016a;
    public final e<DataT> b;

    /* compiled from: DirectResourceLoader.java */
    /* loaded from: classes5.dex */
    public static final class a implements x2d<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f9017a;

        public a(Context context) {
            this.f9017a = context;
        }

        @Override // com.oplus.aiunit.vision.qj5.e
        public final Class<AssetFileDescriptor> a() {
            return AssetFileDescriptor.class;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.qj5.e
        public final void b(AssetFileDescriptor assetFileDescriptor) {
            assetFileDescriptor.close();
        }

        @Override // com.oplus.aiunit.vision.qj5.e
        public final Object c(Resources resources, int i, @Nullable Resources.Theme theme) {
            return resources.openRawResourceFd(i);
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Integer, AssetFileDescriptor> d(@NonNull pcd pcd) {
            return new qj5(this.f9017a, this);
        }
    }

    /* compiled from: DirectResourceLoader.java */
    /* loaded from: classes5.dex */
    public static final class b implements x2d<Integer, Drawable>, e<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f9018a;

        public b(Context context) {
            this.f9018a = context;
        }

        @Override // com.oplus.aiunit.vision.qj5.e
        public final Class<Drawable> a() {
            return Drawable.class;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.qj5.e
        public final /* bridge */ /* synthetic */ void b(Drawable drawable) {
        }

        @Override // com.oplus.aiunit.vision.qj5.e
        public final Object c(Resources resources, int i, @Nullable Resources.Theme theme) {
            Context context = this.f9018a;
            return vv5.a(context, context, i, theme);
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Integer, Drawable> d(@NonNull pcd pcd) {
            return new qj5(this.f9018a, this);
        }
    }

    /* compiled from: DirectResourceLoader.java */
    /* loaded from: classes5.dex */
    public static final class c implements x2d<Integer, InputStream>, e<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f9019a;

        public c(Context context) {
            this.f9019a = context;
        }

        @Override // com.oplus.aiunit.vision.qj5.e
        public final Class<InputStream> a() {
            return InputStream.class;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.qj5.e
        public final void b(InputStream inputStream) {
            inputStream.close();
        }

        @Override // com.oplus.aiunit.vision.qj5.e
        public final Object c(Resources resources, int i, @Nullable Resources.Theme theme) {
            return resources.openRawResource(i);
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Integer, InputStream> d(@NonNull pcd pcd) {
            return new qj5(this.f9019a, this);
        }
    }

    /* compiled from: DirectResourceLoader.java */
    /* loaded from: classes5.dex */
    public interface e<DataT> {
        Class<DataT> a();

        void b(DataT datat);

        Object c(Resources resources, int i, @Nullable Resources.Theme theme);
    }

    public qj5(Context context, e<DataT> eVar) {
        this.f9016a = context.getApplicationContext();
        this.b = eVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a a(@NonNull Integer num, int i, int i2, @NonNull uie uie) {
        Resources resources;
        Integer num2 = num;
        Resources.Theme theme = (Resources.Theme) uie.c(nxi.b);
        if (theme != null) {
            resources = theme.getResources();
        } else {
            resources = this.f9016a.getResources();
        }
        return new w2d.a(new isd(num2), new d(theme, resources, this.b, num2.intValue()));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final /* bridge */ /* synthetic */ boolean b(@NonNull Integer num) {
        return true;
    }

    /* compiled from: DirectResourceLoader.java */
    /* loaded from: classes5.dex */
    public static final class d<DataT> implements x35<DataT> {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public final Resources.Theme f9020a;
        public final Resources b;
        public final e<DataT> c;
        public final int d;
        @Nullable
        public DataT e;

        public d(@Nullable Resources.Theme theme, Resources resources, e<DataT> eVar, int i) {
            this.f9020a = theme;
            this.b = resources;
            this.c = eVar;
            this.d = i;
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final Class<DataT> a() {
            return this.c.a();
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void b() {
            DataT datat = this.e;
            if (datat != null) {
                try {
                    this.c.b(datat);
                } catch (IOException unused) {
                }
            }
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [DataT, java.lang.Object] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // com.oplus.aiunit.vision.x35
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void e(@androidx.annotation.NonNull com.bumptech.glide.Priority r4, @androidx.annotation.NonNull com.oplus.aiunit.vision.x35.a<? super DataT> r5) {
            /*
                r3 = this;
                com.oplus.aiunit.vision.qj5$e<DataT> r4 = r3.c     // Catch: NotFoundException -> 0x0012
                android.content.res.Resources$Theme r0 = r3.f9020a     // Catch: NotFoundException -> 0x0012
                android.content.res.Resources r1 = r3.b     // Catch: NotFoundException -> 0x0012
                int r2 = r3.d     // Catch: NotFoundException -> 0x0012
                java.lang.Object r4 = r4.c(r1, r2, r0)     // Catch: NotFoundException -> 0x0012
                r3.e = r4     // Catch: NotFoundException -> 0x0012
                r5.c(r4)     // Catch: NotFoundException -> 0x0012
                goto L_0x0016
            L_0x0012:
                r3 = move-exception
                r5.d(r3)
            L_0x0016:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qj5.d.e(com.bumptech.glide.Priority, com.oplus.aiunit.vision.x35$a):void");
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
}
