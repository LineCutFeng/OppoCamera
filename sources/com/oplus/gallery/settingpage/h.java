package com.oplus.gallery.settingpage;

import android.content.Context;
import com.oplus.aiunit.vision.bxh;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: InformationShareWithFunctionDetailActivity.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class h extends AdaptedFunctionReference implements Function2<Context, Integer, String> {
    public h(Object obj) {
        super(2, obj, bxh.class, "getTokenSummary", "getTokenSummary(Landroid/content/Context;ILjava/lang/Integer;)Ljava/lang/String;", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ String invoke(Context context, Integer num) {
        return invoke(context, num.intValue());
    }

    public final String invoke(Context context, int i) {
        bxh bxh = (bxh) this.receiver;
        return bxh.g(i, context, null);
    }
}
