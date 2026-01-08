package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import com.oplus.aiunit.vision.pwn;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ pwn $item;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i, pwn pwn) {
        super(0);
        this.$position = i;
        this.$item = pwn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onItemSelected] composition edit item position: " + this.$position + ", itemId:" + this.$item.getViewId();
    }
}
