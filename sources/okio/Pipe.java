package okio;

import com.oplus.aiunit.vision.aw;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Pipe.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010)\u001a\u00020*J\u000e\u0010+\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020\u0014J\r\u0010\u001f\u001a\u00020\u0014H\u0007¢\u0006\u0002\b,J\r\u0010#\u001a\u00020$H\u0007¢\u0006\u0002\b-J&\u0010.\u001a\u00020**\u00020\u00142\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020*00¢\u0006\u0002\b1H\bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001f\u001a\u00020\u00148G¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u001a\u0010 \u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000eR\u0013\u0010#\u001a\u00020$8G¢\u0006\b\n\u0000\u001a\u0004\b#\u0010%R\u001a\u0010&\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010\u000e¨\u00062"}, d2 = {"Lokio/Pipe;", "", "maxBufferSize", "", "(J)V", Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "Lokio/Buffer;", "getBuffer$okio", "()Lokio/Buffer;", "canceled", "", "getCanceled$okio", "()Z", "setCanceled$okio", "(Z)V", "condition", "Ljava/util/concurrent/locks/Condition;", "getCondition", "()Ljava/util/concurrent/locks/Condition;", "foldedSink", "Lokio/Sink;", "getFoldedSink$okio", "()Lokio/Sink;", "setFoldedSink$okio", "(Lokio/Sink;)V", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "getLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "getMaxBufferSize$okio", "()J", "sink", "sinkClosed", "getSinkClosed$okio", "setSinkClosed$okio", "source", "Lokio/Source;", "()Lokio/Source;", "sourceClosed", "getSourceClosed$okio", "setSourceClosed$okio", TrackHelper.KEY_CANCEL, "", "fold", "-deprecated_sink", "-deprecated_source", "forward", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pipe.kt\nokio/Pipe\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timeout.kt\nokio/Timeout\n*L\n1#1,257:1\n1#2:258\n268#3,26:259\n*S KotlinDebug\n*F\n+ 1 Pipe.kt\nokio/Pipe\n*L\n217#1:259,26\n*E\n"})
/* loaded from: classes3.dex */
public final class Pipe {
    private final Buffer buffer = new Buffer();
    private boolean canceled;
    private final Condition condition;
    private Sink foldedSink;
    private final ReentrantLock lock;
    private final long maxBufferSize;
    private final Sink sink;
    private boolean sinkClosed;
    private final Source source;
    private boolean sourceClosed;

    public Pipe(long j) {
        boolean z;
        this.maxBufferSize = j;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(newCondition, "lock.newCondition()");
        this.condition = newCondition;
        if (j >= 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.sink = new Sink(this) { // from class: okio.Pipe$sink$1
                final /* synthetic */ Pipe this$0;
                private final Timeout timeout = new Timeout();

                {
                    this.this$0 = r1;
                }

                @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
                public void close() {
                    ReentrantLock lock = this.this$0.getLock();
                    Pipe pipe = this.this$0;
                    lock.lock();
                    try {
                        if (!pipe.getSinkClosed$okio()) {
                            Sink foldedSink$okio = pipe.getFoldedSink$okio();
                            if (foldedSink$okio == null) {
                                if (pipe.getSourceClosed$okio() && pipe.getBuffer$okio().size() > 0) {
                                    throw new IOException("source is closed");
                                }
                                pipe.setSinkClosed$okio(true);
                                pipe.getCondition().signalAll();
                                foldedSink$okio = null;
                            }
                            Unit unit = Unit.INSTANCE;
                            if (foldedSink$okio != null) {
                                Pipe pipe2 = this.this$0;
                                Timeout timeout = foldedSink$okio.timeout();
                                Timeout timeout2 = pipe2.sink().timeout();
                                long timeoutNanos = timeout.timeoutNanos();
                                long minTimeout = Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos());
                                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                timeout.timeout(minTimeout, timeUnit);
                                if (timeout.hasDeadline()) {
                                    long deadlineNanoTime = timeout.deadlineNanoTime();
                                    if (timeout2.hasDeadline()) {
                                        timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
                                    }
                                    try {
                                        foldedSink$okio.close();
                                        timeout.timeout(timeoutNanos, timeUnit);
                                        if (timeout2.hasDeadline()) {
                                            timeout.deadlineNanoTime(deadlineNanoTime);
                                        }
                                    } catch (Throwable th) {
                                        timeout.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                                        if (timeout2.hasDeadline()) {
                                            timeout.deadlineNanoTime(deadlineNanoTime);
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (timeout2.hasDeadline()) {
                                        timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
                                    }
                                    try {
                                        foldedSink$okio.close();
                                        timeout.timeout(timeoutNanos, timeUnit);
                                        if (timeout2.hasDeadline()) {
                                            timeout.clearDeadline();
                                        }
                                    } catch (Throwable th2) {
                                        timeout.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                                        if (timeout2.hasDeadline()) {
                                            timeout.clearDeadline();
                                        }
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } finally {
                        lock.unlock();
                    }
                }

                @Override // okio.Sink, java.io.Flushable
                public void flush() {
                    ReentrantLock lock = this.this$0.getLock();
                    Pipe pipe = this.this$0;
                    lock.lock();
                    try {
                        if (!(!pipe.getSinkClosed$okio())) {
                            throw new IllegalStateException("closed".toString());
                        } else if (!pipe.getCanceled$okio()) {
                            Sink foldedSink$okio = pipe.getFoldedSink$okio();
                            if (foldedSink$okio == null) {
                                if (pipe.getSourceClosed$okio() && pipe.getBuffer$okio().size() > 0) {
                                    throw new IOException("source is closed");
                                }
                                foldedSink$okio = null;
                            }
                            Unit unit = Unit.INSTANCE;
                            if (foldedSink$okio != null) {
                                Pipe pipe2 = this.this$0;
                                Timeout timeout = foldedSink$okio.timeout();
                                Timeout timeout2 = pipe2.sink().timeout();
                                long timeoutNanos = timeout.timeoutNanos();
                                long minTimeout = Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos());
                                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                timeout.timeout(minTimeout, timeUnit);
                                if (timeout.hasDeadline()) {
                                    long deadlineNanoTime = timeout.deadlineNanoTime();
                                    if (timeout2.hasDeadline()) {
                                        timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
                                    }
                                    try {
                                        foldedSink$okio.flush();
                                        timeout.timeout(timeoutNanos, timeUnit);
                                        if (timeout2.hasDeadline()) {
                                            timeout.deadlineNanoTime(deadlineNanoTime);
                                        }
                                    } catch (Throwable th) {
                                        timeout.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                                        if (timeout2.hasDeadline()) {
                                            timeout.deadlineNanoTime(deadlineNanoTime);
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (timeout2.hasDeadline()) {
                                        timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
                                    }
                                    try {
                                        foldedSink$okio.flush();
                                        timeout.timeout(timeoutNanos, timeUnit);
                                        if (timeout2.hasDeadline()) {
                                            timeout.clearDeadline();
                                        }
                                    } catch (Throwable th2) {
                                        timeout.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                                        if (timeout2.hasDeadline()) {
                                            timeout.clearDeadline();
                                        }
                                        throw th2;
                                    }
                                }
                            }
                        } else {
                            throw new IOException("canceled");
                        }
                    } finally {
                        lock.unlock();
                    }
                }

                @Override // okio.Sink
                public Timeout timeout() {
                    return this.timeout;
                }

                /* JADX WARNING: Code restructure failed: missing block: B:26:0x0077, code lost:
                    r1 = kotlin.Unit.INSTANCE;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:28:0x007c, code lost:
                    if (r2 == null) goto L_0x010f;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:29:0x007e, code lost:
                    r11 = r11.this$0;
                    r0 = r2.timeout();
                    r11 = r11.sink().timeout();
                    r3 = r0.timeoutNanos();
                    r5 = okio.Timeout.Companion.minTimeout(r11.timeoutNanos(), r0.timeoutNanos());
                    r1 = java.util.concurrent.TimeUnit.NANOSECONDS;
                    r0.timeout(r5, r1);
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a7, code lost:
                    if (r0.hasDeadline() == false) goto L_0x00e2;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a9, code lost:
                    r5 = r0.deadlineNanoTime();
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b1, code lost:
                    if (r11.hasDeadline() == false) goto L_0x00c2;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b3, code lost:
                    r0.deadlineNanoTime(java.lang.Math.min(r0.deadlineNanoTime(), r11.deadlineNanoTime()));
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:34:0x00c2, code lost:
                    r2.write(r12, r13);
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:35:0x00c5, code lost:
                    r0.timeout(r3, r1);
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:36:0x00cc, code lost:
                    if (r11.hasDeadline() == false) goto L_?;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ce, code lost:
                    r0.deadlineNanoTime(r5);
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d2, code lost:
                    r12 = move-exception;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d3, code lost:
                    r0.timeout(r3, java.util.concurrent.TimeUnit.NANOSECONDS);
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:40:0x00dc, code lost:
                    if (r11.hasDeadline() != false) goto L_0x00de;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:41:0x00de, code lost:
                    r0.deadlineNanoTime(r5);
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:42:0x00e1, code lost:
                    throw r12;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:44:0x00e6, code lost:
                    if (r11.hasDeadline() == false) goto L_0x00ef;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:45:0x00e8, code lost:
                    r0.deadlineNanoTime(r11.deadlineNanoTime());
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ef, code lost:
                    r2.write(r12, r13);
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f2, code lost:
                    r0.timeout(r3, r1);
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:48:0x00f9, code lost:
                    if (r11.hasDeadline() == false) goto L_?;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:49:0x00fb, code lost:
                    r0.clearDeadline();
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:50:0x00ff, code lost:
                    r12 = move-exception;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:51:0x0100, code lost:
                    r0.timeout(r3, java.util.concurrent.TimeUnit.NANOSECONDS);
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:52:0x0109, code lost:
                    if (r11.hasDeadline() != false) goto L_0x010b;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:53:0x010b, code lost:
                    r0.clearDeadline();
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:54:0x010e, code lost:
                    throw r12;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:55:0x010f, code lost:
                    return;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
                    return;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:78:?, code lost:
                    return;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
                    return;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:80:?, code lost:
                    return;
                 */
                @Override // okio.Sink
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void write(okio.Buffer r12, long r13) {
                    /*
                    // Method dump skipped, instructions count: 295
                    */
                    throw new UnsupportedOperationException("Method not decompiled: okio.Pipe$sink$1.write(okio.Buffer, long):void");
                }
            };
            this.source = new Source(this) { // from class: okio.Pipe$source$1
                final /* synthetic */ Pipe this$0;
                private final Timeout timeout = new Timeout();

                {
                    this.this$0 = r1;
                }

                @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    ReentrantLock lock = this.this$0.getLock();
                    Pipe pipe = this.this$0;
                    lock.lock();
                    try {
                        pipe.setSourceClosed$okio(true);
                        pipe.getCondition().signalAll();
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        lock.unlock();
                    }
                }

                /* JADX INFO: finally extract failed */
                @Override // okio.Source
                public long read(Buffer buffer, long j2) {
                    Intrinsics.checkNotNullParameter(buffer, "sink");
                    ReentrantLock lock = this.this$0.getLock();
                    Pipe pipe = this.this$0;
                    lock.lock();
                    try {
                        if (!(!pipe.getSourceClosed$okio())) {
                            throw new IllegalStateException("closed".toString());
                        } else if (!pipe.getCanceled$okio()) {
                            while (pipe.getBuffer$okio().size() == 0) {
                                if (pipe.getSinkClosed$okio()) {
                                    lock.unlock();
                                    return -1;
                                }
                                this.timeout.awaitSignal(pipe.getCondition());
                                if (pipe.getCanceled$okio()) {
                                    throw new IOException("canceled");
                                }
                            }
                            long read = pipe.getBuffer$okio().read(buffer, j2);
                            pipe.getCondition().signalAll();
                            lock.unlock();
                            return read;
                        } else {
                            throw new IOException("canceled");
                        }
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                }

                @Override // okio.Source
                public Timeout timeout() {
                    return this.timeout;
                }
            };
            return;
        }
        throw new IllegalArgumentException(aw.a("maxBufferSize < 1: ", j).toString());
    }

    private final void forward(Sink sink, Function1<? super Sink, Unit> function1) {
        Timeout timeout = sink.timeout();
        Timeout timeout2 = sink().timeout();
        long timeoutNanos = timeout.timeoutNanos();
        long minTimeout = Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        timeout.timeout(minTimeout, timeUnit);
        if (timeout.hasDeadline()) {
            long deadlineNanoTime = timeout.deadlineNanoTime();
            if (timeout2.hasDeadline()) {
                timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
            }
            try {
                function1.invoke(sink);
                Unit unit = Unit.INSTANCE;
                InlineMarker.finallyStart(1);
                timeout.timeout(timeoutNanos, timeUnit);
                if (timeout2.hasDeadline()) {
                    timeout.deadlineNanoTime(deadlineNanoTime);
                }
                InlineMarker.finallyEnd(1);
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                timeout.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                if (timeout2.hasDeadline()) {
                    timeout.deadlineNanoTime(deadlineNanoTime);
                }
                InlineMarker.finallyEnd(1);
                throw th;
            }
        } else {
            if (timeout2.hasDeadline()) {
                timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
            }
            try {
                function1.invoke(sink);
                Unit unit2 = Unit.INSTANCE;
                InlineMarker.finallyStart(1);
                timeout.timeout(timeoutNanos, timeUnit);
                if (timeout2.hasDeadline()) {
                    timeout.clearDeadline();
                }
                InlineMarker.finallyEnd(1);
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                timeout.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                if (timeout2.hasDeadline()) {
                    timeout.clearDeadline();
                }
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sink", imports = {}))
    @JvmName(name = "-deprecated_sink")
    /* renamed from: -deprecated_sink  reason: not valid java name */
    public final Sink m1802deprecated_sink() {
        return this.sink;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "source", imports = {}))
    @JvmName(name = "-deprecated_source")
    /* renamed from: -deprecated_source  reason: not valid java name */
    public final Source m1803deprecated_source() {
        return this.source;
    }

    public final void cancel() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.canceled = true;
            this.buffer.clear();
            this.condition.signalAll();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void fold(Sink sink) {
        boolean z;
        Intrinsics.checkNotNullParameter(sink, "sink");
        while (true) {
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                if (this.foldedSink == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    throw new IllegalStateException("sink already folded".toString());
                } else if (this.canceled) {
                    this.foldedSink = sink;
                    throw new IOException("canceled");
                } else if (this.buffer.exhausted()) {
                    this.sourceClosed = true;
                    this.foldedSink = sink;
                    reentrantLock.unlock();
                    return;
                } else {
                    boolean z2 = this.sinkClosed;
                    Buffer buffer = new Buffer();
                    Buffer buffer2 = this.buffer;
                    buffer.write(buffer2, buffer2.size());
                    this.condition.signalAll();
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                    try {
                        sink.write(buffer, buffer.size());
                        if (z2) {
                            sink.close();
                        } else {
                            sink.flush();
                        }
                    } catch (Throwable th) {
                        ReentrantLock reentrantLock2 = this.lock;
                        reentrantLock2.lock();
                        try {
                            this.sourceClosed = true;
                            this.condition.signalAll();
                            Unit unit2 = Unit.INSTANCE;
                            reentrantLock2.unlock();
                            throw th;
                        } catch (Throwable th2) {
                            reentrantLock2.unlock();
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                reentrantLock.unlock();
                throw th3;
            }
        }
    }

    public final Buffer getBuffer$okio() {
        return this.buffer;
    }

    public final boolean getCanceled$okio() {
        return this.canceled;
    }

    public final Condition getCondition() {
        return this.condition;
    }

    public final Sink getFoldedSink$okio() {
        return this.foldedSink;
    }

    public final ReentrantLock getLock() {
        return this.lock;
    }

    public final long getMaxBufferSize$okio() {
        return this.maxBufferSize;
    }

    public final boolean getSinkClosed$okio() {
        return this.sinkClosed;
    }

    public final boolean getSourceClosed$okio() {
        return this.sourceClosed;
    }

    public final void setCanceled$okio(boolean z) {
        this.canceled = z;
    }

    public final void setFoldedSink$okio(Sink sink) {
        this.foldedSink = sink;
    }

    public final void setSinkClosed$okio(boolean z) {
        this.sinkClosed = z;
    }

    public final void setSourceClosed$okio(boolean z) {
        this.sourceClosed = z;
    }

    @JvmName(name = "sink")
    public final Sink sink() {
        return this.sink;
    }

    @JvmName(name = "source")
    public final Source source() {
        return this.source;
    }
}
