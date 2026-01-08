package com.oplus.gallery.photoeditor.widget;

import com.oplus.aiunit.vision.el7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ el7 $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(el7 el7) {
        super(0);
        this.$item = el7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "OnClick  mainID:" + this.$item.f3741a.f4667a + " , faceID:" + this.$item.f3741a.b;
    }
}
