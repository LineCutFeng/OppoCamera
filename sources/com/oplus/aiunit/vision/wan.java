package com.oplus.aiunit.vision;

import com.ai.slp.data.CompareParam;
import com.ai.slp.data.FileVectorDatabase;
import com.ai.slp.data.VectorData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class wan implements hpa {

    /* renamed from: a  reason: collision with root package name */
    public final hpa f11624a;
    public boolean b;
    public boolean c;

    public wan(FileVectorDatabase fileVectorDatabase) {
        Intrinsics.checkNotNullParameter(fileVectorDatabase, "actualDB");
        this.f11624a = fileVectorDatabase;
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized int F(VectorData vectorData, ArrayList arrayList, CompareParam compareParam, int i, int i2) {
        Intrinsics.checkNotNullParameter(vectorData, "vectorData");
        Intrinsics.checkNotNullParameter(arrayList, "out");
        Intrinsics.checkNotNullParameter(compareParam, "compareParam");
        if (!isOpen()) {
            mzb.c("VectorDatabaseWrapper", "query failed, not open");
            return -1;
        }
        return this.f11624a.F(vectorData, arrayList, compareParam, i, i2);
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized int Y2(long j, VectorData vectorData) {
        Intrinsics.checkNotNullParameter(vectorData, "vectorData");
        if (!isOpen()) {
            mzb.c("VectorDatabaseWrapper", "insert failed, not open");
            return -1;
        }
        return this.f11624a.Y2(j, vectorData);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.c && !this.b) {
            mzb.b("VectorDatabaseWrapper", "close:" + this);
            this.f11624a.close();
            this.b = true;
        }
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized int d(long j) {
        if (!isOpen()) {
            mzb.c("VectorDatabaseWrapper", "delete failed, not open");
            return -1;
        }
        return this.f11624a.d(j);
    }

    @Override // java.lang.Object
    public final synchronized void finalize() {
        close();
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized void flush() {
        if (!isOpen()) {
            mzb.c("VectorDatabaseWrapper", "flush failed, not open");
        } else {
            this.f11624a.flush();
        }
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized int i1() {
        if (!isOpen()) {
            mzb.c("VectorDatabaseWrapper", "getVectorDataCount failed, not open");
            return -1;
        }
        return this.f11624a.i1();
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized boolean isOpen() {
        boolean z;
        if (this.c && !this.b) {
            if (this.f11624a.isOpen()) {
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
            mzb.c("VectorDatabaseWrapper", "insert failed, not open");
            return -1;
        }
        return this.f11624a.l8(j, fArr);
    }

    @Override // com.oplus.aiunit.vision.hpa
    public final synchronized boolean open() {
        if (!this.c) {
            boolean open = this.f11624a.open();
            this.c = open;
            if (open) {
                mzb.b("VectorDatabaseWrapper", "opened:" + this);
            }
        }
        return this.c;
    }
}
