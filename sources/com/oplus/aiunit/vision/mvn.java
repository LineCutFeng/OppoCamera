package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class mvn extends Lambda implements Function0<String> {
    final /* synthetic */ ItemStatus $status;
    final /* synthetic */ String $styleId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mvn(String str, ItemStatus itemStatus) {
        super(0);
        this.$styleId = str;
        this.$status = itemStatus;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onStyleMaskClick] styleId:" + this.$styleId + ", status:" + this.$status.name();
    }
}
