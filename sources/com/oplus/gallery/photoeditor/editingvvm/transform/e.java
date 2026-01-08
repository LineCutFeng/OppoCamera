package com.oplus.gallery.photoeditor.editingvvm.transform;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSection.kt */
/* loaded from: classes10.dex */
public final class e extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;
    final /* synthetic */ View $view;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(View view, int i) {
        super(0);
        this.$view = view;
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onItemUnselected] viewId: " + this.$view.getId() + ", position: " + this.$position;
    }
}
