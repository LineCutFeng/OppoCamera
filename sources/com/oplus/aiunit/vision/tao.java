package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.cardwidget.util.CardDataTranslaterKt;
import com.oplus.cardwidget.util.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes7.dex */
public final class tao extends Lambda implements Function0<Unit> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ List<String> f10268a;
    final /* synthetic */ Function1<ybo, Unit> b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.ybo, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tao(List<String> list, Function1<? super ybo, Unit> function1) {
        super(0);
        this.f10268a = list;
        this.b = function1;
    }

    public final void a() {
        Logger.INSTANCE.d("Facade.CardClientFacade", Intrinsics.stringPlus("observes ids size is:", Integer.valueOf(this.f10268a.size())));
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str : this.f10268a) {
            String widgetIdByObserver = CardDataTranslaterKt.getWidgetIdByObserver(str);
            if (widgetIdByObserver != null) {
                arrayList.add(widgetIdByObserver);
            }
        }
        ybo ybo = new ybo("", "observe");
        Function1<ybo, Unit> function1 = this.b;
        Bundle bundle = new Bundle();
        ybo.c = bundle;
        bundle.putStringArrayList("observe_card_list", arrayList);
        Intrinsics.stringPlus(Thread.currentThread().getName(), "Facade.CardClientFacade");
        System.currentTimeMillis();
        function1.invoke(ybo);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        a();
        return Unit.INSTANCE;
    }
}
