package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DetailsPanelAttrsUtils.kt */
@SourceDebugExtension({"SMAP\nDetailsPanelAttrsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailsPanelAttrsUtils.kt\ncom/oplus/gallery/photo_page/ui/section/details/DetailsPanelAttrsUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
/* loaded from: classes9.dex */
public final class yf5 {
    @JvmStatic
    public static final void a(Context context, AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{i});
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            try {
                Integer.valueOf(obtainStyledAttributes.getResourceId(0, 0)).intValue();
            } catch (Resources.NotFoundException e) {
                kg8.m("DetailsPanelAttrsUtils", 3, e, xf5.INSTANCE);
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
