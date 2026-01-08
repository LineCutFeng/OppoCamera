package androidx.hardware;

import android.hardware.HardwareBuffer;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import androidx.hardware.BufferPool.BufferProvider;
import com.oplus.aiunit.vision.lg2;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BufferPool.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 +*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0003*+,B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u001aJ\u0015\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001f\u001a\u00028\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000!H\bø\u0001\u0000¢\u0006\u0002\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)R\u0011\u0010\u0007\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u000e\u0010\r\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R*\u0010\u0014\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u0015j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0016`\u0017X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\t\u0002\u0007\n\u0005\b20\u0001¨\u0006-"}, d2 = {"Landroidx/hardware/BufferPool;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/hardware/BufferPool$BufferProvider;", "", "maxPoolSize", "", "(I)V", "allocationCount", "getAllocationCount", "()I", "isClosed", "", "()Z", "mBuffersAvailable", "mCondition", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "mIsClosed", "mLock", "Ljava/util/concurrent/locks/ReentrantLock;", "mPool", "Ljava/util/ArrayList;", "Landroidx/hardware/BufferPool$Entry;", "Lkotlin/collections/ArrayList;", "getMaxPoolSize", "add", "", Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "(Landroidx/hardware/BufferPool$BufferProvider;)V", "close", "insert", "obtain", "factory", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Landroidx/hardware/BufferPool$BufferProvider;", "obtainFromPool", "()Landroidx/hardware/BufferPool$BufferProvider;", "release", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "fence", "Landroidx/hardware/SyncFenceCompat;", "BufferProvider", "Companion", "Entry", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RequiresApi(26)
@SourceDebugExtension({"SMAP\nBufferPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferPool.kt\nandroidx/hardware/BufferPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n1#2:232\n*E\n"})
/* loaded from: classes.dex */
public final class BufferPool<T extends BufferProvider> {
    private static final String TAG;
    private int mBuffersAvailable;
    private final Condition mCondition;
    private boolean mIsClosed;
    private final ReentrantLock mLock;
    private final ArrayList<Entry<T>> mPool = new ArrayList<>();
    private final int maxPoolSize;
    public static final Companion Companion = new Companion(null);
    private static final Function1<Entry<?>, Boolean> signaledFence = BufferPool$Companion$signaledFence$1.INSTANCE;
    private static final Function1<Entry<?>, Boolean> isAvailable = BufferPool$Companion$isAvailable$1.INSTANCE;

    /* compiled from: BufferPool.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/hardware/BufferPool$BufferProvider;", "", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "getHardwareBuffer", "()Landroid/hardware/HardwareBuffer;", "release", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface BufferProvider {
        HardwareBuffer getHardwareBuffer();

        void release();
    }

    /* compiled from: BufferPool.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JS\u0010\n\u001a\u0004\u0018\u0001H\u000b\"\u0004\b\u0001\u0010\u000b*\u0012\u0012\u0004\u0012\u0002H\u000b0\fj\b\u0012\u0004\u0012\u0002H\u000b`\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u00020\b0\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/hardware/BufferPool$Companion;", "", "()V", "TAG", "", "isAvailable", "Lkotlin/Function1;", "Landroidx/hardware/BufferPool$Entry;", "", "signaledFence", "findEntryWith", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "primaryCondition", "secondaryCondition", "findEntryWith$graphics_core_release", "(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> T findEntryWith$graphics_core_release(ArrayList<T> arrayList, Function1<? super T, Boolean> function1, Function1<? super T, Boolean> function12) {
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            Intrinsics.checkNotNullParameter(function1, "primaryCondition");
            Intrinsics.checkNotNullParameter(function12, "secondaryCondition");
            Iterator<T> it = arrayList.iterator();
            T t = null;
            while (it.hasNext()) {
                T next = it.next();
                if (function1.invoke(next).booleanValue()) {
                    if (t == null) {
                        t = next;
                    }
                    if (function12.invoke(next).booleanValue()) {
                        return next;
                    }
                }
            }
            return t;
        }

        private Companion() {
        }
    }

    public BufferPool(int i) {
        this.maxPoolSize = i;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mLock = reentrantLock;
        this.mCondition = reentrantLock.newCondition();
        if (i <= 0) {
            throw new IllegalArgumentException("Pool size must be at least 1");
        }
    }

    public final void insert(T t) {
        boolean z;
        if (this.maxPoolSize == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.mBuffersAvailable++;
        }
        this.mPool.add(new Entry<>(t, null, z, 2, null));
    }

    public final T obtainFromPool() {
        boolean z;
        if (!this.mIsClosed) {
            if (this.maxPoolSize == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Entry entry = (Entry) CollectionsKt.firstOrNull((List<? extends Object>) this.mPool);
                if (entry != null) {
                    entry.setAvailable(true);
                } else {
                    entry = null;
                }
                if (entry != null) {
                    return (T) entry.getBufferProvider();
                }
                return null;
            }
            while (this.mBuffersAvailable == 0 && this.mPool.size() >= this.maxPoolSize) {
                Log.w(TAG, "Waiting for buffer to become available, current allocation count: " + this.mPool.size());
                this.mCondition.await();
            }
            Entry entry2 = (Entry) Companion.findEntryWith$graphics_core_release(this.mPool, isAvailable, signaledFence);
            if (entry2 != null) {
                this.mBuffersAvailable--;
                entry2.setAvailable(false);
                SyncFenceCompat releaseFence = entry2.getReleaseFence();
                if (releaseFence != null) {
                    releaseFence.awaitForever();
                    releaseFence.close();
                }
                entry2.getBufferProvider();
            } else {
                entry2 = null;
            }
            if (entry2 != null) {
                return (T) entry2.getBufferProvider();
            }
            return null;
        }
        throw new IllegalStateException("Attempt to obtain frame buffer from FrameBufferPool that has already been closed");
    }

    public static /* synthetic */ void release$default(BufferPool bufferPool, HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat, int i, Object obj) {
        if ((i & 2) != 0) {
            syncFenceCompat = null;
        }
        bufferPool.release(hardwareBuffer, syncFenceCompat);
    }

    public final void add(T t) {
        Intrinsics.checkNotNullParameter(t, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        this.mPool.add(new Entry<>(t, null, false, 6, null));
    }

    public final void close() {
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        try {
            if (!this.mIsClosed) {
                Iterator<Entry<T>> it = this.mPool.iterator();
                while (it.hasNext()) {
                    Entry<T> next = it.next();
                    if (next.isAvailable()) {
                        SyncFenceCompat releaseFence = next.getReleaseFence();
                        if (releaseFence != null) {
                            releaseFence.awaitForever();
                            releaseFence.close();
                        }
                        next.getBufferProvider().release();
                    }
                }
                if (this.mBuffersAvailable == this.mPool.size()) {
                    this.mPool.clear();
                }
                this.mIsClosed = true;
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int getAllocationCount() {
        return this.mPool.size();
    }

    public final int getMaxPoolSize() {
        return this.maxPoolSize;
    }

    public final boolean isClosed() {
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        try {
            return this.mIsClosed;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final T obtain(Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(function0, "factory");
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        try {
            T t = (T) obtainFromPool();
            if (t == null) {
                Object invoke = function0.invoke();
                insert((BufferProvider) invoke);
                t = (T) ((BufferProvider) invoke);
            }
            InlineMarker.finallyStart(2);
            reentrantLock.unlock();
            InlineMarker.finallyEnd(2);
            return t;
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            reentrantLock.unlock();
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }

    public final void release(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        ReentrantLock reentrantLock = this.mLock;
        reentrantLock.lock();
        try {
            Iterator<T> it = this.mPool.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((Entry) obj).getHardwareBuffer() == hardwareBuffer) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            Entry entry = (Entry) obj;
            if (entry != null) {
                if (!entry.isAvailable()) {
                    if (!entry.getHardwareBuffer().isClosed()) {
                        entry.setReleaseFence(syncFenceCompat);
                        entry.setAvailable(true);
                        this.mBuffersAvailable++;
                    } else {
                        this.mPool.remove(entry);
                    }
                }
                if (!this.mIsClosed) {
                    this.mCondition.signal();
                } else {
                    hardwareBuffer.close();
                    if (this.mBuffersAvailable == this.mPool.size()) {
                        this.mPool.clear();
                    }
                }
            } else if (!hardwareBuffer.isClosed()) {
                throw new IllegalArgumentException("No entry associated with this framebuffer instance. Was this frame buffer created from a different FrameBufferPool?");
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* compiled from: BufferPool.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0003B#\u0012\u0006\u0010\u0004\u001a\u00028\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010\u0018\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J4\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0004\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Landroidx/hardware/BufferPool$Entry;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/hardware/BufferPool$BufferProvider;", "", "bufferProvider", "releaseFence", "Landroidx/hardware/SyncFenceCompat;", "isAvailable", "", "(Landroidx/hardware/BufferPool$BufferProvider;Landroidx/hardware/SyncFenceCompat;Z)V", "getBufferProvider", "()Landroidx/hardware/BufferPool$BufferProvider;", "Landroidx/hardware/BufferPool$BufferProvider;", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "getHardwareBuffer", "()Landroid/hardware/HardwareBuffer;", "()Z", "setAvailable", "(Z)V", "getReleaseFence", "()Landroidx/hardware/SyncFenceCompat;", "setReleaseFence", "(Landroidx/hardware/SyncFenceCompat;)V", "component1", "component2", "component3", "copy", "(Landroidx/hardware/BufferPool$BufferProvider;Landroidx/hardware/SyncFenceCompat;Z)Landroidx/hardware/BufferPool$Entry;", "equals", "other", "hashCode", "", "toString", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Entry<T extends BufferProvider> {
        private final T bufferProvider;
        private boolean isAvailable;
        private SyncFenceCompat releaseFence;

        public Entry(T t, SyncFenceCompat syncFenceCompat, boolean z) {
            Intrinsics.checkNotNullParameter(t, "bufferProvider");
            this.bufferProvider = t;
            this.releaseFence = syncFenceCompat;
            this.isAvailable = z;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.hardware.BufferPool$Entry */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Entry copy$default(Entry entry, BufferProvider bufferProvider, SyncFenceCompat syncFenceCompat, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                bufferProvider = entry.bufferProvider;
            }
            if ((i & 2) != 0) {
                syncFenceCompat = entry.releaseFence;
            }
            if ((i & 4) != 0) {
                z = entry.isAvailable;
            }
            return entry.copy(bufferProvider, syncFenceCompat, z);
        }

        public final T component1() {
            return this.bufferProvider;
        }

        public final SyncFenceCompat component2() {
            return this.releaseFence;
        }

        public final boolean component3() {
            return this.isAvailable;
        }

        public final Entry<T> copy(T t, SyncFenceCompat syncFenceCompat, boolean z) {
            Intrinsics.checkNotNullParameter(t, "bufferProvider");
            return new Entry<>(t, syncFenceCompat, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            if (Intrinsics.areEqual(this.bufferProvider, entry.bufferProvider) && Intrinsics.areEqual(this.releaseFence, entry.releaseFence) && this.isAvailable == entry.isAvailable) {
                return true;
            }
            return false;
        }

        public final T getBufferProvider() {
            return this.bufferProvider;
        }

        public final HardwareBuffer getHardwareBuffer() {
            return this.bufferProvider.getHardwareBuffer();
        }

        public final SyncFenceCompat getReleaseFence() {
            return this.releaseFence;
        }

        public int hashCode() {
            int i;
            int hashCode = this.bufferProvider.hashCode() * 31;
            SyncFenceCompat syncFenceCompat = this.releaseFence;
            if (syncFenceCompat == null) {
                i = 0;
            } else {
                i = syncFenceCompat.hashCode();
            }
            int i2 = (hashCode + i) * 31;
            boolean z = this.isAvailable;
            if (z) {
                z = true;
            }
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            int i5 = z ? 1 : 0;
            return i2 + i3;
        }

        public final boolean isAvailable() {
            return this.isAvailable;
        }

        public final void setAvailable(boolean z) {
            this.isAvailable = z;
        }

        public final void setReleaseFence(SyncFenceCompat syncFenceCompat) {
            this.releaseFence = syncFenceCompat;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Entry(bufferProvider=");
            sb.append(this.bufferProvider);
            sb.append(", releaseFence=");
            sb.append(this.releaseFence);
            sb.append(", isAvailable=");
            return lg2.c(sb, this.isAvailable, ')');
        }

        public /* synthetic */ Entry(BufferProvider bufferProvider, SyncFenceCompat syncFenceCompat, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bufferProvider, (i & 2) != 0 ? null : syncFenceCompat, (i & 4) != 0 ? true : z);
        }
    }
}
