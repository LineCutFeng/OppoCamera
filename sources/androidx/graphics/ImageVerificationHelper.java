package androidx.graphics;

import android.hardware.SyncFence;
import android.media.Image;
import androidx.annotation.RequiresApi;
import androidx.hardware.SyncFenceCompat;
import androidx.hardware.SyncFenceV33;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CanvasBufferedRendererV29.kt */
@RequiresApi(33)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/graphics/ImageVerificationHelper;", "", "()V", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ImageVerificationHelper {
    public static final Companion Companion = new Companion(null);

    /* compiled from: CanvasBufferedRendererV29.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\n"}, d2 = {"Landroidx/graphics/ImageVerificationHelper$Companion;", "", "()V", "getFence", "Landroidx/hardware/SyncFenceCompat;", "image", "Landroid/media/Image;", "setFence", "", "fence", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @RequiresApi(33)
        public final SyncFenceCompat getFence(Image image) {
            Intrinsics.checkNotNullParameter(image, "image");
            SyncFence fence = image.getFence();
            Intrinsics.checkNotNullExpressionValue(fence, "image.fence");
            return new SyncFenceCompat(fence);
        }

        @RequiresApi(33)
        public final void setFence(Image image, SyncFenceCompat syncFenceCompat) {
            Intrinsics.checkNotNullParameter(image, "image");
            if (syncFenceCompat != null && (syncFenceCompat.getMImpl$graphics_core_release() instanceof SyncFenceV33)) {
                image.setFence(((SyncFenceV33) syncFenceCompat.getMImpl$graphics_core_release()).getMSyncFence$graphics_core_release());
            }
        }

        private Companion() {
        }
    }

    private ImageVerificationHelper() {
    }
}
