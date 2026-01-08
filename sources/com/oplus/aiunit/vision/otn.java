package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterSection.kt */
/* loaded from: classes10.dex */
public final class otn extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;
    final /* synthetic */ WatermarkMasterSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public otn(int i, WatermarkMasterSection watermarkMasterSection) {
        super(0);
        this.$position = i;
        this.this$0 = watermarkMasterSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        List<T> list;
        StringBuilder sb = new StringBuilder("onRestrictTypeVisibilityChanged: position=");
        sb.append(this.$position);
        sb.append(", size=");
        WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.this$0.B;
        sb.append((watermarkMasterTypeAdapter == null || (list = watermarkMasterTypeAdapter.c) == 0) ? null : Integer.valueOf(list.size()));
        return sb.toString();
    }
}
