package androidx.hardware;

import android.util.Log;
import androidx.graphics.utils.HandlerThreadExecutor;
import androidx.hardware.FileDescriptorMonitor;
import androidx.hardware.SyncFenceBindings;
import com.oplus.aiunit.vision.lu7;
import com.oplus.aiunit.vision.mu7;
import com.oplus.channel.client.utils.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FileDescriptorMonitor.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 %2\u00020\u0001:\u0002%&B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0014\u0010\u001a\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\b\u0010\u001c\u001a\u00020\u000eH\u0002J\b\u0010\u001d\u001a\u00020\u000eH\u0002J\b\u0010\u001e\u001a\u00020\u000eH\u0002J\b\u0010\u001f\u001a\u00020\u000eH\u0002J\u0006\u0010 \u001a\u00020\u000eJ\u0010\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020\u0007J\b\u0010#\u001a\u00020\u000eH\u0002J\f\u0010$\u001a\u00020\u0005*\u00020\u0005H\u0002R\u0011\u0010\t\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR*\u0010\u000b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00190\fj\b\u0012\u0004\u0012\u00020\u0019`\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Landroidx/hardware/FileDescriptorMonitor;", "", "executor", "Landroidx/graphics/utils/HandlerThreadExecutor;", "scheduleMillis", "", "manageExecutor", "", "(Landroidx/graphics/utils/HandlerThreadExecutor;JZ)V", "isMonitoring", "()Z", "mCleanupCompleteCallbacks", "Ljava/util/ArrayList;", "Lkotlin/Function0;", "", "Lkotlin/collections/ArrayList;", "mCleanupRunnable", "Ljava/lang/Runnable;", "mExecutor", "mIsManagingHandlerThread", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mIsMonitoring", "mProcFd", "Ljava/io/File;", "pendingFileDescriptors", "Landroidx/hardware/FileDescriptorMonitor$FdSignalPair;", "addCleanupCallback", Constants.METHOD_CALLBACK, "closePendingFileDescriptors", "initExecutorIfNecessary", "invokeCleanupCallbacks", "scheduleCleanupTask", "startMonitoring", "stopMonitoring", "cancelPending", "teardownExecutorIfNecessary", "signalTimeDiffMillis", "Companion", "FdSignalPair", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileDescriptorMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileDescriptorMonitor.kt\nandroidx/hardware/FileDescriptorMonitor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1011#2,2:188\n1#3:190\n*S KotlinDebug\n*F\n+ 1 FileDescriptorMonitor.kt\nandroidx/hardware/FileDescriptorMonitor\n*L\n53#1:188,2\n*E\n"})
/* loaded from: classes.dex */
public final class FileDescriptorMonitor {
    public static final Companion Companion = new Companion(null);
    public static final int MAX_FD;
    public static final long MONITOR_DELAY;
    public static final int SIGNAL_TIME_DELTA_MILLIS;
    public static final String TAG;
    private final ArrayList<Function0<Unit>> mCleanupCompleteCallbacks;
    private final Runnable mCleanupRunnable;
    private HandlerThreadExecutor mExecutor;
    private final AtomicBoolean mIsManagingHandlerThread;
    private final AtomicBoolean mIsMonitoring;
    private final File mProcFd;
    private final ArrayList<FdSignalPair> pendingFileDescriptors;
    private final long scheduleMillis;

    /* compiled from: FileDescriptorMonitor.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Landroidx/hardware/FileDescriptorMonitor$Companion;", "", "()V", "MAX_FD", "", "MONITOR_DELAY", "", "SIGNAL_TIME_DELTA_MILLIS", "TAG", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: FileDescriptorMonitor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Landroidx/hardware/FileDescriptorMonitor$FdSignalPair;", "", "fd", "", "signalTime", "", "(IJ)V", "getFd", "()I", "getSignalTime", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class FdSignalPair {
        private final int fd;
        private final long signalTime;

        public FdSignalPair(int i, long j) {
            this.fd = i;
            this.signalTime = j;
        }

        public static /* synthetic */ FdSignalPair copy$default(FdSignalPair fdSignalPair, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = fdSignalPair.fd;
            }
            if ((i2 & 2) != 0) {
                j = fdSignalPair.signalTime;
            }
            return fdSignalPair.copy(i, j);
        }

        public final int component1() {
            return this.fd;
        }

        public final long component2() {
            return this.signalTime;
        }

        public final FdSignalPair copy(int i, long j) {
            return new FdSignalPair(i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FdSignalPair)) {
                return false;
            }
            FdSignalPair fdSignalPair = (FdSignalPair) obj;
            if (this.fd == fdSignalPair.fd && this.signalTime == fdSignalPair.signalTime) {
                return true;
            }
            return false;
        }

        public final int getFd() {
            return this.fd;
        }

        public final long getSignalTime() {
            return this.signalTime;
        }

        public int hashCode() {
            return Long.hashCode(this.signalTime) + (Integer.hashCode(this.fd) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("FdSignalPair(fd=");
            sb.append(this.fd);
            sb.append(", signalTime=");
            return mu7.a(sb, this.signalTime, ')');
        }
    }

    public FileDescriptorMonitor() {
        this(null, 0, false, 7, null);
    }

    private final void closePendingFileDescriptors() {
        ArrayList<FdSignalPair> arrayList = this.pendingFileDescriptors;
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: androidx.hardware.FileDescriptorMonitor$closePendingFileDescriptors$$inlined$sortByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((FileDescriptorMonitor.FdSignalPair) t2).getSignalTime()), Long.valueOf(((FileDescriptorMonitor.FdSignalPair) t).getSignalTime()));
                }
            });
        }
        while (this.pendingFileDescriptors.size() > 100) {
            try {
                int fd = ((FdSignalPair) CollectionsKt.removeLast(this.pendingFileDescriptors)).getFd();
                SyncFenceBindings.Companion companion = SyncFenceBindings.Companion;
                if (signalTimeDiffMillis(companion.nGetSignalTime(fd)) > 3000) {
                    companion.nForceClose(fd);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private final void initExecutorIfNecessary() {
        if (this.mIsManagingHandlerThread.get() && !this.mExecutor.isRunning()) {
            this.mExecutor = new HandlerThreadExecutor("fdcleanup");
        }
    }

    private final void invokeCleanupCallbacks() {
        synchronized (this.mCleanupCompleteCallbacks) {
            Iterator<Function0<Unit>> it = this.mCleanupCompleteCallbacks.iterator();
            while (it.hasNext()) {
                it.next().invoke();
            }
            this.mCleanupCompleteCallbacks.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void mCleanupRunnable$lambda$2(FileDescriptorMonitor fileDescriptorMonitor) {
        Intrinsics.checkNotNullParameter(fileDescriptorMonitor, "this$0");
        File[] listFiles = fileDescriptorMonitor.mProcFd.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                try {
                    int parseInt = Integer.parseInt(file.getName());
                    long nGetSignalTime = SyncFenceBindings.Companion.nGetSignalTime(parseInt);
                    if (fileDescriptorMonitor.signalTimeDiffMillis(nGetSignalTime) > 3000) {
                        fileDescriptorMonitor.pendingFileDescriptors.add(new FdSignalPair(parseInt, nGetSignalTime));
                        if (fileDescriptorMonitor.pendingFileDescriptors.size() > 100) {
                            fileDescriptorMonitor.closePendingFileDescriptors();
                        }
                    }
                } catch (NumberFormatException unused) {
                    Log.w(TAG, "Unable to parse fd value from name " + file.getName());
                }
            }
        }
        if (fileDescriptorMonitor.mIsMonitoring.get()) {
            fileDescriptorMonitor.scheduleCleanupTask();
        } else {
            fileDescriptorMonitor.teardownExecutorIfNecessary();
        }
        fileDescriptorMonitor.invokeCleanupCallbacks();
    }

    private final void scheduleCleanupTask() {
        if (this.mExecutor.isRunning()) {
            this.mExecutor.postDelayed(this.mCleanupRunnable, this.scheduleMillis);
        }
    }

    private final long signalTimeDiffMillis(long j) {
        boolean z;
        long nanoTime = System.nanoTime();
        if (j == -1 || j == Long.MAX_VALUE) {
            z = false;
        } else {
            z = true;
        }
        if (!z || nanoTime <= j) {
            return -1;
        }
        return TimeUnit.NANOSECONDS.toMillis(nanoTime - j);
    }

    public static /* synthetic */ void stopMonitoring$default(FileDescriptorMonitor fileDescriptorMonitor, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        fileDescriptorMonitor.stopMonitoring(z);
    }

    private final void teardownExecutorIfNecessary() {
        if (this.mIsManagingHandlerThread.get() && this.mExecutor.isRunning()) {
            this.mExecutor.quit();
        }
    }

    public final void addCleanupCallback(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, Constants.METHOD_CALLBACK);
        synchronized (this.mCleanupCompleteCallbacks) {
            this.mCleanupCompleteCallbacks.add(function0);
        }
    }

    public final boolean isMonitoring() {
        return this.mIsMonitoring.get();
    }

    public final void startMonitoring() {
        if (!this.mIsMonitoring.get()) {
            initExecutorIfNecessary();
            scheduleCleanupTask();
            this.mIsMonitoring.set(true);
        }
    }

    public final void stopMonitoring(boolean z) {
        if (this.mIsMonitoring.get()) {
            if (z) {
                this.mExecutor.removeCallbacks(this.mCleanupRunnable);
                teardownExecutorIfNecessary();
            }
            this.mIsMonitoring.set(false);
        }
    }

    public FileDescriptorMonitor(HandlerThreadExecutor handlerThreadExecutor, long j, boolean z) {
        this.scheduleMillis = j;
        this.mIsMonitoring = new AtomicBoolean(false);
        this.mProcFd = new File("/proc/self/fd/");
        this.mCleanupCompleteCallbacks = new ArrayList<>();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.mIsManagingHandlerThread = atomicBoolean;
        this.pendingFileDescriptors = new ArrayList<>();
        this.mExecutor = handlerThreadExecutor == null ? new HandlerThreadExecutor("fdcleanup") : handlerThreadExecutor;
        atomicBoolean.set(z);
        this.mCleanupRunnable = new lu7(this, 0);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FileDescriptorMonitor(androidx.graphics.utils.HandlerThreadExecutor r1, long r2, boolean r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
        /*
            r0 = this;
            r6 = r5 & 1
            if (r6 == 0) goto L_0x0005
            r1 = 0
        L_0x0005:
            r6 = r5 & 2
            if (r6 == 0) goto L_0x000b
            r2 = 1000(0x3e8, double:4.94E-321)
        L_0x000b:
            r5 = r5 & 4
            if (r5 == 0) goto L_0x0014
            if (r1 == 0) goto L_0x0013
            r4 = 1
            goto L_0x0014
        L_0x0013:
            r4 = 0
        L_0x0014:
            r0.<init>(r1, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.hardware.FileDescriptorMonitor.<init>(androidx.graphics.utils.HandlerThreadExecutor, long, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
