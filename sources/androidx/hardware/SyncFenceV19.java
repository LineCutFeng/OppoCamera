package androidx.hardware;

import androidx.annotation.RequiresApi;
import androidx.graphics.utils.JniVisible;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SyncFenceV19.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0003J\b\u0010\u0010\u001a\u00020\u000eH\u0004J\b\u0010\u0011\u001a\u00020\u000bH\u0017J\b\u0010\u0012\u001a\u00020\tH\u0016J\u0011\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004H J\u0011\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H J\u0019\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/hardware/SyncFenceV19;", "Ljava/lang/AutoCloseable;", "Landroidx/hardware/SyncFenceImpl;", "fd", "", "(I)V", "fenceLock", "Ljava/util/concurrent/locks/ReentrantLock;", "await", "", "timeoutNanos", "", "awaitForever", "close", "", "dupeFileDescriptor", "finalize", "getSignalTimeNanos", "isValid", "nClose", "nDup", "nWait", "timeoutMillis", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JniVisible
@SourceDebugExtension({"SMAP\nSyncFenceV19.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncFenceV19.kt\nandroidx/hardware/SyncFenceV19\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
/* loaded from: classes.dex */
public final class SyncFenceV19 implements AutoCloseable, SyncFenceImpl {
    public static final Companion Companion = new Companion(null);
    private int fd;
    private final ReentrantLock fenceLock = new ReentrantLock();

    /* compiled from: SyncFenceV19.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/hardware/SyncFenceV19$Companion;", "", "()V", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        System.loadLibrary("graphics-core");
    }

    public SyncFenceV19(int i) {
        this.fd = i;
    }

    @JniVisible
    private final int dupeFileDescriptor() {
        int i;
        ReentrantLock reentrantLock = this.fenceLock;
        reentrantLock.lock();
        try {
            if (isValid()) {
                i = nDup(this.fd);
            } else {
                i = -1;
            }
            return i;
        } finally {
            reentrantLock.unlock();
        }
    }

    @JniVisible
    private final native void nClose(int i);

    @JniVisible
    private final native int nDup(int i);

    @JniVisible
    private final native boolean nWait(int i, int i2);

    @Override // androidx.hardware.SyncFenceImpl
    public boolean await(long j) {
        int i;
        ReentrantLock reentrantLock = this.fenceLock;
        reentrantLock.lock();
        try {
            if (isValid()) {
                if (j < 0) {
                    i = -1;
                } else {
                    i = (int) TimeUnit.NANOSECONDS.toMillis(j);
                }
                return nWait(this.fd, i);
            }
            reentrantLock.unlock();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.hardware.SyncFenceImpl
    public boolean awaitForever() {
        return await(-1);
    }

    @Override // java.lang.AutoCloseable, androidx.hardware.SyncFenceImpl
    public void close() {
        ReentrantLock reentrantLock = this.fenceLock;
        reentrantLock.lock();
        try {
            if (isValid()) {
                nClose(this.fd);
                this.fd = -1;
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.lang.Object
    public final void finalize() {
        close();
    }

    @Override // androidx.hardware.SyncFenceImpl
    @RequiresApi(26)
    public long getSignalTimeNanos() {
        long j;
        ReentrantLock reentrantLock = this.fenceLock;
        reentrantLock.lock();
        try {
            if (isValid()) {
                j = SyncFenceBindings.Companion.nGetSignalTime(this.fd);
            } else {
                j = -1;
            }
            return j;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // androidx.hardware.SyncFenceImpl
    public boolean isValid() {
        boolean z;
        ReentrantLock reentrantLock = this.fenceLock;
        reentrantLock.lock();
        try {
            if (this.fd != -1) {
                z = true;
            } else {
                z = false;
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }
}
