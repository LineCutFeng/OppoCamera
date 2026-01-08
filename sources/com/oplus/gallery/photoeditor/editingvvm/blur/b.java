package com.oplus.gallery.photoeditor.editingvvm.blur;

import android.view.View;
import com.oplus.gallery.photoeditor.R$id;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurSection.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;
    final /* synthetic */ View $view;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(View view, int i) {
        super(0);
        this.$view = view;
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onItemUnselected] isCircularId: ");
        sb.append(this.$view.getId() == R$id.picture3d_editor_id_blurring_circular);
        sb.append(", position: ");
        sb.append(this.$position);
        return sb.toString();
    }
}
