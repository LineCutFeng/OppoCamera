package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseBannerHelper.kt */
/* loaded from: classes8.dex */
public final class s53 extends Lambda implements Function1<SharedPreferences.Editor, Unit> {
    final /* synthetic */ int $ignoreCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s53(int i) {
        super(1);
        this.$ignoreCount = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SharedPreferences.Editor editor) {
        invoke(editor);
        return Unit.INSTANCE;
    }

    public final void invoke(SharedPreferences.Editor editor) {
        Intrinsics.checkNotNullParameter(editor, "$this$applyPref");
        editor.putInt("sp_key_card_case_banner_ignore_count", this.$ignoreCount);
        editor.putLong("sp_key_card_case_banner_last_ignore_time", System.currentTimeMillis());
        editor.putBoolean("sp_key_card_case_banner_first_show", false);
    }
}
