package androidx.graphics.surface;

import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.HardwareBuffer;
import android.hardware.SyncFence;
import android.os.Build;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import androidx.annotation.RequiresApi;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.graphics.surface.SurfaceControlImpl;
import androidx.hardware.SyncFenceCompat;
import androidx.hardware.SyncFenceImpl;
import androidx.hardware.SyncFenceV33;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.meicam.sdk.NvsCaptureSceneInfo;
import com.oplus.aiunit.vision.hkl;
import com.oplus.aiunit.vision.ikl;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SurfaceControlV33.kt */
@RequiresApi(33)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0003\u000b\f\rB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Landroidx/graphics/surface/SurfaceControlV33;", "Landroidx/graphics/surface/SurfaceControlImpl;", "surfaceControl", "Landroid/view/SurfaceControl;", "(Landroid/view/SurfaceControl;)V", "getSurfaceControl$graphics_core_release", "()Landroid/view/SurfaceControl;", "isValid", "", "release", "", "Builder", "Companion", "Transaction", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SurfaceControlV33 implements SurfaceControlImpl {
    private static final Companion Companion = new Companion(null);
    private final SurfaceControl surfaceControl;

    /* compiled from: SurfaceControlV33.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\n\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/graphics/surface/SurfaceControlV33$Builder;", "Landroidx/graphics/surface/SurfaceControlImpl$Builder;", "()V", "builder", "Landroid/view/SurfaceControl$Builder;", "build", "Landroidx/graphics/surface/SurfaceControlImpl;", "setName", "name", "", "setParent", "surfaceView", "Landroid/view/SurfaceView;", "surfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Builder implements SurfaceControlImpl.Builder {
        private final SurfaceControl.Builder builder = new SurfaceControl.Builder();

        @Override // androidx.graphics.surface.SurfaceControlImpl.Builder
        public SurfaceControlImpl build() {
            SurfaceControl build = this.builder.build();
            Intrinsics.checkNotNullExpressionValue(build, "builder.build()");
            return new SurfaceControlV33(build);
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Builder
        public SurfaceControlImpl.Builder setParent(SurfaceView surfaceView) {
            Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
            this.builder.setParent(surfaceView.getSurfaceControl());
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Builder
        public Builder setName(String str) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.builder.setName(str);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Builder
        public SurfaceControlImpl.Builder setParent(SurfaceControlCompat surfaceControlCompat) {
            Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
            this.builder.setParent(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlCompat.getScImpl$graphics_core_release()));
            return this;
        }
    }

    /* compiled from: SurfaceControlV33.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"Landroidx/graphics/surface/SurfaceControlV33$Companion;", "", "()V", "asFrameworkSurfaceControl", "Landroid/view/SurfaceControl;", "Landroidx/graphics/surface/SurfaceControlImpl;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SurfaceControl asFrameworkSurfaceControl(SurfaceControlImpl surfaceControlImpl) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "<this>");
            if (surfaceControlImpl instanceof SurfaceControlV33) {
                return ((SurfaceControlV33) surfaceControlImpl).getSurfaceControl$graphics_core_release();
            }
            throw new IllegalArgumentException("Parent implementation is not for Android T");
        }

        private Companion() {
        }
    }

    /* compiled from: SurfaceControlV33.kt */
    @Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0016J\u0018\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J:\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001fH\u0016J\u001a\u0010!\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\"\u001a\u00020#H\u0016J\u001a\u0010$\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010'\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0018\u0010*\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010+\u001a\u00020#H\u0016J \u0010,\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u0018H\u0017J(\u0010/\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020#2\u0006\u00102\u001a\u00020#H\u0016J\u0018\u00103\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u00104\u001a\u00020#H\u0016J\u0018\u00105\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u00106\u001a\u000207H\u0016J \u00108\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u00109\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u0018H\u0016J \u0010;\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0018H\u0016J\u0018\u0010>\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010?\u001a\u000207H\u0016J\f\u0010@\u001a\u00020A*\u00020\u001dH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Landroidx/graphics/surface/SurfaceControlV33$Transaction;", "Landroidx/graphics/surface/SurfaceControlImpl$Transaction;", "()V", "mTransaction", "Landroid/view/SurfaceControl$Transaction;", "addTransactionCommittedListener", "executor", "Ljava/util/concurrent/Executor;", "listener", "Landroidx/graphics/surface/SurfaceControlCompat$TransactionCommittedListener;", "clearFrameRate", "scImpl", "Landroidx/graphics/surface/SurfaceControlImpl;", "close", "", "commit", "commitTransactionOnDraw", "attachedSurfaceControl", "Landroid/view/AttachedSurfaceControl;", "reparent", "surfaceControl", "newParent", "setAlpha", "alpha", "", "setBuffer", Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "Landroid/hardware/HardwareBuffer;", "fence", "Landroidx/hardware/SyncFenceImpl;", "releaseCallback", "Lkotlin/Function1;", "Landroidx/hardware/SyncFenceCompat;", "setBufferTransform", "transformation", "", "setCrop", NvsCaptureSceneInfo.CAPTURESCENE_INFO_IMAGE_FILLMODE_CROP, "Landroid/graphics/Rect;", "setDamageRegion", "region", "Landroid/graphics/Region;", "setDataSpace", "dataSpace", "setExtendedRangeBrightness", "currentBufferRatio", "desiredRatio", "setFrameRate", "frameRate", "compatibility", "changeFrameRateStrategy", "setLayer", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "setOpaque", "isOpaque", "", "setPosition", "x", "y", "setScale", "scaleX", "scaleY", "setVisibility", "visible", "asSyncFence", "Landroid/hardware/SyncFence;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Transaction implements SurfaceControlImpl.Transaction {
        private final SurfaceControl.Transaction mTransaction = new SurfaceControl.Transaction();

        /* access modifiers changed from: private */
        public static final void addTransactionCommittedListener$lambda$1(SurfaceControlCompat.TransactionCommittedListener transactionCommittedListener) {
            Intrinsics.checkNotNullParameter(transactionCommittedListener, "$listener");
            transactionCommittedListener.onTransactionCommitted();
        }

        private final SyncFence asSyncFence(SyncFenceImpl syncFenceImpl) {
            if (syncFenceImpl instanceof SyncFenceV33) {
                return ((SyncFenceV33) syncFenceImpl).getMSyncFence$graphics_core_release();
            }
            throw new IllegalArgumentException("Expected SyncFenceCompat implementation for API level 33");
        }

        /* access modifiers changed from: private */
        public static final void setBuffer$lambda$0(Function1 function1, SyncFence syncFence) {
            if (function1 != null) {
                Intrinsics.checkNotNullExpressionValue(syncFence, "syncFence");
                function1.invoke(new SyncFenceCompat(syncFence));
            }
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction addTransactionCommittedListener(Executor executor, SurfaceControlCompat.TransactionCommittedListener transactionCommittedListener) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(transactionCommittedListener, "listener");
            this.mTransaction.addTransactionCommittedListener(executor, new hkl(transactionCommittedListener));
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction clearFrameRate(SurfaceControlImpl surfaceControlImpl) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "scImpl");
            if (Build.VERSION.SDK_INT >= 34) {
                SurfaceControlVerificationHelperV34.INSTANCE.clearFrameRate(this.mTransaction, SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl));
            }
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction, java.lang.AutoCloseable
        public void close() {
            this.mTransaction.close();
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public void commit() {
            this.mTransaction.apply();
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public void commitTransactionOnDraw(AttachedSurfaceControl attachedSurfaceControl) {
            Intrinsics.checkNotNullParameter(attachedSurfaceControl, "attachedSurfaceControl");
            attachedSurfaceControl.applyTransactionOnDraw(this.mTransaction);
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction setAlpha(SurfaceControlImpl surfaceControlImpl, float f) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.setAlpha(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), f);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction setBufferTransform(SurfaceControlImpl surfaceControlImpl, @SurfaceControlCompat.Companion.BufferTransform int i) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.setBufferTransform(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), i);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction setCrop(SurfaceControlImpl surfaceControlImpl, Rect rect) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.setCrop(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), rect);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction setDamageRegion(SurfaceControlImpl surfaceControlImpl, Region region) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.setDamageRegion(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), region);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction setDataSpace(SurfaceControlImpl surfaceControlImpl, int i) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            SurfaceControlTransactionVerificationHelperV33.INSTANCE.setDataSpace(this.mTransaction, SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), i);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        @RequiresApi(34)
        public SurfaceControlImpl.Transaction setExtendedRangeBrightness(SurfaceControlImpl surfaceControlImpl, float f, float f2) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            if (Build.VERSION.SDK_INT >= 34) {
                SurfaceControlTransactionVerificationHelperV34.INSTANCE.setExtendedRangeBrightness(this.mTransaction, SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), f, f2);
                return this;
            }
            throw new UnsupportedOperationException("Configuring the extended range brightness is only available on Android U+");
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction setLayer(SurfaceControlImpl surfaceControlImpl, int i) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.setLayer(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), i);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction setOpaque(SurfaceControlImpl surfaceControlImpl, boolean z) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.setOpaque(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), z);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction setPosition(SurfaceControlImpl surfaceControlImpl, float f, float f2) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.setPosition(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), f, f2);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction setScale(SurfaceControlImpl surfaceControlImpl, float f, float f2) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.setScale(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), f, f2);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction setVisibility(SurfaceControlImpl surfaceControlImpl, boolean z) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.setVisibility(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), z);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public Transaction reparent(SurfaceControlImpl surfaceControlImpl, SurfaceControlImpl surfaceControlImpl2) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.reparent(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), surfaceControlImpl2 != null ? SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl2) : null);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public Transaction setBuffer(SurfaceControlImpl surfaceControlImpl, HardwareBuffer hardwareBuffer, SyncFenceImpl syncFenceImpl, Function1<? super SyncFenceCompat, Unit> function1) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            this.mTransaction.setBuffer(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), hardwareBuffer, syncFenceImpl != null ? asSyncFence(syncFenceImpl) : null, new ikl(function1, 0));
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public Transaction setFrameRate(SurfaceControlImpl surfaceControlImpl, float f, int i, int i2) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "scImpl");
            SurfaceControlVerificationHelperV31.INSTANCE.setFrameRate(this.mTransaction, SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl), f, i, i2);
            return this;
        }

        @Override // androidx.graphics.surface.SurfaceControlImpl.Transaction
        public SurfaceControlImpl.Transaction reparent(SurfaceControlImpl surfaceControlImpl, AttachedSurfaceControl attachedSurfaceControl) {
            Intrinsics.checkNotNullParameter(surfaceControlImpl, "surfaceControl");
            Intrinsics.checkNotNullParameter(attachedSurfaceControl, "attachedSurfaceControl");
            SurfaceControl.Transaction buildReparentTransaction = attachedSurfaceControl.buildReparentTransaction(SurfaceControlV33.Companion.asFrameworkSurfaceControl(surfaceControlImpl));
            if (buildReparentTransaction != null) {
                this.mTransaction.merge(buildReparentTransaction);
            }
            return this;
        }
    }

    public SurfaceControlV33(SurfaceControl surfaceControl) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        this.surfaceControl = surfaceControl;
    }

    public final SurfaceControl getSurfaceControl$graphics_core_release() {
        return this.surfaceControl;
    }

    @Override // androidx.graphics.surface.SurfaceControlImpl
    public boolean isValid() {
        return this.surfaceControl.isValid();
    }

    @Override // androidx.graphics.surface.SurfaceControlImpl
    public void release() {
        this.surfaceControl.release();
    }
}
