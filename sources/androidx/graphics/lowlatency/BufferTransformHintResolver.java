package androidx.graphics.lowlatency;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.graphics.surface.SurfaceControlCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BufferTransformHintResolver.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000b¨\u0006\r"}, d2 = {"Landroidx/graphics/lowlatency/BufferTransformHintResolver;", "", "()V", "getBufferTransformHint", "", "view", "Landroid/view/View;", "getBufferTransformHintFromInstallOrientation", "orientation", "", "rotation", "getBufferTransformHintFromInstallOrientation$graphics_core_release", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BufferTransformHintResolver {
    public static final Companion Companion = new Companion(null);
    public static final String ORIENTATION_0 = "ORIENTATION_0";
    public static final String ORIENTATION_180 = "ORIENTATION_180";
    public static final String ORIENTATION_270 = "ORIENTATION_270";
    public static final String ORIENTATION_90 = "ORIENTATION_90";
    public static final String TAG = "TRANSFORM_HINT_RESOLVER";
    public static final int UNKNOWN_TRANSFORM = -1;

    /* compiled from: BufferTransformHintResolver.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J/\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\nH\u0001¢\u0006\u0002\b\u0012R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/graphics/lowlatency/BufferTransformHintResolver$Companion;", "", "()V", BufferTransformHintResolver.ORIENTATION_0, "", BufferTransformHintResolver.ORIENTATION_180, BufferTransformHintResolver.ORIENTATION_270, BufferTransformHintResolver.ORIENTATION_90, "TAG", "UNKNOWN_TRANSFORM", "", "configureTransformMatrix", "Landroid/graphics/Matrix;", "matrix", "width", "", "height", "transform", "configureTransformMatrix$graphics_core_release", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @RequiresApi(29)
        public final Matrix configureTransformMatrix$graphics_core_release(Matrix matrix, float f, float f2, @SurfaceControlCompat.Companion.BufferTransform int i) {
            Intrinsics.checkNotNullParameter(matrix, "matrix");
            if (i == 3) {
                matrix.reset();
                matrix.setRotate(180.0f);
                matrix.postTranslate(f, f2);
            } else if (i == 4) {
                matrix.reset();
                matrix.setRotate(90.0f);
                matrix.postTranslate(f, 0.0f);
            } else if (i != 7) {
                matrix.reset();
            } else {
                matrix.reset();
                matrix.setRotate(270.0f);
                matrix.postTranslate(0.0f, f2);
            }
            return matrix;
        }

        private Companion() {
        }
    }

    public final int getBufferTransformHint(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return TransformHintHelper.Companion.resolveBufferTransformHint(view);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0036, code lost:
        if (r9 != 3) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0048, code lost:
        if (r9 != 3) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0024, code lost:
        if (r9 != 3) goto L_0x007b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getBufferTransformHintFromInstallOrientation$graphics_core_release(java.lang.String r8, int r9) {
        /*
            r7 = this;
            java.lang.String r7 = "orientation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r7)
            int r7 = r8.hashCode()
            r0 = 7
            r1 = 4
            r2 = 0
            r3 = 2
            r4 = 1
            r5 = -1
            r6 = 3
            switch(r7) {
                case -1559565983: goto L_0x004b;
                case -1101904890: goto L_0x0039;
                case 200679386: goto L_0x0027;
                case 200680316: goto L_0x0015;
                default: goto L_0x0013;
            }
        L_0x0013:
            goto L_0x0063
        L_0x0015:
            java.lang.String r7 = "ORIENTATION_270"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L_0x001e
            goto L_0x0063
        L_0x001e:
            if (r9 == 0) goto L_0x007c
            if (r9 == r4) goto L_0x0061
            if (r9 == r3) goto L_0x005f
            if (r9 == r6) goto L_0x005d
            goto L_0x005c
        L_0x0027:
            java.lang.String r7 = "ORIENTATION_180"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L_0x0030
            goto L_0x0063
        L_0x0030:
            if (r9 == 0) goto L_0x005d
            if (r9 == r4) goto L_0x007c
            if (r9 == r3) goto L_0x0061
            if (r9 == r6) goto L_0x005f
            goto L_0x005c
        L_0x0039:
            java.lang.String r7 = "ORIENTATION_90"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L_0x0042
            goto L_0x0063
        L_0x0042:
            if (r9 == 0) goto L_0x005f
            if (r9 == r4) goto L_0x005d
            if (r9 == r3) goto L_0x007c
            if (r9 == r6) goto L_0x0061
            goto L_0x005c
        L_0x004b:
            java.lang.String r7 = "ORIENTATION_0"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L_0x0054
            goto L_0x0063
        L_0x0054:
            if (r9 == 0) goto L_0x0061
            if (r9 == r4) goto L_0x005f
            if (r9 == r3) goto L_0x005d
            if (r9 == r6) goto L_0x007c
        L_0x005c:
            goto L_0x007b
        L_0x005d:
            r0 = r6
            goto L_0x007c
        L_0x005f:
            r0 = r1
            goto L_0x007c
        L_0x0061:
            r0 = r2
            goto L_0x007c
        L_0x0063:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Unknown orientation \""
            r7.<init>(r9)
            r7.append(r8)
            r8 = 34
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "TRANSFORM_HINT_RESOLVER"
            android.util.Log.w(r8, r7)
        L_0x007b:
            r0 = r5
        L_0x007c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.lowlatency.BufferTransformHintResolver.getBufferTransformHintFromInstallOrientation$graphics_core_release(java.lang.String, int):int");
    }
}
