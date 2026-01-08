package androidx.hardware;

import androidx.graphics.utils.JniVisible;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SyncFenceBindings.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/hardware/SyncFenceBindings;", "", "()V", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JniVisible
/* loaded from: classes.dex */
public final class SyncFenceBindings {
    public static final Companion Companion = new Companion(null);

    /* compiled from: SyncFenceBindings.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H J\u0011\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H J\t\u0010\t\u001a\u00020\nH J\t\u0010\u000b\u001a\u00020\nH ¨\u0006\f"}, d2 = {"Landroidx/hardware/SyncFenceBindings$Companion;", "", "()V", "nForceClose", "", "fd", "", "nGetSignalTime", "", "nResolveSyncFileInfo", "", "nResolveSyncFileInfoFree", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JniVisible
        public final void nForceClose(int i) {
            SyncFenceBindings.nForceClose(i);
        }

        @JvmStatic
        @JniVisible
        public final long nGetSignalTime(int i) {
            return SyncFenceBindings.nGetSignalTime(i);
        }

        @JvmStatic
        @JniVisible
        public final boolean nResolveSyncFileInfo() {
            return SyncFenceBindings.nResolveSyncFileInfo();
        }

        @JvmStatic
        @JniVisible
        public final boolean nResolveSyncFileInfoFree() {
            return SyncFenceBindings.nResolveSyncFileInfoFree();
        }

        private Companion() {
        }
    }

    static {
        System.loadLibrary("graphics-core");
    }

    private SyncFenceBindings() {
    }

    @JvmStatic
    @JniVisible
    public static final native void nForceClose(int i);

    @JvmStatic
    @JniVisible
    public static final native long nGetSignalTime(int i);

    @JvmStatic
    @JniVisible
    public static final native boolean nResolveSyncFileInfo();

    @JvmStatic
    @JniVisible
    public static final native boolean nResolveSyncFileInfoFree();
}
