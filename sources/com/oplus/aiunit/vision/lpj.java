package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import com.oplus.aiunit.vision.a7l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NoLineClickSpan.kt */
@SourceDebugExtension({"SMAP\nNoLineClickSpan.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoLineClickSpan.kt\ncom/oplus/gallery/standard_lib/ui/view/NoLineClickSpanKt$setNoLineClickableSpan$1$1\n+ 2 SecurityShareSettingDialog.kt\ncom/oplus/gallery/sharepage/securityshare/widget/SecurityShareSettingDialog\n*L\n1#1,137:1\n144#2,6:138\n*E\n"})
/* loaded from: classes10.dex */
public final class lpj extends xjd {
    public final /* synthetic */ Context b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lpj(ColorStateList colorStateList, Context context) {
        super(colorStateList);
        this.b = context;
        Intrinsics.checkNotNull(colorStateList);
    }

    @Override // com.oplus.aiunit.vision.xjd, android.text.style.ClickableSpan
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        new a7l.a((Object) this.b, new Bundle(), new pkh("router://setting/settings_activity"), (Integer) null, (Bundle) null, true, false, (Function1) null, 472).a();
    }
}
