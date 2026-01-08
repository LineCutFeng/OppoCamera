package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.widgetpage.ui.displaylist.WidgetDisplayListFragment;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WidgetDisplayListFragment.kt */
/* loaded from: classes11.dex */
public final class m2o implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WidgetDisplayListFragment f7022a;
    public final /* synthetic */ String[] b;

    public m2o(WidgetDisplayListFragment widgetDisplayListFragment, String[] strArr) {
        this.f7022a = widgetDisplayListFragment;
        this.b = strArr;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        if (z) {
            WidgetDisplayListFragment widgetDisplayListFragment = this.f7022a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(widgetDisplayListFragment), Dispatchers.getIO(), null, new l2o(widgetDisplayListFragment, this.b, null), 2, null);
            return;
        }
        kg8.o("WidgetDisplayListFragment", dl2.a("onFinished: failed, errCode=", i, ", errMsg=", str), null);
    }
}
