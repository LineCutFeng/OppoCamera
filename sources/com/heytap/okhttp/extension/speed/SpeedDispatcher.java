package com.heytap.okhttp.extension.speed;

import com.heytap.common.iinterface.SpeedListener;
import com.oplus.aiunit.vision.r3l;
import com.oplus.aiunit.vision.w3l;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeedDispatcher.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b$\u0010%J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0003\u001a\u00020\u0002J\u001e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rJ\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rJ\u0016\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0010J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0010R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u001a\u0010 \u001a\u00020\u001f8\u0000X\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/heytap/okhttp/extension/speed/SpeedDispatcher;", "", "", "enableSpeedLimit", "", "Lcom/heytap/common/iinterface/SpeedListener;", "listener", "", "sampleRatio", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "registerSpeedListener", "unregisterSpeedListener", "", "percent", "setDownSpeedLimit", "", "baseFullDownSpeed", "speed", "setDownSpeedUpperBound", "setDownSpeedLowerBound", "setUpSpeedLimit", "baseFullUpSpeed", "setUpSpeedUpperBound", "setUpSpeedLowerBound", "Lcom/oplus/aiunit/vision/r3l;", "speedDetector", "Lcom/oplus/aiunit/vision/r3l;", "getSpeedDetector", "()Lcom/oplus/aiunit/vision/r3l;", "Z", "Lcom/oplus/aiunit/vision/w3l;", "speedManager", "Lcom/oplus/aiunit/vision/w3l;", "getSpeedManager$okhttp4_extension_release", "()Lcom/oplus/aiunit/vision/w3l;", "<init>", "(Lcom/oplus/aiunit/vision/w3l;)V", "okhttp4_extension_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class SpeedDispatcher {
    private boolean enableSpeedLimit;
    private final r3l speedDetector;
    private final w3l speedManager;

    public SpeedDispatcher(w3l w3l) {
        Intrinsics.checkNotNullParameter(w3l, "speedManager");
        this.speedManager = w3l;
        this.speedDetector = new r3l(w3l);
    }

    public final void enableSpeedLimit(boolean z) {
        this.enableSpeedLimit = z;
    }

    public final r3l getSpeedDetector() {
        return this.speedDetector;
    }

    public final w3l getSpeedManager$okhttp4_extension_release() {
        return this.speedManager;
    }

    public final boolean registerSpeedListener(SpeedListener speedListener, int i, TimeUnit timeUnit) {
        boolean z;
        Intrinsics.checkNotNullParameter(speedListener, "listener");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            long convert = timeUnit2.convert((long) i, timeUnit);
            r3l r3l = this.speedDetector;
            synchronized (r3l) {
                Intrinsics.checkNotNullParameter(speedListener, "listener");
                if (r3l.j == null) {
                    ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) r3l.g.getValue();
                    Intrinsics.checkNotNullExpressionValue(scheduledExecutorService, "this.callbackExecutor");
                    if (!scheduledExecutorService.isShutdown()) {
                        try {
                            r3l.j = speedListener;
                            r3l.k = convert;
                            r3l.h = ((ScheduledExecutorService) r3l.g.getValue()).scheduleAtFixedRate((Runnable) r3l.i.getValue(), convert, convert, timeUnit2);
                            return true;
                        } catch (RejectedExecutionException unused) {
                            r3l.j = null;
                        }
                    }
                }
                return false;
            }
        }
        throw new IllegalArgumentException("sample ratio must larger than 0".toString());
    }

    public final void setDownSpeedLimit(double d) {
        boolean z = false;
        if (d > ((double) 0) && d <= ((double) 1)) {
            z = true;
        }
        if (z) {
            this.speedManager.d = d;
            this.speedManager.f = 0;
            r3l r3l = this.speedDetector;
            r3l.f9267a = r3l.c;
            return;
        }
        throw new IllegalArgumentException("Percentage must be between 0~1".toString());
    }

    public final void setDownSpeedLowerBound(long j) {
        boolean z;
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.speedManager.h = j;
            return;
        }
        throw new IllegalArgumentException("speed must be lager than 0".toString());
    }

    public final void setDownSpeedUpperBound(long j) {
        boolean z;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.speedManager.f = j;
            this.speedManager.d = 1.0d;
            return;
        }
        throw new IllegalArgumentException("speed must be lager than 0".toString());
    }

    public final void setUpSpeedLimit(double d) {
        boolean z = false;
        if (d > ((double) 0) && d <= ((double) 1)) {
            z = true;
        }
        if (z) {
            this.speedManager.c = d;
            this.speedManager.e = 0;
            r3l r3l = this.speedDetector;
            r3l.b = r3l.d;
            return;
        }
        throw new IllegalArgumentException("Percentage must be between 0~1".toString());
    }

    public final void setUpSpeedLowerBound(long j) {
        boolean z;
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.speedManager.g = j;
            return;
        }
        throw new IllegalArgumentException("speed must be lager than 0".toString());
    }

    public final void setUpSpeedUpperBound(long j) {
        boolean z;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.speedManager.e = j;
            this.speedManager.c = 1.0d;
            return;
        }
        throw new IllegalArgumentException("speed must be lager than 0".toString());
    }

    public final void unregisterSpeedListener() {
        r3l r3l = this.speedDetector;
        synchronized (r3l) {
            ScheduledFuture<?> scheduledFuture = r3l.h;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            r3l.j = null;
        }
    }

    public final boolean enableSpeedLimit() {
        return this.enableSpeedLimit;
    }

    public final void setDownSpeedLimit(double d, long j) {
        boolean z = false;
        if (d > ((double) 0) && d <= ((double) 1)) {
            z = true;
        }
        if (z) {
            this.speedManager.d = d;
            this.speedManager.f = 0;
            this.speedDetector.f9267a = j;
            return;
        }
        throw new IllegalArgumentException("Percentage must be between 0~1".toString());
    }

    public final void setUpSpeedLimit(double d, long j) {
        boolean z = false;
        if (d > ((double) 0) && d <= ((double) 1)) {
            z = true;
        }
        if (z) {
            this.speedManager.c = d;
            this.speedManager.e = 0;
            this.speedDetector.b = j;
            return;
        }
        throw new IllegalArgumentException("Percentage must be between 0~1".toString());
    }
}
