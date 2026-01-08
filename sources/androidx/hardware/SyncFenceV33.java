package androidx.hardware;

import android.hardware.SyncFence;
import androidx.annotation.RequiresApi;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SyncFenceV33.kt */
@RequiresApi(33)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\tH\u0016R\u0014\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Landroidx/hardware/SyncFenceV33;", "Landroidx/hardware/SyncFenceImpl;", "syncFence", "Landroid/hardware/SyncFence;", "(Landroid/hardware/SyncFence;)V", "mSyncFence", "getMSyncFence$graphics_core_release", "()Landroid/hardware/SyncFence;", "await", "", "timeoutNanos", "", "awaitForever", "close", "", "getSignalTimeNanos", "isValid", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SyncFenceV33 implements SyncFenceImpl {
    private final SyncFence mSyncFence;

    public SyncFenceV33(SyncFence syncFence) {
        Intrinsics.checkNotNullParameter(syncFence, "syncFence");
        this.mSyncFence = syncFence;
    }

    @Override // androidx.hardware.SyncFenceImpl
    public boolean await(long j) {
        return this.mSyncFence.await(Duration.ofNanos(j));
    }

    @Override // androidx.hardware.SyncFenceImpl
    public boolean awaitForever() {
        return this.mSyncFence.awaitForever();
    }

    @Override // androidx.hardware.SyncFenceImpl
    public void close() {
        this.mSyncFence.close();
    }

    public final SyncFence getMSyncFence$graphics_core_release() {
        return this.mSyncFence;
    }

    @Override // androidx.hardware.SyncFenceImpl
    public long getSignalTimeNanos() {
        return this.mSyncFence.getSignalTime();
    }

    @Override // androidx.hardware.SyncFenceImpl
    public boolean isValid() {
        return this.mSyncFence.isValid();
    }
}
