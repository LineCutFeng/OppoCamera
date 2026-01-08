package com.oplus.gallery.foundation.uikit.responsiveui;

import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AppUiResponder.kt */
@SourceDebugExtension({"SMAP\nAppUiResponder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppUiResponder.kt\ncom/oplus/gallery/foundation/uikit/responsiveui/AppUiResponderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,430:1\n1#2:431\n*E\n"})
/* loaded from: classes9.dex */
public final class b {
    public static final void a(AppUiResponder.b bVar, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        AppUiResponder.c<Integer> cVar = bVar.f14055a;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        if (!cVar.b()) {
            cVar = null;
        }
        if (cVar != null) {
            function1.invoke(cVar.f14056a);
        }
    }
}
