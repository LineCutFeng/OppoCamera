package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLayoutManager.kt */
/* loaded from: classes9.dex */
public final class w3m extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isForceUpdate;
    final /* synthetic */ int $newSelection;
    final /* synthetic */ View $newSelectionView;
    final /* synthetic */ String $reason;
    final /* synthetic */ ThumbLineLayoutManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w3m(ThumbLineLayoutManager thumbLineLayoutManager, int i, View view, boolean z, String str) {
        super(0);
        this.this$0 = thumbLineLayoutManager;
        this.$newSelection = i;
        this.$newSelectionView = view;
        this.$isForceUpdate = z;
        this.$reason = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateAndDispatchSelectionChanged] selection=[" + this.this$0.c + " --> " + this.$newSelection + "], selectionView=[" + this.this$0.o + " --> " + this.$newSelectionView + "], isForceUpdate=" + this.$isForceUpdate + ", isSelectionLocked=" + this.this$0.d + ", reason=" + this.$reason;
    }
}
