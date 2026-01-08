package org.apache.commons.io.input;

import java.io.InputStream;
import java.io.InterruptedIOException;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* loaded from: classes3.dex */
public final class ThrottledInputStream extends CountingInputStream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final long maxBytesPerSecond;
    private final long startTime;
    private Duration totalSleepDuration;

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<ThrottledInputStream, Builder> {
        private long maxBytesPerSecond = Long.MAX_VALUE;

        public void setMaxBytesPerSecond(long j) {
            this.maxBytesPerSecond = j;
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public ThrottledInputStream get() {
            return new ThrottledInputStream(getInputStream(), this.maxBytesPerSecond);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private long getBytesPerSecond() {
        long currentTimeMillis = (System.currentTimeMillis() - this.startTime) / 1000;
        if (currentTimeMillis == 0) {
            return getByteCount();
        }
        return getByteCount() / currentTimeMillis;
    }

    private long getSleepMillis() {
        return toSleepMillis(getByteCount(), this.maxBytesPerSecond, System.currentTimeMillis() - this.startTime);
    }

    private void throttle() {
        long sleepMillis = getSleepMillis();
        if (sleepMillis > 0) {
            this.totalSleepDuration = this.totalSleepDuration.plus(sleepMillis, ChronoUnit.MILLIS);
            try {
                TimeUnit.MILLISECONDS.sleep(sleepMillis);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException("Thread aborted");
            }
        }
    }

    public static long toSleepMillis(long j, long j2, long j3) {
        if (j <= 0 || j2 <= 0 || j3 == 0) {
            return 0;
        }
        long j4 = (long) (((((double) j) / ((double) j2)) * 1000.0d) - ((double) j3));
        if (j4 <= 0) {
            return 0;
        }
        return j4;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream
    public void beforeRead(int i) {
        throttle();
    }

    public Duration getTotalSleepDuration() {
        return this.totalSleepDuration;
    }

    @Override // java.lang.Object
    public String toString() {
        return "ThrottledInputStream[bytesRead=" + getByteCount() + ", maxBytesPerSec=" + this.maxBytesPerSecond + ", bytesPerSec=" + getBytesPerSecond() + ", totalSleepDuration=" + this.totalSleepDuration + ']';
    }

    private ThrottledInputStream(InputStream inputStream, long j) {
        super(inputStream);
        this.startTime = System.currentTimeMillis();
        this.totalSleepDuration = Duration.ZERO;
        this.maxBytesPerSecond = j;
    }
}
