package com.oplus.gallery.foundation.uikit.responsiveui;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppUiResponder.kt */
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function0<AppUiResponder.b> {
    final /* synthetic */ Boolean $isInFloatingWindow;
    final /* synthetic */ c $observer;
    final /* synthetic */ AppUiResponder this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppUiResponder appUiResponder, Boolean bool, c cVar) {
        super(0);
        this.this$0 = appUiResponder;
        this.$isInFloatingWindow = bool;
        this.$observer = cVar;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T] */
    /* JADX WARN: Type inference failed for: r1v10, types: [T] */
    /* JADX WARN: Type inference failed for: r1v11, types: [T] */
    /* JADX WARN: Type inference failed for: r1v12, types: [T] */
    /* JADX WARN: Type inference failed for: r1v13, types: [T] */
    @Override // kotlin.jvm.functions.Function0
    public final AppUiResponder.b invoke() {
        AppUiResponder appUiResponder = this.this$0;
        AppUiResponder.a(appUiResponder, this.$isInFloatingWindow, appUiResponder.b);
        AppUiResponder.b bVar = this.this$0.h.get(this.$observer);
        if (bVar == null) {
            return null;
        }
        AppUiResponder appUiResponder2 = this.this$0;
        Boolean bool = this.$isInFloatingWindow;
        c cVar = this.$observer;
        AppUiResponder.a(appUiResponder2, bool, bVar);
        qi8.d(cVar + ".onAppUiStateChanged");
        cVar.a(bVar.a());
        qi8.g();
        kg8.e("AppUiResponder", "notifyUiChanged:isFloatingWindow->" + bool + ",name->" + cVar + FileHighlighter.PARAMS_DIVIDER, null);
        qi8.d("AppUiResponder.updateLastUIConfig");
        AppUiResponder.c<Integer> cVar2 = bVar.e;
        cVar2.b = cVar2.f14056a;
        AppUiResponder.c<AppUiResponder.ScreenMode> cVar3 = bVar.g;
        cVar3.b = cVar3.f14056a;
        AppUiResponder.c<Boolean> cVar4 = bVar.i;
        cVar4.b = cVar4.f14056a;
        AppUiResponder.c<Boolean> cVar5 = bVar.h;
        cVar5.b = cVar5.f14056a;
        AppUiResponder.c<Integer> cVar6 = bVar.f14055a;
        cVar6.b = cVar6.f14056a;
        AppUiResponder.c<Integer> cVar7 = bVar.b;
        cVar7.b = cVar7.f14056a;
        AppUiResponder.c<Float> cVar8 = bVar.f;
        cVar8.b = cVar8.f14056a;
        AppUiResponder.c<Integer> cVar9 = bVar.c;
        cVar9.b = cVar9.f14056a;
        AppUiResponder.c<Integer> cVar10 = bVar.d;
        cVar10.b = cVar10.f14056a;
        AppUiResponder.c<Integer> cVar11 = bVar.j;
        cVar11.b = cVar11.f14056a;
        AppUiResponder.c<Integer> cVar12 = bVar.k;
        cVar12.b = cVar12.f14056a;
        qi8.g();
        return bVar;
    }
}
