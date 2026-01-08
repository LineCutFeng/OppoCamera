package androidx.graphics.surface;

import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.HardwareBuffer;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import androidx.graphics.surface.JniBindings;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceV19;
import com.meicam.sdk.NvsCaptureSceneInfo;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SurfaceControlWrapper.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0013R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Landroidx/graphics/surface/SurfaceControlWrapper;", "", "surfaceControl", "debugName", "", "(Landroidx/graphics/surface/SurfaceControlWrapper;Ljava/lang/String;)V", "surface", "Landroid/view/Surface;", "(Landroid/view/Surface;Ljava/lang/String;)V", "mNativeSurfaceControl", "", "getMNativeSurfaceControl$graphics_core_release", "()J", "setMNativeSurfaceControl$graphics_core_release", "(J)V", "equals", "", "other", "finalize", "", "hashCode", "", "isValid", "release", "Builder", "Transaction", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SurfaceControlWrapper {
    private long mNativeSurfaceControl;

    /* compiled from: SurfaceControlWrapper.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eJ\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u0016\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017J$\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0007J\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u001a\u0010 \u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\"H\u0007J\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010%J\u0016\u0010&\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u001fJ\u000e\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0004J&\u0010*\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u001fJ6\u0010.\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u00103\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u001fJ\u0016\u00105\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00106\u001a\u000207J \u00108\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u00172\u0006\u0010:\u001a\u00020\u0017H\u0007J \u0010;\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\u0017H\u0007J\u0016\u0010>\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010?\u001a\u000207R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Landroidx/graphics/surface/SurfaceControlWrapper$Transaction;", "", "()V", "mNativeSurfaceTransaction", "", "addTransactionCommittedListener", "executor", "Ljava/util/concurrent/Executor;", "listener", "Landroidx/graphics/surface/SurfaceControlCompat$TransactionCommittedListener;", "addTransactionCompletedListener", "Landroidx/graphics/surface/SurfaceControlCompat$TransactionCompletedListener;", "addTransactionCompletedListener$graphics_core_release", "close", "", "commit", "finalize", "reparent", "surfaceControl", "Landroidx/graphics/surface/SurfaceControlWrapper;", "newParent", "setAlpha", "alpha", "", "setBuffer", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "syncFence", "Landroidx/hardware/SyncFenceV19;", "setBufferTransform", "transformation", "", "setCrop", NvsCaptureSceneInfo.CAPTURESCENE_INFO_IMAGE_FILLMODE_CROP, "Landroid/graphics/Rect;", "setDamageRegion", "region", "Landroid/graphics/Region;", "setDataSpace", "dataSpace", "setDesiredPresentTime", "desiredPresentTimeNano", "setFrameRate", "frameRate", "compatibility", "changeFrameRateStrategy", "setGeometry", "width", "height", "dstWidth", "dstHeight", "setLayer", "zOrder", "setOpaque", "isOpaque", "", "setPosition", "x", "y", "setScale", "scaleX", "scaleY", "setVisibility", "visibility", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Transaction {
        private long mNativeSurfaceTransaction;

        public Transaction() {
            long nTransactionCreate = JniBindings.Companion.nTransactionCreate();
            this.mNativeSurfaceTransaction = nTransactionCreate;
            if (nTransactionCreate == 0) {
                throw new IllegalArgumentException();
            }
        }

        public static /* synthetic */ Transaction setBuffer$default(Transaction transaction, SurfaceControlWrapper surfaceControlWrapper, HardwareBuffer hardwareBuffer, SyncFenceV19 syncFenceV19, int i, Object obj) {
            if ((i & 4) != 0) {
                syncFenceV19 = new SyncFenceV19(-1);
            }
            return transaction.setBuffer(surfaceControlWrapper, hardwareBuffer, syncFenceV19);
        }

        @RequiresApi(31)
        public final Transaction addTransactionCommittedListener(Executor executor, SurfaceControlCompat.TransactionCommittedListener transactionCommittedListener) {
            Intrinsics.checkNotNullParameter(transactionCommittedListener, "listener");
            if (executor != null) {
                transactionCommittedListener = new SurfaceControlWrapper$Transaction$addTransactionCommittedListener$1(executor, transactionCommittedListener);
            }
            JniBindings.Companion.nTransactionSetOnCommit(this.mNativeSurfaceTransaction, transactionCommittedListener);
            return this;
        }

        public final Transaction addTransactionCompletedListener$graphics_core_release(SurfaceControlCompat.TransactionCompletedListener transactionCompletedListener) {
            Intrinsics.checkNotNullParameter(transactionCompletedListener, "listener");
            JniBindings.Companion.nTransactionSetOnComplete(this.mNativeSurfaceTransaction, transactionCompletedListener);
            return this;
        }

        public final void close() {
            long j = this.mNativeSurfaceTransaction;
            if (j != 0) {
                JniBindings.Companion.nTransactionDelete(j);
                this.mNativeSurfaceTransaction = 0;
            }
        }

        public final void commit() {
            JniBindings.Companion.nTransactionApply(this.mNativeSurfaceTransaction);
        }

        public final void finalize() {
            close();
        }

        public final Transaction reparent(SurfaceControlWrapper surfaceControlWrapper, SurfaceControlWrapper surfaceControlWrapper2) {
            long j;
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion companion = JniBindings.Companion;
            long j2 = this.mNativeSurfaceTransaction;
            long mNativeSurfaceControl$graphics_core_release = surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release();
            if (surfaceControlWrapper2 != null) {
                j = surfaceControlWrapper2.getMNativeSurfaceControl$graphics_core_release();
            } else {
                j = 0;
            }
            companion.nTransactionReparent(j2, mNativeSurfaceControl$graphics_core_release, j);
            return this;
        }

        public final Transaction setAlpha(SurfaceControlWrapper surfaceControlWrapper, float f) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            if (f < 0.0f || f > 1.0f) {
                throw new IllegalArgumentException("Alpha value must be between 0.0 and 1.0.");
            }
            JniBindings.Companion.nSetBufferAlpha(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), f);
            return this;
        }

        @JvmOverloads
        public final Transaction setBuffer(SurfaceControlWrapper surfaceControlWrapper, HardwareBuffer hardwareBuffer) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            return setBuffer$default(this, surfaceControlWrapper, hardwareBuffer, null, 4, null);
        }

        @RequiresApi(31)
        public final Transaction setBufferTransform(SurfaceControlWrapper surfaceControlWrapper, int i) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion.nSetBufferTransform(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), i);
            return this;
        }

        @RequiresApi(31)
        public final Transaction setCrop(SurfaceControlWrapper surfaceControlWrapper, Rect rect) {
            boolean z;
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            if (rect == null || (rect.width() >= 0 && rect.height() >= 0)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (rect == null) {
                    JniBindings.Companion.nSetCrop(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), 0, 0, 0, 0);
                } else {
                    JniBindings.Companion.nSetCrop(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), rect.left, rect.top, rect.right, rect.bottom);
                }
                return this;
            }
            throw new IllegalArgumentException("width and height must be non-negative");
        }

        public final Transaction setDamageRegion(SurfaceControlWrapper surfaceControlWrapper, Region region) {
            Rect rect;
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion companion = JniBindings.Companion;
            long j = this.mNativeSurfaceTransaction;
            long mNativeSurfaceControl$graphics_core_release = surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release();
            if (region != null) {
                rect = region.getBounds();
            } else {
                rect = null;
            }
            companion.nSetDamageRegion(j, mNativeSurfaceControl$graphics_core_release, rect);
            return this;
        }

        public final Transaction setDataSpace(SurfaceControlWrapper surfaceControlWrapper, int i) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion.nSetDataSpace(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), i);
            return this;
        }

        public final Transaction setDesiredPresentTime(long j) {
            JniBindings.Companion.nSetDesiredPresentTime(this.mNativeSurfaceTransaction, j);
            return this;
        }

        public final Transaction setFrameRate(SurfaceControlWrapper surfaceControlWrapper, float f, int i, int i2) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion.nSetFrameRate(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), f, i, i2);
            return this;
        }

        public final Transaction setGeometry(SurfaceControlWrapper surfaceControlWrapper, int i, int i2, int i3, int i4, int i5) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion.nSetGeometry(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), i, i2, i3, i4, i5);
            return this;
        }

        public final Transaction setLayer(SurfaceControlWrapper surfaceControlWrapper, int i) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion.nSetZOrder(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), i);
            return this;
        }

        public final Transaction setOpaque(SurfaceControlWrapper surfaceControlWrapper, boolean z) {
            byte b;
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion companion = JniBindings.Companion;
            long j = this.mNativeSurfaceTransaction;
            long mNativeSurfaceControl$graphics_core_release = surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release();
            if (z) {
                b = 2;
            } else {
                b = 0;
            }
            companion.nSetBufferTransparency(j, mNativeSurfaceControl$graphics_core_release, b);
            return this;
        }

        @RequiresApi(31)
        public final Transaction setPosition(SurfaceControlWrapper surfaceControlWrapper, float f, float f2) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion.nSetPosition(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), f, f2);
            return this;
        }

        @RequiresApi(31)
        public final Transaction setScale(SurfaceControlWrapper surfaceControlWrapper, float f, float f2) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion.nSetScale(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), f, f2);
            return this;
        }

        public final Transaction setVisibility(SurfaceControlWrapper surfaceControlWrapper, boolean z) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            JniBindings.Companion.nSetVisibility(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), z ? (byte) 1 : 0);
            return this;
        }

        @JvmOverloads
        public final Transaction setBuffer(SurfaceControlWrapper surfaceControlWrapper, HardwareBuffer hardwareBuffer, SyncFenceV19 syncFenceV19) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
            Intrinsics.checkNotNullParameter(syncFenceV19, "syncFence");
            JniBindings.Companion.nSetBuffer(this.mNativeSurfaceTransaction, surfaceControlWrapper.getMNativeSurfaceControl$graphics_core_release(), hardwareBuffer, syncFenceV19);
            return this;
        }
    }

    public SurfaceControlWrapper(SurfaceControlWrapper surfaceControlWrapper, String str) {
        Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControl");
        Intrinsics.checkNotNullParameter(str, "debugName");
        long nCreate = JniBindings.Companion.nCreate(surfaceControlWrapper.mNativeSurfaceControl, str);
        this.mNativeSurfaceControl = nCreate;
        if (nCreate == 0) {
            throw new IllegalArgumentException();
        }
    }

    public boolean equals(Object obj) {
        boolean z;
        Class<?> cls;
        if (Intrinsics.areEqual(obj, this)) {
            return true;
        }
        if (obj == null) {
            z = true;
        } else {
            z = false;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (z || (!Intrinsics.areEqual(cls, SurfaceControlWrapper.class))) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.graphics.surface.SurfaceControlWrapper");
        if (((SurfaceControlWrapper) obj).mNativeSurfaceControl == this.mNativeSurfaceControl) {
            return true;
        }
        return false;
    }

    public final void finalize() {
        release();
    }

    public final long getMNativeSurfaceControl$graphics_core_release() {
        return this.mNativeSurfaceControl;
    }

    public int hashCode() {
        return Long.hashCode(this.mNativeSurfaceControl);
    }

    public final boolean isValid() {
        if (this.mNativeSurfaceControl != 0) {
            return true;
        }
        return false;
    }

    public final void release() {
        long j = this.mNativeSurfaceControl;
        if (j != 0) {
            JniBindings.Companion.nRelease(j);
            this.mNativeSurfaceControl = 0;
        }
    }

    public final void setMNativeSurfaceControl$graphics_core_release(long j) {
        this.mNativeSurfaceControl = j;
    }

    /* compiled from: SurfaceControlWrapper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/graphics/surface/SurfaceControlWrapper$Builder;", "", "()V", "mDebugName", "", "mSurface", "Landroid/view/Surface;", "mSurfaceControl", "Landroidx/graphics/surface/SurfaceControlWrapper;", "build", "setDebugName", "debugName", "setParent", "surface", "surfaceControlWrapper", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Builder {
        private String mDebugName;
        private Surface mSurface;
        private SurfaceControlWrapper mSurfaceControl;

        public final SurfaceControlWrapper build() {
            Surface surface = this.mSurface;
            SurfaceControlWrapper surfaceControlWrapper = this.mSurfaceControl;
            String str = null;
            if (surface != null) {
                String str2 = this.mDebugName;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDebugName");
                } else {
                    str = str2;
                }
                return new SurfaceControlWrapper(surface, str);
            } else if (surfaceControlWrapper != null) {
                String str3 = this.mDebugName;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDebugName");
                } else {
                    str = str3;
                }
                return new SurfaceControlWrapper(surfaceControlWrapper, str);
            } else {
                throw new IllegalStateException("");
            }
        }

        public final Builder setDebugName(String str) {
            Intrinsics.checkNotNullParameter(str, "debugName");
            this.mDebugName = str;
            return this;
        }

        public final Builder setParent(Surface surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            this.mSurface = surface;
            this.mSurfaceControl = null;
            return this;
        }

        public final Builder setParent(SurfaceControlWrapper surfaceControlWrapper) {
            Intrinsics.checkNotNullParameter(surfaceControlWrapper, "surfaceControlWrapper");
            this.mSurface = null;
            this.mSurfaceControl = surfaceControlWrapper;
            return this;
        }
    }

    public SurfaceControlWrapper(Surface surface, String str) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(str, "debugName");
        long nCreateFromSurface = JniBindings.Companion.nCreateFromSurface(surface, str);
        this.mNativeSurfaceControl = nCreateFromSurface;
        if (nCreateFromSurface == 0) {
            throw new IllegalArgumentException();
        }
    }
}
