package com.oplus.gallery.widgetpage.ui.cardwidget.item;

import android.app.Application;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.cc5;
import com.oplus.aiunit.vision.esa;
import com.oplus.aiunit.vision.k3o;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.tya;
import com.oplus.aiunit.vision.w95;
import com.oplus.aiunit.vision.x2o;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.zr2;
import com.oplus.cardwidget.domain.action.CardWidgetAction;
import com.oplus.cardwidget.domain.pack.BaseDataPack;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WidgetView.kt */
/* loaded from: classes11.dex */
public final class WidgetView {

    /* renamed from: a  reason: collision with root package name */
    public final String f15922a;
    public final WidgetViewModel b;

    public WidgetView(Application application, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        this.f15922a = str;
        WidgetViewModel widgetViewModel = new WidgetViewModel(application);
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        widgetViewModel.f15925a = str;
        Bundle bundle = new Bundle();
        bundle.putString("path_str", t1l.K1.e(str).toString());
        Unit unit = Unit.INSTANCE;
        a c = y45.c(bundle, "/Local/WidgetAlbum");
        Intrinsics.checkNotNull(c, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.WidgetModel");
        widgetViewModel.b = (x2o) c;
        this.b = widgetViewModel;
    }

    public static final void a(WidgetView widgetView, k3o k3o) {
        BaseDataPack baseDataPack;
        Unit unit;
        widgetView.getClass();
        String name = k3o.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (Intrinsics.areEqual(name, tya.class.getName())) {
            Intrinsics.checkNotNull(k3o, "null cannot be cast to non-null type com.oplus.gallery.widgetpage.ui.cardwidget.item.ImageWidgetUpdateViewData");
            tya tya = (tya) k3o;
            baseDataPack = new esa(tya.b, tya.c, tya.d, tya.e, tya.f);
        } else if (Intrinsics.areEqual(name, cc5.class.getName())) {
            Intrinsics.checkNotNull(k3o, "null cannot be cast to non-null type com.oplus.gallery.widgetpage.ui.cardwidget.item.DefaultWidgetUpdateViewData");
            cc5 cc5 = (cc5) k3o;
            baseDataPack = new w95(cc5.b, cc5.c);
        } else {
            baseDataPack = null;
        }
        StringBuilder sb = new StringBuilder("postUpdateCommand: widgetCode = ");
        String str = widgetView.f15922a;
        sb.append(str);
        sb.append(", dataPack = ");
        sb.append(baseDataPack);
        kg8.e("WidgetView", sb.toString(), null);
        if (baseDataPack != null) {
            CardWidgetAction.INSTANCE.postUpdateCommand(baseDataPack, str, k3o.f6145a);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.K("WidgetView", "postUpdateCommand: unknown view type", null);
        }
    }

    @MainThread
    public final void b() {
        zr2.e(new StringBuilder("forceUpdate: "), this.f15922a, "WidgetView", null);
        WidgetViewModel widgetViewModel = this.b;
        widgetViewModel.c.setValue(null);
        widgetViewModel.e.observeForever(new Observer<k3o>(this) { // from class: com.oplus.gallery.widgetpage.ui.cardwidget.item.WidgetView$forceUpdate$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ WidgetView f15923a;

            {
                this.f15923a = r1;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(k3o k3o) {
                k3o k3o2 = k3o;
                StringBuilder sb = new StringBuilder("onChanged: forceUpdate: ");
                WidgetView widgetView = this.f15923a;
                sb.append(widgetView.f15922a);
                sb.append(' ');
                sb.append(k3o2);
                kg8.e("WidgetView", sb.toString(), null);
                if (k3o2 != null) {
                    WidgetView.a(widgetView, k3o2);
                    widgetView.b.e.removeObserver(this);
                }
            }
        });
        kg8.e("WidgetViewModel", "forceUpdate: " + widgetViewModel.f15925a, null);
        widgetViewModel.D(true);
    }
}
