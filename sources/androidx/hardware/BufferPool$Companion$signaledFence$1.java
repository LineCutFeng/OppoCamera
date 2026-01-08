package androidx.hardware;

import androidx.exifinterface.media.ExifInterface;
import androidx.hardware.BufferPool;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BufferPool.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/hardware/BufferPool$BufferProvider;", TrackHelper.KEY_ENTRY, "Landroidx/hardware/BufferPool$Entry;", "invoke", "(Landroidx/hardware/BufferPool$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BufferPool$Companion$signaledFence$1 extends Lambda implements Function1<BufferPool.Entry<?>, Boolean> {
    public static final BufferPool$Companion$signaledFence$1 INSTANCE = new BufferPool$Companion$signaledFence$1();

    public BufferPool$Companion$signaledFence$1() {
        super(1);
    }

    public final Boolean invoke(BufferPool.Entry<?> entry) {
        Intrinsics.checkNotNullParameter(entry, TrackHelper.KEY_ENTRY);
        SyncFenceCompat releaseFence = entry.getReleaseFence();
        return Boolean.valueOf(releaseFence == null || releaseFence.getSignalTimeNanos() != Long.MAX_VALUE);
    }
}
