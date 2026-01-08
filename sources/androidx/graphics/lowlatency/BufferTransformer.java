package androidx.graphics.lowlatency;

import android.opengl.Matrix;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;

/* compiled from: BufferTransformer.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u001e\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u001e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u000e\u0010\u0010\u001a\u00020\u0011X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, d2 = {"Landroidx/graphics/lowlatency/BufferTransformer;", "", "()V", "<set-?>", "", "bufferHeight", "getBufferHeight", "()I", "bufferWidth", "getBufferWidth", "computedTransform", "getComputedTransform", "logicalHeight", "getLogicalHeight", "logicalWidth", "getLogicalWidth", "mViewTransform", "", "transform", "getTransform", "()[F", "computeTransform", "", "width", "height", "transformHint", "invertBufferTransform", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BufferTransformer {
    private int bufferHeight;
    private int bufferWidth;
    private int logicalHeight;
    private int logicalWidth;
    private final float[] mViewTransform = new float[16];
    private int computedTransform = -1;

    public final void computeTransform(int i, int i2, int i3) {
        float f = (float) i;
        float f2 = (float) i2;
        this.logicalWidth = i;
        this.logicalHeight = i2;
        this.bufferWidth = i;
        this.bufferHeight = i2;
        this.computedTransform = i3;
        if (i3 == 0) {
            Matrix.setIdentityM(this.mViewTransform, 0);
        } else if (i3 == 7) {
            Matrix.setRotateM(this.mViewTransform, 0, 90.0f, 0.0f, 0.0f, 1.0f);
            Matrix.translateM(this.mViewTransform, 0, 0.0f, -f2, 0.0f);
            this.bufferWidth = i2;
            this.bufferHeight = i;
        } else if (i3 == 3) {
            Matrix.setRotateM(this.mViewTransform, 0, 180.0f, 0.0f, 0.0f, 1.0f);
            Matrix.translateM(this.mViewTransform, 0, -f, -f2, 0.0f);
        } else if (i3 != 4) {
            this.computedTransform = -1;
            Matrix.setIdentityM(this.mViewTransform, 0);
        } else {
            Matrix.setRotateM(this.mViewTransform, 0, -90.0f, 0.0f, 0.0f, 1.0f);
            Matrix.translateM(this.mViewTransform, 0, -f, 0.0f, 0.0f);
            this.bufferWidth = i2;
            this.bufferHeight = i;
        }
    }

    public final int getBufferHeight() {
        return this.bufferHeight;
    }

    public final int getBufferWidth() {
        return this.bufferWidth;
    }

    public final int getComputedTransform() {
        return this.computedTransform;
    }

    public final int getLogicalHeight() {
        return this.logicalHeight;
    }

    public final int getLogicalWidth() {
        return this.logicalWidth;
    }

    public final float[] getTransform() {
        return this.mViewTransform;
    }

    public final int invertBufferTransform(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 7) {
            return 4;
        }
        if (i == 3) {
            return 3;
        }
        if (i != 4) {
            return -1;
        }
        return 7;
    }
}
