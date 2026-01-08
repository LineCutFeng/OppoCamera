package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferFileLoader.java */
/* loaded from: classes5.dex */
public final class vh2 implements w2d<File, ByteBuffer> {

    /* compiled from: ByteBufferFileLoader.java */
    /* loaded from: classes5.dex */
    public static class b implements x2d<File, ByteBuffer> {
        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<File, ByteBuffer> d(@NonNull pcd pcd) {
            return new vh2();
        }
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.w2d$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a<ByteBuffer> a(@NonNull File file, int i, int i2, @NonNull uie uie) {
        File file2 = file;
        return new w2d.a<>(new isd(file2), new a(file2));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final /* bridge */ /* synthetic */ boolean b(@NonNull File file) {
        return true;
    }

    /* compiled from: ByteBufferFileLoader.java */
    /* loaded from: classes5.dex */
    public static final class a implements x35<ByteBuffer> {

        /* renamed from: a  reason: collision with root package name */
        public final File f11259a;

        public a(File file) {
            this.f11259a = file;
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void e(@NonNull Priority priority, @NonNull x35.a<? super ByteBuffer> aVar) {
            try {
                aVar.c(zh2.a(this.f11259a));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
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
        public final void b() {
        }

        @Override // com.oplus.aiunit.vision.x35
        public final void cancel() {
        }
    }
}
