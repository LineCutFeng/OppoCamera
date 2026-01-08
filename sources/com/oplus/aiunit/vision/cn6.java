package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorNotificationDisplayManager.kt */
/* loaded from: classes10.dex */
public final class cn6 extends Lambda implements Function1<Integer, View> {
    final /* synthetic */ Activity $activity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cn6(Activity activity) {
        super(1);
        this.$activity = activity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ View invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final View invoke(int i) {
        View inflate = LayoutInflater.from(this.$activity).inflate(i, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }
}
