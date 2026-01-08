package androidx.hardware;

import androidx.annotation.RequiresApi;
import kotlin.Metadata;

/* compiled from: SyncFenceImpl.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0005H'J\b\u0010\n\u001a\u00020\u0003H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/hardware/SyncFenceImpl;", "", "await", "", "timeoutNanos", "", "awaitForever", "close", "", "getSignalTimeNanos", "isValid", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public interface SyncFenceImpl {
    boolean await(long j);

    boolean awaitForever();

    @Override // androidx.hardware.SyncFenceImpl
    void close();

    @RequiresApi(26)
    long getSignalTimeNanos();

    boolean isValid();
}
