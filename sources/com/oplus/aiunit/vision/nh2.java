package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.oplus.aiunit.vision.w2d;
import com.oplus.aiunit.vision.x35;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: ByteArrayLoader.java */
/* loaded from: classes5.dex */
public final class nh2<Data> implements w2d<byte[], Data> {

    /* renamed from: a  reason: collision with root package name */
    public final b<Data> f7596a;

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes5.dex */
    public static class a implements x2d<byte[], ByteBuffer> {

        /* compiled from: ByteArrayLoader.java */
        /* renamed from: com.oplus.aiunit.vision.nh2$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C0352a implements b<ByteBuffer> {
            @Override // com.oplus.aiunit.vision.nh2.b
            public final Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // com.oplus.aiunit.vision.nh2.b
            public final ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<byte[], ByteBuffer> d(@NonNull pcd pcd) {
            return new nh2(new C0352a());
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes5.dex */
    public interface b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes5.dex */
    public static class d implements x2d<byte[], InputStream> {

        /* compiled from: ByteArrayLoader.java */
        /* loaded from: classes5.dex */
        public class a implements b<InputStream> {
            @Override // com.oplus.aiunit.vision.nh2.b
            public final Class<InputStream> a() {
                return InputStream.class;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // com.oplus.aiunit.vision.nh2.b
            public final InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<byte[], InputStream> d(@NonNull pcd pcd) {
            return new nh2(new a());
        }
    }

    public nh2(b<Data> bVar) {
        this.f7596a = bVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a a(@NonNull byte[] bArr, int i, int i2, @NonNull uie uie) {
        byte[] bArr2 = bArr;
        return new w2d.a(new isd(bArr2), new c(bArr2, this.f7596a));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final /* bridge */ /* synthetic */ boolean b(@NonNull byte[] bArr) {
        return true;
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes5.dex */
    public static class c<Data> implements x35<Data> {

        /* renamed from: a  reason: collision with root package name */
        public final byte[] f7597a;
        public final b<Data> b;

        public c(byte[] bArr, b<Data> bVar) {
            this.f7597a = bArr;
            this.b = bVar;
        }

        @Override // com.oplus.aiunit.vision.x35
        @NonNull
        public final Class<Data> a() {
            return this.b.a();
        }

        /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: Data, ? super Data */
        @Override // com.oplus.aiunit.vision.x35
        public final void e(@NonNull Priority priority, @NonNull x35.a<? super Data> aVar) {
            aVar.c((Data) this.b.b(this.f7597a));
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
