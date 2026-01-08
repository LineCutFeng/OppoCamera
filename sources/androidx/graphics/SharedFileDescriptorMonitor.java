package androidx.graphics;

import androidx.hardware.FileDescriptorMonitor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CanvasBufferedRendererV34.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/graphics/SharedFileDescriptorMonitor;", "", "fileDescriptorMonitor", "Landroidx/hardware/FileDescriptorMonitor;", "(Landroidx/hardware/FileDescriptorMonitor;)V", "isMonitoring", "", "()Z", "mRefCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "decrementRef", "", "incrementRef", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SharedFileDescriptorMonitor {
    private final FileDescriptorMonitor fileDescriptorMonitor;
    private final AtomicInteger mRefCount = new AtomicInteger(0);

    public SharedFileDescriptorMonitor(FileDescriptorMonitor fileDescriptorMonitor) {
        Intrinsics.checkNotNullParameter(fileDescriptorMonitor, "fileDescriptorMonitor");
        this.fileDescriptorMonitor = fileDescriptorMonitor;
    }

    public final void decrementRef() {
        if (this.mRefCount.decrementAndGet() <= 0) {
            FileDescriptorMonitor.stopMonitoring$default(this.fileDescriptorMonitor, false, 1, null);
        }
    }

    public final void incrementRef() {
        this.mRefCount.incrementAndGet();
    }

    public final boolean isMonitoring() {
        return this.fileDescriptorMonitor.isMonitoring();
    }
}
