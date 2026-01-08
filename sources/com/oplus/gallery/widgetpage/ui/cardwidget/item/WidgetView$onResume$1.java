package com.oplus.gallery.widgetpage.ui.cardwidget.item;

import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.k3o;
import com.oplus.aiunit.vision.kg8;
import kotlin.Metadata;

/* compiled from: WidgetView.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/widgetpage/ui/cardwidget/item/WidgetView$onResume$1", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/k3o;", "widgetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class WidgetView$onResume$1 implements Observer<k3o> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WidgetView f15924a;

    public WidgetView$onResume$1(WidgetView widgetView) {
        this.f15924a = widgetView;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(k3o k3o) {
        k3o k3o2 = k3o;
        StringBuilder sb = new StringBuilder("onChanged: onResume: ");
        WidgetView widgetView = this.f15924a;
        sb.append(widgetView.f15922a);
        sb.append(' ');
        sb.append(k3o2);
        kg8.e("WidgetView", sb.toString(), null);
        if (k3o2 != null) {
            WidgetView.a(widgetView, k3o2);
            widgetView.b.e.removeObserver(this);
        }
    }
}
