package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbLineLayoutManager.kt */
@SourceDebugExtension({"SMAP\nThumbLineLayoutManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineLayoutManager.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineLayoutManager$updateAndDispatchSelectionChanged$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1847:1\n1855#2,2:1848\n*S KotlinDebug\n*F\n+ 1 ThumbLineLayoutManager.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineLayoutManager$updateAndDispatchSelectionChanged$3\n*L\n293#1:1848,2\n*E\n"})
/* loaded from: classes9.dex */
public final class e0 extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $newSelection;
    final /* synthetic */ ThumbLineLayoutManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e0(ThumbLineLayoutManager thumbLineLayoutManager, int i) {
        super(0);
        this.this$0 = thumbLineLayoutManager;
        this.$newSelection = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        int i = this.$newSelection;
        for (ThumbLineLayoutManager.e eVar : CollectionsKt.toList(this.this$0.p)) {
            eVar.onSelectionChanged(i);
        }
    }
}
