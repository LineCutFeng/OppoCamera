package com.ai.slp.data;

import com.oplus.aiunit.vision.cx7;
import com.oplus.aiunit.vision.hpa;
import com.oplus.aiunit.vision.mzb;
import com.oplus.aiunit.vision.wan;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class FileVectorDatabase implements hpa {
    public static final Companion h = new Companion();
    public static final HashMap<String, FileVectorDatabase> i = new HashMap<>();

    /* renamed from: a  reason: collision with root package name */
    public final String f453a;
    public final DatabaseConfig b;
    public boolean c;
    public boolean d;
    public long e;
    public int f;
    public final int g;

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b&\u0010'J\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H J\u0011\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H J!\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH J!\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH J\u0019\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H J\u001b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H JI\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H J\u0011\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H J\u0011\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0004H J\u0011\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0004H R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001d8\u0002XT¢\u0006\u0006\n\u0004\b \u0010\u001fR0\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\"0!j\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\"`#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/ai/slp/data/FileVectorDatabase$Companion;", "", "Lcom/ai/slp/data/DatabaseConfig;", "dbConfig", "", "nativeOpen", "nativeHandle", "", "nativeLoadFile", "id", "Lcom/ai/slp/data/VectorData;", "vectorData", "nativeInsert", "nativeUpdate", "nativeDelete", "nativeQueryById", "Ljava/util/ArrayList;", "Lcom/ai/slp/data/QueryItemData;", "Lkotlin/collections/ArrayList;", "queryResult", "Lcom/ai/slp/data/CompareParam;", "compareParam", "similarityAlgorithm", "maxSize", "nativeQueryByVector", "nativeGetVectorDataCount", "", "nativeFlush", "nativeClose", "", "CLIP_DB_DIR_NAME", "Ljava/lang/String;", "TAG", "Ljava/util/HashMap;", "Lcom/ai/slp/data/FileVectorDatabase;", "Lkotlin/collections/HashMap;", "vectorDatabaseMap", "Ljava/util/HashMap;", "<init>", "()V", "clipsdk_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes.dex */
    public static final class Companion {
        public static String i(int i, String str, String str2, String str3) {
            File file = new File(j(str));
            File file2 = new File(file, str2 + '_' + i + '_' + str3 + ".kdb");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            String absolutePath = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }

        public static String j(String str) {
            File file = new File(str, "clip_cache");
            if (!file.exists()) {
                file.mkdirs();
            }
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }

        public static ArrayList m(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "cachePath");
            Intrinsics.checkNotNullParameter(str2, "name");
            Intrinsics.checkNotNullParameter(str3, "exceptVersion");
            File[] listFiles = new File(j(str)).listFiles();
            ArrayList arrayList = new ArrayList();
            if (listFiles != null) {
                for (File file : listFiles) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(name, str2, false, 2, null)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (!(StringsKt__StringsKt.contains$default(name2, str3, false, 2, (Object) null))) {
                            String absolutePath = file.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            arrayList.add(absolutePath);
                        }
                    }
                }
            }
            return arrayList;
        }

        /* access modifiers changed from: private */
        public final native void nativeClose(long j);

        /* access modifiers changed from: private */
        public final native int nativeDelete(long j, long j2);

        /* access modifiers changed from: private */
        public final native void nativeFlush(long j);

        /* access modifiers changed from: private */
        public final native int nativeGetVectorDataCount(long j);

        /* access modifiers changed from: private */
        public final native int nativeInsert(long j, long j2, VectorData vectorData);

        /* access modifiers changed from: private */
        public final native int nativeLoadFile(long j);

        /* access modifiers changed from: private */
        public final native long nativeOpen(DatabaseConfig databaseConfig);

        private final native VectorData nativeQueryById(long j, long j2);

        /* access modifiers changed from: private */
        public final native int nativeQueryByVector(long j, VectorData vectorData, ArrayList<QueryItemData> arrayList, CompareParam compareParam, int i, int i2);

        private final native int nativeUpdate(long j, long j2, VectorData vectorData);

        public final wan k(String str, int i, String str2, String str3, boolean z) {
            String str4;
            cx7.a(str, "cachePath", str2, "name", str3, "version");
            String i2 = i(i, str, str2, str3);
            if (z) {
                File file = new File(j(str));
                File file2 = new File(file, str2 + '_' + i + '_' + str3 + "_sparse.kdb");
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                str4 = file2.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(str4, "getAbsolutePath(...)");
            } else {
                str4 = null;
            }
            return l(i, str2, i2, str3, str4);
        }

        public final synchronized wan l(int i, String str, String str2, String str3, String str4) {
            wan wan;
            HashMap<String, FileVectorDatabase> hashMap = FileVectorDatabase.i;
            FileVectorDatabase fileVectorDatabase = hashMap.get(str2);
            if (fileVectorDatabase == null) {
                fileVectorDatabase = new FileVectorDatabase(str, new DatabaseConfig(str2, i, str3, str4, 0, 16, null));
                hashMap.put(str2, fileVectorDatabase);
            }
            wan = new wan(fileVectorDatabase);
            boolean open = wan.open();
            if (!open) {
                mzb.b("FileVectorDatabase", "db is closed, remove from cache, and create new");
                hashMap.remove(str2);
                FileVectorDatabase fileVectorDatabase2 = new FileVectorDatabase(str, new DatabaseConfig(str2, i, str3, str4, 0, 16, null));
                hashMap.put(str2, fileVectorDatabase2);
                wan = new wan(fileVectorDatabase2);
                open = wan.open();
            }
            if (!open) {
                mzb.a("FileVectorDatabase", "cont open db name:" + str);
            }
            return wan;
        }

        public final synchronized void n(String str) {
            mzb.b("FileVectorDatabase", "remove db:" + str);
            FileVectorDatabase remove = FileVectorDatabase.i.remove(str);
            if (remove != null) {
                FileVectorDatabase.a(remove);
            }
            new File(str).delete();
        }
    }

    static {
        System.loadLibrary("clip_vector_db");
    }

    public FileVectorDatabase(String str, DatabaseConfig databaseConfig) {
        Intrinsics.checkNotNullParameter(str, "dbName");
        Intrinsics.checkNotNullParameter(databaseConfig, "config");
        this.f453a = str;
        this.b = databaseConfig;
        this.g = databaseConfig.vectorDims;
    }

    public static final void a(FileVectorDatabase fileVectorDatabase) {
        synchronized (fileVectorDatabase) {
            if (fileVectorDatabase.d) {
                mzb.c("FileVectorDatabase", "db is already closed");
            } else {
                mzb.b("FileVectorDatabase", "force close db:" + fileVectorDatabase.f453a + ", " + fileVectorDatabase);
                Companion companion = h;
                companion.nativeFlush(fileVectorDatabase.e);
                companion.nativeClose(fileVectorDatabase.e);
                fileVectorDatabase.d = true;
                fileVectorDatabase.f = 0;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized int F(VectorData vectorData, ArrayList arrayList, CompareParam compareParam, int i2, int i3) {
        Integer num;
        Intrinsics.checkNotNullParameter(vectorData, "vectorData");
        Intrinsics.checkNotNullParameter(arrayList, "out");
        Intrinsics.checkNotNullParameter(compareParam, "compareParam");
        if (!isOpen()) {
            mzb.c("FileVectorDatabase", "query failed:db is not open:" + this.c + ", " + this.d + ", cant query");
            return -1;
        }
        float[] fArr = vectorData.embeddingData;
        if (fArr == null || fArr.length != this.g) {
            StringBuilder sb = new StringBuilder("query vector data dim:");
            float[] fArr2 = vectorData.embeddingData;
            if (fArr2 != null) {
                num = Integer.valueOf(fArr2.length);
            } else {
                num = null;
            }
            sb.append(num);
            sb.append(" not equal db dim:");
            sb.append(this.g);
            mzb.a("FileVectorDatabase", sb.toString());
            return -1;
        }
        ArrayList arrayList2 = new ArrayList();
        int nativeQueryByVector = h.nativeQueryByVector(this.e, vectorData, arrayList2, compareParam, i2, i3);
        if (nativeQueryByVector <= 0) {
            return nativeQueryByVector;
        }
        arrayList.addAll(arrayList2);
        return nativeQueryByVector;
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized int Y2(long j, VectorData vectorData) {
        Integer num;
        Intrinsics.checkNotNullParameter(vectorData, "vectorData");
        if (!isOpen()) {
            mzb.c("FileVectorDatabase", "insert failed: db is not open:" + this.c + ", " + this.d + ", cant update");
            return -1;
        }
        float[] fArr = vectorData.embeddingData;
        if (fArr == null || fArr.length != this.g) {
            StringBuilder sb = new StringBuilder("insert vector data dim:");
            float[] fArr2 = vectorData.embeddingData;
            if (fArr2 != null) {
                num = Integer.valueOf(fArr2.length);
            } else {
                num = null;
            }
            sb.append(num);
            sb.append(" not equal db dim:");
            sb.append(this.g);
            mzb.a("FileVectorDatabase", sb.toString());
            return -1;
        }
        return h.nativeInsert(this.e, j, vectorData);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.d) {
            mzb.c("FileVectorDatabase", "db is already closed");
            return;
        }
        this.f--;
        mzb.b("FileVectorDatabase", "close " + this + ", ref:" + this.f);
        if (this.f <= 0) {
            Companion companion = h;
            companion.nativeFlush(this.e);
            companion.nativeClose(this.e);
            this.d = true;
            mzb.b("FileVectorDatabase", "closed db:" + this.f453a + ", " + this);
        }
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized int d(long j) {
        if (!isOpen()) {
            mzb.c("FileVectorDatabase", "delete failed: db is not open:" + this.c + ", " + this.d + ", cant delete");
            return -1;
        }
        return h.nativeDelete(this.e, j);
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized void flush() {
        if (!isOpen()) {
            mzb.c("FileVectorDatabase", "flush failed: db is not open:" + this.c + ", " + this.d + ", cant flush");
            return;
        }
        h.nativeFlush(this.e);
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized int i1() {
        if (!isOpen()) {
            mzb.c("FileVectorDatabase", "getVectorDataCount failed:db is not open:" + this.c + ", " + this.d + ", cant query");
            return -1;
        }
        return h.nativeGetVectorDataCount(this.e);
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized boolean isOpen() {
        boolean z;
        if (this.c) {
            if (!this.d) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized int l8(long j, float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "vectorData");
        if (!isOpen()) {
            mzb.c("FileVectorDatabase", "insert failed: db is not open:" + this.c + ", " + this.d + ", cant update");
            return -1;
        } else if (fArr.length != this.g) {
            mzb.a("FileVectorDatabase", "insert vector data dim:" + fArr.length + " not equal db dim:" + this.g);
            return -1;
        } else {
            return h.nativeInsert(this.e, j, new VectorData(j, fArr, null, 4, null));
        }
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized boolean open() {
        if (this.d) {
            mzb.c("FileVectorDatabase", "db is closed, use may create new");
            return false;
        }
        if (!this.c) {
            Companion companion = h;
            long nativeOpen = companion.nativeOpen(this.b);
            mzb.b("FileVectorDatabase", "open db:" + this.f453a + ", " + nativeOpen + ", " + this);
            if (nativeOpen != 0) {
                this.e = nativeOpen;
                companion.nativeLoadFile(nativeOpen);
                this.c = true;
            }
        }
        if (this.c) {
            this.f++;
        } else {
            mzb.c("FileVectorDatabase", "open db failed");
        }
        return isOpen();
    }
}
