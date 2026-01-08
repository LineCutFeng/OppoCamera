package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextVM.kt */
/* loaded from: classes10.dex */
public final class myl extends Lambda implements Function0<String> {
    final /* synthetic */ EditableDrawable $doodleDrawable;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public myl(EditableDrawable editableDrawable) {
        super(0);
        this.$doodleDrawable = editableDrawable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[notifyChangeDoodleTextviewFocus] doodleDrawable is null? ");
        sb.append(this.$doodleDrawable == null);
        return sb.toString();
    }
}
