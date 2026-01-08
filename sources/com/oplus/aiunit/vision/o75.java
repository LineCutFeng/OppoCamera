package com.oplus.aiunit.vision;

import android.graphics.Color;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeToolkitColorPicker.kt */
/* loaded from: classes4.dex */
public final class o75 extends Lambda implements Function2<Integer, Boolean, Unit> {
    final /* synthetic */ DeToolkitColorPicker this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o75(DeToolkitColorPicker deToolkitColorPicker) {
        super(2);
        this.this$0 = deToolkitColorPicker;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
        invoke(num.intValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, boolean z) {
        Integer num;
        DeToolkitColorPicker deToolkitColorPicker = this.this$0;
        Integer num2 = deToolkitColorPicker.d;
        if (num2 != null) {
            Intrinsics.checkNotNull(num2);
            num = Integer.valueOf(ijm.a(i, Color.alpha(num2.intValue())));
        } else {
            num = Integer.valueOf(i);
        }
        deToolkitColorPicker.d = num;
        this.this$0.g();
        this.this$0.h();
        this.this$0.j();
        this.this$0.f();
    }
}
