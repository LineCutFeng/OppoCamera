package com.oplus.aiunit.vision;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* compiled from: DiskCacheStrategy.java */
/* loaded from: classes5.dex */
public abstract class cl5 {

    /* renamed from: a  reason: collision with root package name */
    public static final b f2836a = new b();
    public static final c b = new c();
    public static final e c = new e();

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes5.dex */
    public class a extends cl5 {
        @Override // com.oplus.aiunit.vision.cl5
        public final boolean a() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean b() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean c(DataSource dataSource) {
            if (dataSource == DataSource.REMOTE) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            if (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes5.dex */
    public class b extends cl5 {
        @Override // com.oplus.aiunit.vision.cl5
        public final boolean a() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean b() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes5.dex */
    public class c extends cl5 {
        @Override // com.oplus.aiunit.vision.cl5
        public final boolean a() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean b() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean c(DataSource dataSource) {
            if (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) {
                return false;
            }
            return true;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes5.dex */
    public class d extends cl5 {
        @Override // com.oplus.aiunit.vision.cl5
        public final boolean a() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean b() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean c(DataSource dataSource) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            if (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: DiskCacheStrategy.java */
    /* loaded from: classes5.dex */
    public class e extends cl5 {
        @Override // com.oplus.aiunit.vision.cl5
        public final boolean a() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean b() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean c(DataSource dataSource) {
            if (dataSource == DataSource.REMOTE) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.cl5
        public final boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            if (((!z || dataSource != DataSource.DATA_DISK_CACHE) && dataSource != DataSource.LOCAL) || encodeStrategy != EncodeStrategy.TRANSFORMED) {
                return false;
            }
            return true;
        }
    }

    static {
        new a();
        new d();
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy);
}
