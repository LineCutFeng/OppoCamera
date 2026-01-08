package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAiIDPhotoBeautyUIController.kt */
/* loaded from: classes10.dex */
public final class ec6 extends Lambda implements Function0<String> {
    final /* synthetic */ BeautyEntry $beautyEntry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ec6(BeautyEntry beautyEntry) {
        super(0);
        this.$beautyEntry = beautyEntry;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateEntryValue otherBeautyProgress:");
        BeautyEntry beautyEntry = this.$beautyEntry;
        Integer num = null;
        sb.append(beautyEntry != null ? Integer.valueOf(beautyEntry.j) : null);
        sb.append(" currentLevel ");
        BeautyEntry beautyEntry2 = this.$beautyEntry;
        if (beautyEntry2 != null) {
            num = Integer.valueOf(beautyEntry2.k);
        }
        sb.append(num);
        return sb.toString();
    }
}
