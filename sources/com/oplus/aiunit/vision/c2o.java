package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.widgetpage.R$integer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WidgetConstants.kt */
/* loaded from: classes11.dex */
public final class c2o {

    /* renamed from: a  reason: collision with root package name */
    public static final int f2628a;
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;

    static {
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        f2628a = context.getResources().getInteger(R$integer.type_widget_choice_2x2);
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        b = context3.getResources().getInteger(R$integer.type_widget_choice_4x2);
        Context context4 = zt4.f13129a;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        c = context4.getResources().getInteger(R$integer.type_widget_choice_4x4);
        Context context5 = zt4.f13129a;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context5 = null;
        }
        d = context5.getResources().getInteger(R$integer.type_widget_custom_2x2);
        Context context6 = zt4.f13129a;
        if (context6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context6 = null;
        }
        e = context6.getResources().getInteger(R$integer.type_widget_custom_4x2);
        Context context7 = zt4.f13129a;
        if (context7 != null) {
            context2 = context7;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        f = context2.getResources().getInteger(R$integer.type_widget_custom_4x4);
    }
}
