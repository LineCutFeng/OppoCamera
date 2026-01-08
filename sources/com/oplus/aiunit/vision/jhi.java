package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RecordCountHelper.java */
/* loaded from: classes11.dex */
public final class jhi implements lja {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f5901a = new AtomicInteger(-1);
    public final AtomicInteger b = new AtomicInteger(-1);
    public final AtomicInteger c = new AtomicInteger(-1);
    public final AtomicInteger d = new AtomicInteger(-1);
    public final lmm e;

    public jhi(lmm lmm) {
        this.e = lmm;
    }

    @Override // com.oplus.aiunit.vision.lja
    public final int a(int i, int i2, int i3, long j) {
        DataType dataType = DataType.TECH;
        int value = dataType.value();
        lmm lmm = this.e;
        if (i == value) {
            if (i2 == UploadType.TIMING.value()) {
                AtomicInteger atomicInteger = this.b;
                if (atomicInteger.get() != -1) {
                    return atomicInteger.addAndGet(i3);
                }
                int f = lmm.f(dataType.value(), TrackEventWifi.class) + lmm.f(dataType.value(), TrackEventAllNet.class);
                atomicInteger.set(f);
                return f;
            } else if (i2 != UploadType.HASH.value()) {
                return i3;
            } else {
                AtomicInteger atomicInteger2 = this.d;
                if (atomicInteger2.get() != -1) {
                    return atomicInteger2.addAndGet(i3);
                }
                int f2 = lmm.f(dataType.value(), TrackEventHashWifi.class) + lmm.f(dataType.value(), TrackEventHashAllNet.class);
                atomicInteger2.set(f2);
                return f2;
            }
        } else if (i2 == UploadType.TIMING.value()) {
            AtomicInteger atomicInteger3 = this.f5901a;
            if (atomicInteger3.get() != -1) {
                return atomicInteger3.addAndGet(i3);
            }
            DataType dataType2 = DataType.BIZ;
            int f3 = lmm.f(dataType2.value(), TrackEventWifi.class) + lmm.f(dataType2.value(), TrackEventAllNet.class);
            atomicInteger3.set(f3);
            return f3;
        } else if (i2 != UploadType.HASH.value()) {
            return i3;
        } else {
            AtomicInteger atomicInteger4 = this.c;
            if (atomicInteger4.get() != -1) {
                return atomicInteger4.addAndGet(i3);
            }
            DataType dataType3 = DataType.BIZ;
            int f4 = lmm.f(dataType3.value(), TrackEventHashWifi.class) + lmm.f(dataType3.value(), TrackEventHashAllNet.class);
            atomicInteger4.set(f4);
            return f4;
        }
    }

    @Override // com.oplus.aiunit.vision.lja
    public final void b(int i, int i2, long j) {
        if (i == DataType.TECH.value()) {
            if (i2 == UploadType.TIMING.value()) {
                this.b.set(0);
            } else if (i2 == UploadType.HASH.value()) {
                this.d.set(0);
            }
        } else if (i2 == UploadType.TIMING.value()) {
            this.f5901a.set(0);
        } else if (i2 == UploadType.HASH.value()) {
            this.c.set(0);
        }
    }
}
