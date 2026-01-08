package androidx.graphics.lowlatency;

import android.view.AttachedSurfaceControl;
import android.view.View;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BufferTransformHintResolver.kt */
@RequiresApi(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/graphics/lowlatency/TransformHintHelper;", "", "()V", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TransformHintHelper {
    public static final Companion Companion = new Companion(null);

    /* compiled from: BufferTransformHintResolver.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Landroidx/graphics/lowlatency/TransformHintHelper$Companion;", "", "()V", "resolveBufferTransformHint", "", "view", "Landroid/view/View;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @RequiresApi(32)
        public final int resolveBufferTransformHint(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            AttachedSurfaceControl rootSurfaceControl = view.getRootSurfaceControl();
            if (rootSurfaceControl != null) {
                return rootSurfaceControl.getBufferTransformHint();
            }
            return 0;
        }

        private Companion() {
        }
    }

    private TransformHintHelper() {
    }
}
