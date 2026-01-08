package androidx.graphics.surface;

import androidx.annotation.RequiresApi;
import androidx.graphics.surface.SurfaceControlImpl;
import androidx.graphics.surface.SurfaceControlV29;
import androidx.graphics.surface.SurfaceControlV33;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SurfaceControlCompat.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/graphics/surface/SurfaceControlVerificationHelper;", "", "()V", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SurfaceControlVerificationHelper {
    public static final Companion Companion = new Companion(null);

    /* compiled from: SurfaceControlCompat.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Landroidx/graphics/surface/SurfaceControlVerificationHelper$Companion;", "", "()V", "createBuilderV29", "Landroidx/graphics/surface/SurfaceControlImpl$Builder;", "createBuilderV33", "createTransactionV29", "Landroidx/graphics/surface/SurfaceControlImpl$Transaction;", "createTransactionV33", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @RequiresApi(29)
        public final SurfaceControlImpl.Builder createBuilderV29() {
            return new SurfaceControlV29.Builder();
        }

        @RequiresApi(33)
        public final SurfaceControlImpl.Builder createBuilderV33() {
            return new SurfaceControlV33.Builder();
        }

        @RequiresApi(29)
        public final SurfaceControlImpl.Transaction createTransactionV29() {
            return new SurfaceControlV29.Transaction();
        }

        @RequiresApi(33)
        public final SurfaceControlImpl.Transaction createTransactionV33() {
            return new SurfaceControlV33.Transaction();
        }

        private Companion() {
        }
    }

    private SurfaceControlVerificationHelper() {
    }
}
