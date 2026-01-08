package androidx.graphics.surface;

import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.view.Surface;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.graphics.utils.JniVisible;
import androidx.hardware.SyncFenceV19;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SurfaceControlWrapper.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/graphics/surface/JniBindings;", "", "()V", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JniVisible
/* loaded from: classes.dex */
public final class JniBindings {
    public static final Companion Companion = new Companion(null);

    /* compiled from: SurfaceControlWrapper.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H J\u0019\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H J\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH J\t\u0010\u000f\u001a\u00020\u0007H J\u0019\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H J\t\u0010\u0012\u001a\u00020\u0013H J\u0011\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u000eH J!\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dH J!\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\fH J!\u0010 \u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"H J9\u0010#\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\fH J#\u0010(\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010*H J!\u0010+\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\fH J\u0019\u0010-\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0004H J1\u0010/\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\fH JA\u00103\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\f2\u0006\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH J)\u00108\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u001dH J)\u0010;\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u001dH J!\u0010>\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\"H J!\u0010@\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\fH J\u0011\u0010B\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004H J\t\u0010C\u001a\u00020\u0004H J\u0011\u0010D\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004H J!\u0010E\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H J\u0019\u0010G\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010H\u001a\u00020IH J\u0019\u0010J\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010H\u001a\u00020KH ¨\u0006L"}, d2 = {"Landroidx/graphics/surface/JniBindings$Companion;", "", "()V", "nCreate", "", "surfaceControl", "debugName", "", "nCreateFromSurface", "surface", "Landroid/view/Surface;", "nDupFenceFd", "", "syncFence", "Landroidx/hardware/SyncFenceV19;", "nGetDisplayOrientation", "nGetPreviousReleaseFenceFd", "transactionStats", "nIsHwuiUsingVulkanRenderer", "", "nRelease", "", "nSetBuffer", "surfaceTransaction", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "acquireFieldFd", "nSetBufferAlpha", "alpha", "", "nSetBufferTransform", "transformation", "nSetBufferTransparency", "transparency", "", "nSetCrop", "left", GalleryOpenProvider.ALBUM_TAG_TOP, "right", GalleryOpenProvider.ALBUM_TAG_BOTTOM, "nSetDamageRegion", "rect", "Landroid/graphics/Rect;", "nSetDataSpace", "dataSpace", "nSetDesiredPresentTime", "desiredPresentTime", "nSetFrameRate", "frameRate", "compatibility", "changeFrameRateStrategy", "nSetGeometry", "bufferWidth", "bufferHeight", "dstWidth", "dstHeight", "nSetPosition", "x", "y", "nSetScale", "scaleX", "scaleY", "nSetVisibility", "visibility", "nSetZOrder", "zOrder", "nTransactionApply", "nTransactionCreate", "nTransactionDelete", "nTransactionReparent", "newParent", "nTransactionSetOnCommit", "listener", "Landroidx/graphics/surface/SurfaceControlCompat$TransactionCommittedListener;", "nTransactionSetOnComplete", "Landroidx/graphics/surface/SurfaceControlCompat$TransactionCompletedListener;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JniVisible
        public final long nCreate(long j, String str) {
            return JniBindings.nCreate(j, str);
        }

        @JvmStatic
        @JniVisible
        public final long nCreateFromSurface(Surface surface, String str) {
            return JniBindings.nCreateFromSurface(surface, str);
        }

        @JvmStatic
        @JniVisible
        public final int nDupFenceFd(SyncFenceV19 syncFenceV19) {
            return JniBindings.nDupFenceFd(syncFenceV19);
        }

        @JvmStatic
        @JniVisible
        public final String nGetDisplayOrientation() {
            return JniBindings.nGetDisplayOrientation();
        }

        @JvmStatic
        @JniVisible
        public final int nGetPreviousReleaseFenceFd(long j, long j2) {
            return JniBindings.nGetPreviousReleaseFenceFd(j, j2);
        }

        @JvmStatic
        @JniVisible
        public final boolean nIsHwuiUsingVulkanRenderer() {
            return JniBindings.nIsHwuiUsingVulkanRenderer();
        }

        @JvmStatic
        @JniVisible
        public final void nRelease(long j) {
            JniBindings.nRelease(j);
        }

        @JvmStatic
        @JniVisible
        public final void nSetBuffer(long j, long j2, HardwareBuffer hardwareBuffer, SyncFenceV19 syncFenceV19) {
            JniBindings.nSetBuffer(j, j2, hardwareBuffer, syncFenceV19);
        }

        @JvmStatic
        @JniVisible
        public final void nSetBufferAlpha(long j, long j2, float f) {
            JniBindings.nSetBufferAlpha(j, j2, f);
        }

        @JvmStatic
        @JniVisible
        public final void nSetBufferTransform(long j, long j2, int i) {
            JniBindings.nSetBufferTransform(j, j2, i);
        }

        @JvmStatic
        @JniVisible
        public final void nSetBufferTransparency(long j, long j2, byte b) {
            JniBindings.nSetBufferTransparency(j, j2, b);
        }

        @JvmStatic
        @JniVisible
        public final void nSetCrop(long j, long j2, int i, int i2, int i3, int i4) {
            JniBindings.nSetCrop(j, j2, i, i2, i3, i4);
        }

        @JvmStatic
        @JniVisible
        public final void nSetDamageRegion(long j, long j2, Rect rect) {
            JniBindings.nSetDamageRegion(j, j2, rect);
        }

        @JvmStatic
        @JniVisible
        public final void nSetDataSpace(long j, long j2, int i) {
            JniBindings.nSetDataSpace(j, j2, i);
        }

        @JvmStatic
        @JniVisible
        public final void nSetDesiredPresentTime(long j, long j2) {
            JniBindings.nSetDesiredPresentTime(j, j2);
        }

        @JvmStatic
        @JniVisible
        public final void nSetFrameRate(long j, long j2, float f, int i, int i2) {
            JniBindings.nSetFrameRate(j, j2, f, i, i2);
        }

        @JvmStatic
        @JniVisible
        public final void nSetGeometry(long j, long j2, int i, int i2, int i3, int i4, int i5) {
            JniBindings.nSetGeometry(j, j2, i, i2, i3, i4, i5);
        }

        @JvmStatic
        @JniVisible
        public final void nSetPosition(long j, long j2, float f, float f2) {
            JniBindings.nSetPosition(j, j2, f, f2);
        }

        @JvmStatic
        @JniVisible
        public final void nSetScale(long j, long j2, float f, float f2) {
            JniBindings.nSetScale(j, j2, f, f2);
        }

        @JvmStatic
        @JniVisible
        public final void nSetVisibility(long j, long j2, byte b) {
            JniBindings.nSetVisibility(j, j2, b);
        }

        @JvmStatic
        @JniVisible
        public final void nSetZOrder(long j, long j2, int i) {
            JniBindings.nSetZOrder(j, j2, i);
        }

        @JvmStatic
        @JniVisible
        public final void nTransactionApply(long j) {
            JniBindings.nTransactionApply(j);
        }

        @JvmStatic
        @JniVisible
        public final long nTransactionCreate() {
            return JniBindings.nTransactionCreate();
        }

        @JvmStatic
        @JniVisible
        public final void nTransactionDelete(long j) {
            JniBindings.nTransactionDelete(j);
        }

        @JvmStatic
        @JniVisible
        public final void nTransactionReparent(long j, long j2, long j3) {
            JniBindings.nTransactionReparent(j, j2, j3);
        }

        @JvmStatic
        @JniVisible
        public final void nTransactionSetOnCommit(long j, SurfaceControlCompat.TransactionCommittedListener transactionCommittedListener) {
            JniBindings.nTransactionSetOnCommit(j, transactionCommittedListener);
        }

        @JvmStatic
        @JniVisible
        public final void nTransactionSetOnComplete(long j, SurfaceControlCompat.TransactionCompletedListener transactionCompletedListener) {
            JniBindings.nTransactionSetOnComplete(j, transactionCompletedListener);
        }

        private Companion() {
        }
    }

    static {
        System.loadLibrary("graphics-core");
    }

    @JvmStatic
    @JniVisible
    public static final native long nCreate(long j, String str);

    @JvmStatic
    @JniVisible
    public static final native long nCreateFromSurface(Surface surface, String str);

    @JvmStatic
    @JniVisible
    public static final native int nDupFenceFd(SyncFenceV19 syncFenceV19);

    @JvmStatic
    @JniVisible
    public static final native String nGetDisplayOrientation();

    @JvmStatic
    @JniVisible
    public static final native int nGetPreviousReleaseFenceFd(long j, long j2);

    @JvmStatic
    @JniVisible
    public static final native boolean nIsHwuiUsingVulkanRenderer();

    @JvmStatic
    @JniVisible
    public static final native void nRelease(long j);

    @JvmStatic
    @JniVisible
    public static final native void nSetBuffer(long j, long j2, HardwareBuffer hardwareBuffer, SyncFenceV19 syncFenceV19);

    @JvmStatic
    @JniVisible
    public static final native void nSetBufferAlpha(long j, long j2, float f);

    @JvmStatic
    @JniVisible
    public static final native void nSetBufferTransform(long j, long j2, int i);

    @JvmStatic
    @JniVisible
    public static final native void nSetBufferTransparency(long j, long j2, byte b);

    @JvmStatic
    @JniVisible
    public static final native void nSetCrop(long j, long j2, int i, int i2, int i3, int i4);

    @JvmStatic
    @JniVisible
    public static final native void nSetDamageRegion(long j, long j2, Rect rect);

    @JvmStatic
    @JniVisible
    public static final native void nSetDataSpace(long j, long j2, int i);

    @JvmStatic
    @JniVisible
    public static final native void nSetDesiredPresentTime(long j, long j2);

    @JvmStatic
    @JniVisible
    public static final native void nSetFrameRate(long j, long j2, float f, int i, int i2);

    @JvmStatic
    @JniVisible
    public static final native void nSetGeometry(long j, long j2, int i, int i2, int i3, int i4, int i5);

    @JvmStatic
    @JniVisible
    public static final native void nSetPosition(long j, long j2, float f, float f2);

    @JvmStatic
    @JniVisible
    public static final native void nSetScale(long j, long j2, float f, float f2);

    @JvmStatic
    @JniVisible
    public static final native void nSetVisibility(long j, long j2, byte b);

    @JvmStatic
    @JniVisible
    public static final native void nSetZOrder(long j, long j2, int i);

    @JvmStatic
    @JniVisible
    public static final native void nTransactionApply(long j);

    @JvmStatic
    @JniVisible
    public static final native long nTransactionCreate();

    @JvmStatic
    @JniVisible
    public static final native void nTransactionDelete(long j);

    @JvmStatic
    @JniVisible
    public static final native void nTransactionReparent(long j, long j2, long j3);

    @JvmStatic
    @JniVisible
    public static final native void nTransactionSetOnCommit(long j, SurfaceControlCompat.TransactionCommittedListener transactionCommittedListener);

    @JvmStatic
    @JniVisible
    public static final native void nTransactionSetOnComplete(long j, SurfaceControlCompat.TransactionCompletedListener transactionCompletedListener);
}
