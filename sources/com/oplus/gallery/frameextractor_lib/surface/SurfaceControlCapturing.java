package com.oplus.gallery.frameextractor_lib.surface;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.view.SurfaceControl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.me8;
import com.oplus.aiunit.vision.mgj;
import com.oplus.aiunit.vision.ne8;
import com.oplus.aiunit.vision.ngj;
import com.oplus.aiunit.vision.wy5;
import com.oplus.aiunit.vision.xn;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SurfaceControlCapturing.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/surface/SurfaceControlCapturing;", "Lcom/oplus/gallery/frameextractor_lib/surface/IFrameCapturing;", "surfaceControl", "Landroid/view/SurfaceControl;", "sourceRect", "Landroid/graphics/Rect;", "maxSize", "", "(Landroid/view/SurfaceControl;Landroid/graphics/Rect;I)V", "capture", "Landroid/graphics/Bitmap;", "resizeIfNeed", "Landroid/hardware/HardwareBuffer;", "hardwareBuffer", "Companion", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SurfaceControlCapturing implements IFrameCapturing {
    public static final Companion Companion = new Companion(null);
    public static final int FRAME_SIZE_NOT_LIMIT = Integer.MAX_VALUE;
    private static final String TAG = "SurfaceControlCapturing";
    private final int maxSize;
    private final Rect sourceRect;
    private final SurfaceControl surfaceControl;

    /* compiled from: SurfaceControlCapturing.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/surface/SurfaceControlCapturing$Companion;", "", "()V", "FRAME_SIZE_NOT_LIMIT", "", "TAG", "", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SurfaceControlCapturing(SurfaceControl surfaceControl, Rect rect, int i) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(rect, "sourceRect");
        this.surfaceControl = surfaceControl;
        this.sourceRect = rect;
        this.maxSize = i;
    }

    private final HardwareBuffer resizeIfNeed(HardwareBuffer hardwareBuffer) {
        if (this.maxSize <= 0) {
            kg8.K(TAG, "[resizeIfNeed] size less than 0, so return origin hardwareBuffer", null);
            return hardwareBuffer;
        } else if (this.sourceRect.width() <= this.maxSize && this.sourceRect.height() <= this.maxSize) {
            return hardwareBuffer;
        } else {
            float max = ((float) this.maxSize) / ((float) Math.max(this.sourceRect.width(), this.sourceRect.height()));
            Intrinsics.checkNotNullParameter(hardwareBuffer, "srcHardwareBuffer");
            long currentTimeMillis = System.currentTimeMillis();
            HardwareBuffer hardwareBuffer2 = (HardwareBuffer) ne8.b(new me8(hardwareBuffer, (int) (((float) this.sourceRect.width()) * max), (int) (max * ((float) this.sourceRect.height()))));
            wy5.a(currentTimeMillis, new StringBuilder("[resizeHardwareBuffer] cost time:"), "ms", "GLContextRender", null);
            if (hardwareBuffer2 != null) {
                return hardwareBuffer2;
            }
            kg8.K(TAG, "[resizeIfNeed] error, so return origin hardwareBuffer", null);
            return hardwareBuffer;
        }
    }

    @Override // com.oplus.gallery.frameextractor_lib.surface.IFrameCapturing
    public Bitmap capture() {
        Bitmap bitmap;
        long currentTimeMillis = System.currentTimeMillis();
        if (this.sourceRect.width() <= 0 || this.sourceRect.height() <= 0) {
            kg8.K(TAG, "[capture] sourceRect‘s width or height less than 0, so return null", null);
            return null;
        }
        ngj ngj = ngj.f7591a;
        SurfaceControl surfaceControl = this.surfaceControl;
        Rect rect = this.sourceRect;
        ngj.getClass();
        mgj a2 = ngj.a(surfaceControl, rect);
        if (a2 != null) {
            HardwareBuffer resizeIfNeed = resizeIfNeed(a2.f7179a);
            bitmap = Bitmap.wrapHardwareBuffer(resizeIfNeed, a2.b);
            resizeIfNeed.close();
        } else {
            bitmap = null;
        }
        xn.c(currentTimeMillis, new StringBuilder("[capture] capture cost time:"), TAG, null);
        return bitmap;
    }

    public /* synthetic */ SurfaceControlCapturing(SurfaceControl surfaceControl, Rect rect, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(surfaceControl, rect, (i2 & 4) != 0 ? Integer.MAX_VALUE : i);
    }
}
