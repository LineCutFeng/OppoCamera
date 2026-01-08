package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFragment.kt */
/* loaded from: classes9.dex */
public final class jsf extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jsf(PhotoFragment photoFragment) {
        super(0);
        this.this$0 = photoFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        String str;
        h2h a0 = this.this$0.B0().a0();
        InvokeFrom value = a0.c.J().e.getValue();
        if (value == null || (str = value.b) == null) {
            str = "";
        }
        Intrinsics.checkNotNullParameter(str, "fromPage");
        if (!ArraysKt.contains((String[]) a0.f.getValue(), str)) {
            kg8.i("PhotoTrackViewModel", new m2h(str), 2);
        } else {
            ynm.c(kom.b, "2006007069", "2006007", null, false, new n2h(a0, str), 12);
        }
    }
}
