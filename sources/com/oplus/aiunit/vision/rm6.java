package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import com.coui.appcompat.state.DrawableStateProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorMusicTrackBeatUIController.kt */
/* loaded from: classes11.dex */
public final class rm6 extends Lambda implements Function0<ColorStateList> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rm6(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ColorStateList invoke() {
        return new ColorStateList(new int[][]{new int[]{DrawableStateProxy.STATE_SELECTED}, new int[]{-16842913}}, new int[]{e0m.a(this.$context), -1});
    }
}
