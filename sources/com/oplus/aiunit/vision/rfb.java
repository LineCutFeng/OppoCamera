package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.datatmp.R$string;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: KeywordString.kt */
/* loaded from: classes9.dex */
public final class rfb {

    /* renamed from: a  reason: collision with root package name */
    public static String f9448a;

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String string = context.getResources().getString(R$string.model_search_recommend_recently_added);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        f9448a = string;
    }

    public static void a() {
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String string = context.getResources().getString(R$string.model_search_recommend_recently_added);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        f9448a = string;
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        if (xxb.f(context2)) {
            f9448a = new Regex("\\s+").replace(f9448a, "");
        }
    }
}
