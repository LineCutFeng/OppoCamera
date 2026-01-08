package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class pll implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8559a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ pll(Function1 function1, int i) {
        this.f8559a = i;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f8559a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            default:
                return WatermarkMasterStyle.getContainsElementIdTextElements$lambda$14$lambda$13(function1, obj);
        }
    }
}
