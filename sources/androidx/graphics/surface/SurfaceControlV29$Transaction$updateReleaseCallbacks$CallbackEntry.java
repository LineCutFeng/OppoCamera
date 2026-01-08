package androidx.graphics.surface;

import androidx.hardware.SyncFenceCompat;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SurfaceControlV29.kt */
@Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0004\u0018\u0001`\b¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0004\u0018\u0001`\bHÆ\u0003J6\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0004\u0018\u0001`\bHÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R%\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0004\u0018\u0001`\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"androidx/graphics/surface/SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry", "", "surfaceControl", "Landroidx/graphics/surface/SurfaceControlV29;", Constants.METHOD_CALLBACK, "Lkotlin/Function1;", "Landroidx/hardware/SyncFenceCompat;", "", "Landroidx/graphics/surface/ReleaseCallback;", "(Landroidx/graphics/surface/SurfaceControlV29;Lkotlin/jvm/functions/Function1;)V", "getCallback", "()Lkotlin/jvm/functions/Function1;", "getSurfaceControl", "()Landroidx/graphics/surface/SurfaceControlV29;", "component1", "component2", "copy", "(Landroidx/graphics/surface/SurfaceControlV29;Lkotlin/jvm/functions/Function1;)Landroidx/graphics/surface/SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry;", "equals", "", "other", "hashCode", "", "toString", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry {
    private final Function1<SyncFenceCompat, Unit> callback;
    private final SurfaceControlV29 surfaceControl;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super androidx.hardware.SyncFenceCompat, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry(SurfaceControlV29 surfaceControlV29, Function1<? super SyncFenceCompat, Unit> function1) {
        Intrinsics.checkNotNullParameter(surfaceControlV29, "surfaceControl");
        this.surfaceControl = surfaceControlV29;
        this.callback = function1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.surface.SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry copy$default(SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry surfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry, SurfaceControlV29 surfaceControlV29, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            surfaceControlV29 = surfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry.surfaceControl;
        }
        if ((i & 2) != 0) {
            function1 = surfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry.callback;
        }
        return surfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry.copy(surfaceControlV29, function1);
    }

    public final SurfaceControlV29 component1() {
        return this.surfaceControl;
    }

    public final Function1<SyncFenceCompat, Unit> component2() {
        return this.callback;
    }

    public final SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry copy(SurfaceControlV29 surfaceControlV29, Function1<? super SyncFenceCompat, Unit> function1) {
        Intrinsics.checkNotNullParameter(surfaceControlV29, "surfaceControl");
        return new SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry(surfaceControlV29, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry)) {
            return false;
        }
        SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry surfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry = (SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry) obj;
        if (Intrinsics.areEqual(this.surfaceControl, surfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry.surfaceControl) && Intrinsics.areEqual(this.callback, surfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry.callback)) {
            return true;
        }
        return false;
    }

    public final Function1<SyncFenceCompat, Unit> getCallback() {
        return this.callback;
    }

    public final SurfaceControlV29 getSurfaceControl() {
        return this.surfaceControl;
    }

    public int hashCode() {
        int i;
        int hashCode = this.surfaceControl.hashCode() * 31;
        Function1<SyncFenceCompat, Unit> function1 = this.callback;
        if (function1 == null) {
            i = 0;
        } else {
            i = function1.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "CallbackEntry(surfaceControl=" + this.surfaceControl + ", callback=" + this.callback + ')';
    }
}
