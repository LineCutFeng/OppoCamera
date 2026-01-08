package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplusos.vfxsdk.doodleengine.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeToolkitColorPicker.kt */
/* loaded from: classes4.dex */
public final class s75 extends Lambda implements Function0<Integer> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s75(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(((this.$context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_seekbar_popup_size) / 2) - this.$context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_seekbar_padding)) - (this.$context.getResources().getDimensionPixelSize(R$dimen.de_toolkit_seekbar_thumb_size) / 2));
    }
}
