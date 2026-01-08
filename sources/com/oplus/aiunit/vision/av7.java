package com.oplus.aiunit.vision;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: FileLoader.java */
/* loaded from: classes5.dex */
public final class av7<Data> implements w2d<File, Data> {

    /* renamed from: a  reason: collision with root package name */
    public final d<Data> f2102a;

    /* compiled from: FileLoader.java */
    /* loaded from: classes5.dex */
    public static class a<Data> implements x2d<File, Data> {

        /* renamed from: a  reason: collision with root package name */
        public final d<Data> f2103a;

        public a(d<Data> dVar) {
            this.f2103a = dVar;
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<File, Data> d(@NonNull pcd pcd) {
            return new av7(this.f2103a);
        }
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes5.dex */
    public static class b extends a<ParcelFileDescriptor> {

        /* compiled from: FileLoader.java */
        /* loaded from: classes5.dex */
        public class a implements d<ParcelFileDescriptor> {
            @Override // com.oplus.aiunit.vision.av7.d
            public final Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // com.oplus.aiunit.vision.av7.d
            public final void b(ParcelFileDescriptor parcelFileDescriptor) {
                parcelFileDescriptor.close();
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // com.oplus.aiunit.vision.av7.d
            public final ParcelFileDescriptor c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes5.dex */
    public interface d<Data> {
        Class<Data> a();

        void b(Data data);

        Data c(File file);
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes5.dex */
    public static class e extends a<InputStream> {

        /* compiled from: FileLoader.java */
        /* loaded from: classes5.dex */
        public class a implements d<InputStream> {
            @Override // com.oplus.aiunit.vision.av7.d
            public final Class<InputStream> a() {
                return InputStream.class;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // com.oplus.aiunit.vision.av7.d
            public final void b(InputStream inputStream) {
                inputStream.close();
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // com.oplus.aiunit.vision.av7.d
            public final InputStream c(File file) {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public av7(d<Data> dVar) {
        this.f2102a = dVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a a(@NonNull File file, int i, int i2, @NonNull uie uie) {
        File file2 = file;
        return new w2d.a(new isd(file2), new c(file2, this.f2102a));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final /* bridge */ /* synthetic */ boolean b(@NonNull File file) {
        return true;
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes5.dex */
    public static final class c<Data> implements x35<Data> {

        /* renamed from: a  reason: collision with root package name */
        public final File f2104a;
        public final d<Data> b;
        public Data c;

        public c(File file, d<Data> dVar) {
            this.f2104a = file;
            this.b = dVar;
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final Class<Data> a() {
            return this.b.a();
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void b() {
            Data data = this.c;
            if (data != null) {
                try {
                    this.b.b(data);
                } catch (IOException unused) {
                }
            }
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, Data] */
        @Override // com.oplus.aiunit.vision.x35
        public final void e(@NonNull Priority priority, @NonNull x35.a<? super Data> aVar) {
            try {
                Data c = this.b.c(this.f2104a);
                this.c = c;
                aVar.c(c);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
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
}
