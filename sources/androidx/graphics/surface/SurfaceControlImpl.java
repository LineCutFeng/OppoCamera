package androidx.graphics.surface;

import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.HardwareBuffer;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceView;
import androidx.annotation.RequiresApi;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceCompat;
import androidx.hardware.SyncFenceImpl;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.meicam.sdk.NvsCaptureSceneInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: SurfaceControlImpl.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0002\u0006\u0007J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/graphics/surface/SurfaceControlImpl;", "", "isValid", "", "release", "", "Builder", "Transaction", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public interface SurfaceControlImpl {

    /* compiled from: SurfaceControlImpl.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bH&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/graphics/surface/SurfaceControlImpl$Builder;", "", "build", "Landroidx/graphics/surface/SurfaceControlImpl;", "setName", "name", "", "setParent", "surfaceView", "Landroid/view/SurfaceView;", "surfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface Builder {
        SurfaceControlImpl build();

        Builder setName(String str);

        Builder setParent(SurfaceView surfaceView);

        Builder setParent(SurfaceControlCompat surfaceControlCompat);
    }

    /* compiled from: SurfaceControlImpl.kt */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH'J\u0018\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH'J\u001a\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\tH&J\u0018\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H&J>\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001cH&J\u001a\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\b\b\u0001\u0010\u001f\u001a\u00020 H&J\u001a\u0010!\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010#H&J\u001a\u0010$\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010&H&J\u0018\u0010'\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010(\u001a\u00020 H&J \u0010)\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u0015H'J(\u0010,\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020 H'J\u0018\u00100\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u00101\u001a\u00020 H&J\u0018\u00102\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u00103\u001a\u000204H&J \u00105\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0015H&J \u00108\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u00109\u001a\u00020\u00152\u0006\u0010:\u001a\u00020\u0015H&J\u0018\u0010;\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010<\u001a\u000204H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006=À\u0006\u0003"}, d2 = {"Landroidx/graphics/surface/SurfaceControlImpl$Transaction;", "Ljava/lang/AutoCloseable;", "addTransactionCommittedListener", "executor", "Ljava/util/concurrent/Executor;", "listener", "Landroidx/graphics/surface/SurfaceControlCompat$TransactionCommittedListener;", "clearFrameRate", "scImpl", "Landroidx/graphics/surface/SurfaceControlImpl;", "close", "", "commit", "commitTransactionOnDraw", "attachedSurfaceControl", "Landroid/view/AttachedSurfaceControl;", "reparent", "surfaceControl", "newParent", "setAlpha", "alpha", "", "setBuffer", Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "Landroid/hardware/HardwareBuffer;", "fence", "Landroidx/hardware/SyncFenceImpl;", "releaseCallback", "Lkotlin/Function1;", "Landroidx/hardware/SyncFenceCompat;", "setBufferTransform", "transformation", "", "setCrop", NvsCaptureSceneInfo.CAPTURESCENE_INFO_IMAGE_FILLMODE_CROP, "Landroid/graphics/Rect;", "setDamageRegion", "region", "Landroid/graphics/Region;", "setDataSpace", "dataSpace", "setExtendedRangeBrightness", "currentBufferRatio", "desiredRatio", "setFrameRate", "frameRate", "compatibility", "changeFrameRateStrategy", "setLayer", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "setOpaque", "isOpaque", "", "setPosition", "x", "y", "setScale", "scaleX", "scaleY", "setVisibility", "visible", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface Transaction extends AutoCloseable {

        /* compiled from: SurfaceControlImpl.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class DefaultImpls {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: androidx.graphics.surface.SurfaceControlImpl$Transaction */
        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ Transaction setBuffer$default(Transaction transaction, SurfaceControlImpl surfaceControlImpl, HardwareBuffer hardwareBuffer, SyncFenceImpl syncFenceImpl, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    syncFenceImpl = null;
                }
                if ((i & 8) != 0) {
                    function1 = null;
                }
                return transaction.setBuffer(surfaceControlImpl, hardwareBuffer, syncFenceImpl, function1);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBuffer");
        }

        @RequiresApi(31)
        Transaction addTransactionCommittedListener(Executor executor, SurfaceControlCompat.TransactionCommittedListener transactionCommittedListener);

        @RequiresApi(30)
        Transaction clearFrameRate(SurfaceControlImpl surfaceControlImpl);

        @Override // java.lang.AutoCloseable
        void close();

        void commit();

        @RequiresApi(33)
        void commitTransactionOnDraw(AttachedSurfaceControl attachedSurfaceControl);

        @RequiresApi(33)
        Transaction reparent(SurfaceControlImpl surfaceControlImpl, AttachedSurfaceControl attachedSurfaceControl);

        Transaction reparent(SurfaceControlImpl surfaceControlImpl, SurfaceControlImpl surfaceControlImpl2);

        Transaction setAlpha(SurfaceControlImpl surfaceControlImpl, float f);

        Transaction setBuffer(SurfaceControlImpl surfaceControlImpl, HardwareBuffer hardwareBuffer, SyncFenceImpl syncFenceImpl, Function1<? super SyncFenceCompat, Unit> function1);

        Transaction setBufferTransform(SurfaceControlImpl surfaceControlImpl, @SurfaceControlCompat.Companion.BufferTransform int i);

        Transaction setCrop(SurfaceControlImpl surfaceControlImpl, Rect rect);

        Transaction setDamageRegion(SurfaceControlImpl surfaceControlImpl, Region region);

        Transaction setDataSpace(SurfaceControlImpl surfaceControlImpl, int i);

        @RequiresApi(34)
        Transaction setExtendedRangeBrightness(SurfaceControlImpl surfaceControlImpl, float f, float f2);

        @RequiresApi(30)
        Transaction setFrameRate(SurfaceControlImpl surfaceControlImpl, float f, int i, int i2);

        Transaction setLayer(SurfaceControlImpl surfaceControlImpl, int i);

        Transaction setOpaque(SurfaceControlImpl surfaceControlImpl, boolean z);

        Transaction setPosition(SurfaceControlImpl surfaceControlImpl, float f, float f2);

        Transaction setScale(SurfaceControlImpl surfaceControlImpl, float f, float f2);

        Transaction setVisibility(SurfaceControlImpl surfaceControlImpl, boolean z);
    }

    boolean isValid();

    void release();
}
