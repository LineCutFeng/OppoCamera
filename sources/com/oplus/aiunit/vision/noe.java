package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: OverlayViewPreLoadManager.kt */
@SourceDebugExtension({"SMAP\nOverlayViewPreLoadManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayViewPreLoadManager.kt\ncom/oplus/gallery/photo_page/ui/section/details/overlay/OverlayViewPreLoadManager$preloadByPanelStructure$5\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,197:1\n1855#2,2:198\n*S KotlinDebug\n*F\n+ 1 OverlayViewPreLoadManager.kt\ncom/oplus/gallery/photo_page/ui/section/details/overlay/OverlayViewPreLoadManager$preloadByPanelStructure$5\n*L\n145#1:198,2\n*E\n"})
/* loaded from: classes9.dex */
public final class noe extends Lambda implements Function0<Unit> {
    final /* synthetic */ ioe this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public noe(ioe ioe) {
        super(0);
        this.this$0 = ioe;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        IntRange until = RangesKt.until(0, this.this$0.b);
        ioe ioe = this.this$0;
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            ((Pools.Pool) ioe.c.getValue()).release(ioe.a(ioe, ioe.d));
        }
    }
}
