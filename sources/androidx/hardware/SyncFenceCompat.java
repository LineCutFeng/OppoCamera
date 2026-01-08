package androidx.hardware;

import android.hardware.SyncFence;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SyncFenceCompat.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0011\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0007J\u0006\u0010\u0013\u001a\u00020\fR\u0014\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Landroidx/hardware/SyncFenceCompat;", "Ljava/lang/AutoCloseable;", "syncFence", "Landroidx/hardware/SyncFenceV19;", "(Landroidx/hardware/SyncFenceV19;)V", "Landroid/hardware/SyncFence;", "(Landroid/hardware/SyncFence;)V", "mImpl", "Landroidx/hardware/SyncFenceImpl;", "getMImpl$graphics_core_release", "()Landroidx/hardware/SyncFenceImpl;", "await", "", "timeoutNanos", "", "awaitForever", "close", "", "getSignalTimeNanos", "isValid", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SyncFenceCompat implements AutoCloseable {
    public static final Companion Companion = new Companion(null);
    public static final long SIGNAL_TIME_INVALID = -1;
    public static final long SIGNAL_TIME_PENDING = Long.MAX_VALUE;
    private final SyncFenceImpl mImpl;

    /* compiled from: SyncFenceCompat.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Landroidx/hardware/SyncFenceCompat$Companion;", "", "()V", "SIGNAL_TIME_INVALID", "", "SIGNAL_TIME_PENDING", "createNativeSyncFence", "Landroidx/hardware/SyncFenceCompat;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final SyncFenceCompat createNativeSyncFence() {
            return SyncFenceCompatVerificationHelper.Companion.createSyncFenceCompatV33();
        }

        private Companion() {
        }
    }

    public SyncFenceCompat(SyncFenceV19 syncFenceV19) {
        Intrinsics.checkNotNullParameter(syncFenceV19, "syncFence");
        this.mImpl = syncFenceV19;
    }

    @JvmStatic
    public static final SyncFenceCompat createNativeSyncFence() {
        return Companion.createNativeSyncFence();
    }

    public final boolean await(long j) {
        return this.mImpl.await(j);
    }

    public final boolean awaitForever() {
        return this.mImpl.awaitForever();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.mImpl.close();
    }

    public final SyncFenceImpl getMImpl$graphics_core_release() {
        return this.mImpl;
    }

    @RequiresApi(26)
    public final long getSignalTimeNanos() {
        return this.mImpl.getSignalTimeNanos();
    }

    public final boolean isValid() {
        return this.mImpl.isValid();
    }

    @RequiresApi(33)
    public SyncFenceCompat(SyncFence syncFence) {
        Intrinsics.checkNotNullParameter(syncFence, "syncFence");
        this.mImpl = new SyncFenceV33(syncFence);
    }
}
