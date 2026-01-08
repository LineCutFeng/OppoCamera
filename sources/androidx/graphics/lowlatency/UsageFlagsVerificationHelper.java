package androidx.graphics.lowlatency;

import android.annotation.SuppressLint;
import android.hardware.HardwareBuffer;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: FrontBufferUtils.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/graphics/lowlatency/UsageFlagsVerificationHelper;", "", "()V", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class UsageFlagsVerificationHelper {
    public static final Companion Companion = new Companion(null);

    /* compiled from: FrontBufferUtils.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\b\u0007J\b\u0010\b\u001a\u00020\u0006H\u0007¨\u0006\t"}, d2 = {"Landroidx/graphics/lowlatency/UsageFlagsVerificationHelper$Companion;", "", "()V", "isSupported", "", RequestParamConstant.PARAM_KEY_FLAG, "", "isSupported$graphics_core_release", "obtainUsageFlagsV33", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @RequiresApi(29)
        @SuppressLint({"WrongConstant"})
        public final boolean isSupported$graphics_core_release(long j) {
            return HardwareBuffer.isSupported(1, 1, 1, 1, 2816 | j);
        }

        @RequiresApi(33)
        public final long obtainUsageFlagsV33() {
            if (isSupported$graphics_core_release(4294967296L)) {
                return 4294970112L;
            }
            return 2864;
        }

        private Companion() {
        }
    }

    private UsageFlagsVerificationHelper() {
    }
}
