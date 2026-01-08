package com.oplus.gallery.foundation.opengl.transform;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.w90;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TiltTransform.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u0000 *2\u00020\u0001:\u0002*+B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0000J\b\u0010\u001d\u001a\u00020\u0000H\u0014J\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0003H\u0002J\b\u0010#\u001a\u00020$H\u0016J\u0006\u0010%\u001a\u00020\u001bJ\b\u0010&\u001a\u00020'H\u0016J\u0018\u0010(\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010)\u001a\u00020\u001bH\u0002R\u001e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u001a\u0010\u0014\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0011X\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/TiltTransform;", "", "rotateX", "", "rotateY", "imageWidth", "imageHeight", "originInCenter", "", "(FFFFZ)V", "<set-?>", "getImageHeight", "()F", "getImageWidth", "getOriginInCenter", "()Z", "projectionMatrix", "Lcom/oplus/gallery/foundation/opengl/transform/Matrix;", "getRotateX", "getRotateY", "transform", "getTransform", "()Lcom/oplus/gallery/foundation/opengl/transform/Matrix;", "setTransform", "(Lcom/oplus/gallery/foundation/opengl/transform/Matrix;)V", "viewMatrix", "apply", "", TypedValues.AttributesType.S_TARGET, "clone", "equals", "other", "", "getTransformMatrix", "w", "hashCode", "", "reset", "toString", "", "updatePerspectiveCamera", "updateTransform", "Companion", "InitTransform", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public class TiltTransform implements Cloneable {
    public static final Companion Companion = new Companion(null);
    private static final float EQUAL_TOLERANCE = 0.01f;
    public static final String TAG = "TiltTransform";
    public static final int TILT_VERSION = 1;
    private float imageHeight;
    private float imageWidth;
    private final boolean originInCenter;
    private final Matrix projectionMatrix;
    private float rotateX;
    private float rotateY;
    private Matrix transform;
    private final Matrix viewMatrix;

    /* compiled from: TiltTransform.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/TiltTransform$Companion;", "", "()V", "EQUAL_TOLERANCE", "", "TAG", "", "TILT_VERSION", "", "calculateScaleRatioMonitor", "rotationX", "rotationY", "calculateSkewMatrixMonitor", "Lcom/oplus/gallery/foundation/opengl/transform/Matrix;", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final float calculateScaleRatioMonitor(float f, float f2) {
            float abs = Math.abs(f);
            float abs2 = Math.abs(f2);
            return (((abs * 0.0024f) + 1.0f) - ((abs * 3.55E-4f) * abs)) / (((0.0024f * abs2) + 1.0f) - ((3.55E-4f * abs2) * abs2));
        }

        /* access modifiers changed from: private */
        public final Matrix calculateSkewMatrixMonitor(float f, float f2) {
            return new Matrix(new float[]{1.0f, ((f2 * -0.01667f) * f) / 30.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        }

        private Companion() {
        }
    }

    /* compiled from: TiltTransform.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/foundation/opengl/transform/TiltTransform$InitTransform;", "Lcom/oplus/gallery/foundation/opengl/transform/TiltTransform;", "()V", "libopengl_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class InitTransform extends TiltTransform {
        public static final InitTransform INSTANCE = new InitTransform();

        private InitTransform() {
            super(0.0f, 0.0f, 1.0f, 1.0f, false, 16, null);
        }
    }

    public TiltTransform(float f, float f2, float f3, float f4, boolean z) {
        this.originInCenter = z;
        this.rotateX = f;
        this.rotateY = f2;
        this.imageWidth = f3;
        this.imageHeight = f4;
        this.transform = new Matrix();
        this.viewMatrix = new Matrix();
        this.projectionMatrix = new Matrix();
        updateTransform();
    }

    private final Matrix getTransformMatrix(float f) {
        float f2 = 1.0f / f;
        return new Matrix(new float[]{(this.imageWidth / f) / 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, (this.imageHeight / f) / 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
    }

    private final void updatePerspectiveCamera(float f, float f2) {
        float f3 = f / f2;
        float f4 = (float) 1;
        float b = ((f4 + f3) * (w90.b((Math.max(f3, f4 / f3) * 0.2f) + 1.3f, 1.6f, 1.8f) * f2)) / 4.0f;
        this.projectionMatrix.perspectiveM(((float) Math.atan((double) ((f2 / 2.0f) / b))) * 57.295776f * 2.0f, f3, 0.1f, 4.0f);
        this.viewMatrix.lookAt(0.0f, 0.0f, b, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
    }

    private final void updateTransform() {
        if (!tgc.j(this.rotateX, 0.0f, 0.01f) || !tgc.j(this.rotateY, 0.0f, 0.01f)) {
            updatePerspectiveCamera(this.imageWidth, this.imageHeight);
            Matrix matrix = new Matrix();
            Companion companion = Companion;
            matrix.scale(companion.calculateScaleRatioMonitor(this.rotateX, this.rotateY), 1.0f, 1.0f);
            matrix.preConcat(companion.calculateSkewMatrixMonitor(this.rotateX, this.rotateY));
            matrix.rotate(-this.rotateX, 1.0f, 0.0f, 0.0f);
            matrix.rotate(-this.rotateY, 0.0f, 1.0f, 0.0f);
            Matrix matrix2 = new Matrix();
            matrix2.preConcat(this.projectionMatrix);
            matrix2.preConcat(this.viewMatrix);
            matrix2.preConcat(matrix);
            this.transform.unitization();
            if (!this.originInCenter) {
                float f = (float) 2;
                this.transform.translate(this.imageWidth / f, this.imageHeight / f);
            }
            this.transform.preConcat(getTransformMatrix(matrix2.getMatrix()[15]));
            this.transform.preConcat(matrix2);
            if (!this.originInCenter) {
                this.transform.translate((-this.imageWidth) / 2.0f, (-this.imageHeight) / 2.0f);
            }
            this.transform.getMatrix()[2] = 0.0f;
            this.transform.getMatrix()[6] = 0.0f;
            this.transform.getMatrix()[10] = 1.0f;
            this.transform.getMatrix()[14] = 0.0f;
            return;
        }
        this.transform.unitization();
    }

    public final void apply(TiltTransform tiltTransform) {
        Intrinsics.checkNotNullParameter(tiltTransform, TypedValues.AttributesType.S_TARGET);
        this.rotateX = tiltTransform.rotateX;
        this.rotateY = tiltTransform.rotateY;
        this.imageWidth = tiltTransform.imageWidth;
        this.imageHeight = tiltTransform.imageHeight;
        updateTransform();
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl.transform.TiltTransform");
        TiltTransform tiltTransform = (TiltTransform) obj;
        if (this.rotateX == tiltTransform.rotateX) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.rotateY == tiltTransform.rotateY) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (this.imageWidth == tiltTransform.imageWidth) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (this.imageHeight == tiltTransform.imageHeight) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4 && this.transform.equalsTransform(tiltTransform.transform)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final float getImageHeight() {
        return this.imageHeight;
    }

    public final float getImageWidth() {
        return this.imageWidth;
    }

    public final boolean getOriginInCenter() {
        return this.originInCenter;
    }

    public final float getRotateX() {
        return this.rotateX;
    }

    public final float getRotateY() {
        return this.rotateY;
    }

    public final Matrix getTransform() {
        return this.transform;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return (((((((this.transform.hashCode() * 31) + ((int) this.rotateX)) * 31) + ((int) this.rotateY)) * 31) + ((int) this.imageWidth)) * 31) + ((int) this.imageHeight);
    }

    public final void reset() {
        this.rotateX = 0.0f;
        this.rotateY = 0.0f;
        this.transform.reset();
    }

    public final void setTransform(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "<set-?>");
        this.transform = matrix;
    }

    @Override // java.lang.Object
    public String toString() {
        return "TiltTransform[rotateX:" + this.rotateX + ",rotateY:" + this.rotateY + ",width:" + this.imageWidth + ",height:" + this.imageHeight + ",\n transform:" + this.transform + ']';
    }

    @Override // java.lang.Object
    public TiltTransform clone() {
        TiltTransform tiltTransform = new TiltTransform(this.rotateX, this.rotateY, this.imageWidth, this.imageHeight, false, 16, null);
        tiltTransform.transform.set(this.transform);
        return tiltTransform;
    }

    public /* synthetic */ TiltTransform(float f, float f2, float f3, float f4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, (i & 16) != 0 ? false : z);
    }
}
