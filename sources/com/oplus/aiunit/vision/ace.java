package com.oplus.aiunit.vision;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.View;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NoLineClickSpan.kt */
@SourceDebugExtension({"SMAP\nNoLineClickSpan.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoLineClickSpan.kt\ncom/oplus/gallery/standard_lib/ui/view/NoLineClickSpanKt$setNoLineClickableSpan$1$1\n+ 2 OneTouchShareGuideDialog.kt\ncom/oplus/gallery/sharepage/securityshare/widget/OneTouchShareGuideDialog\n*L\n1#1,137:1\n102#2,8:138\n*E\n"})
/* loaded from: classes10.dex */
public final class ace extends xjd {
    public final /* synthetic */ bce b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ace(ColorStateList colorStateList, bce bce) {
        super(colorStateList);
        this.b = bce;
        Intrinsics.checkNotNull(colorStateList);
    }

    @Override // com.oplus.aiunit.vision.xjd, android.text.style.ClickableSpan
    public final void onClick(View view) {
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Intent intent = new Intent("com.oplus.pantaconnect.action.NFC.SETTINGS");
        intent.setFlags(268435456);
        bce bce = this.b;
        try {
            Result.Companion companion = Result.Companion;
            bce.f2308a.startActivity(intent);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.o("OneTouchShareGuideDialog", "gotoOneTouchNFCSettings, failed!", r1);
        }
    }
}
