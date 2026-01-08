package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotScratch.kt */
/* loaded from: classes10.dex */
public final class qxk extends Lambda implements Function1<axk, Boolean> {
    final /* synthetic */ axk $newHolder;
    final /* synthetic */ e this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qxk(axk axk, e eVar) {
        super(1);
        this.$newHolder = axk;
        this.this$0 = eVar;
    }

    public final Boolean invoke(axk axk) {
        Intrinsics.checkNotNullParameter(axk, "slotHolder");
        Boolean valueOf = Boolean.valueOf(axk.u() == this.$newHolder.u() && !Intrinsics.areEqual(this.$newHolder, axk));
        e eVar = this.this$0;
        if (valueOf.booleanValue()) {
            eVar.d("", axk);
        }
        return valueOf;
    }
}
