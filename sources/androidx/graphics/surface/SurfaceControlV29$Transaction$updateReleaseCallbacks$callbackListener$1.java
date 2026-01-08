package androidx.graphics.surface;

import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceCompat;
import androidx.hardware.SyncFenceV19;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SurfaceControlV29.kt */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"androidx/graphics/surface/SurfaceControlV29$Transaction$updateReleaseCallbacks$callbackListener$1", "Landroidx/graphics/surface/SurfaceControlCompat$TransactionCompletedListener;", "onTransactionCompleted", "", "transactionStats", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSurfaceControlV29.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SurfaceControlV29.kt\nandroidx/graphics/surface/SurfaceControlV29$Transaction$updateReleaseCallbacks$callbackListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,461:1\n1855#2,2:462\n*S KotlinDebug\n*F\n+ 1 SurfaceControlV29.kt\nandroidx/graphics/surface/SurfaceControlV29$Transaction$updateReleaseCallbacks$callbackListener$1\n*L\n147#1:462,2\n*E\n"})
/* loaded from: classes.dex */
public final class SurfaceControlV29$Transaction$updateReleaseCallbacks$callbackListener$1 implements SurfaceControlCompat.TransactionCompletedListener {
    final /* synthetic */ List<SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry> $callbackInvokeList;

    public SurfaceControlV29$Transaction$updateReleaseCallbacks$callbackListener$1(List<SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry> list) {
        this.$callbackInvokeList = list;
    }

    @Override // androidx.graphics.surface.SurfaceControlCompat.TransactionCompletedListener
    public void onTransactionCompleted(long j) {
        for (SurfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry surfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry : this.$callbackInvokeList) {
            SurfaceControlV29 surfaceControl = surfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry.getSurfaceControl();
            Function1<SyncFenceCompat, Unit> updateReleaseCallback = surfaceControl.updateReleaseCallback(surfaceControlV29$Transaction$updateReleaseCallbacks$CallbackEntry.getCallback());
            if (updateReleaseCallback != null) {
                updateReleaseCallback.invoke(new SyncFenceCompat(new SyncFenceV19(surfaceControl.getPreviousReleaseFd(j))));
            }
        }
        this.$callbackInvokeList.clear();
    }
}
