package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.s2o;
import com.oplus.gallery.widgetpage.ui.cardwidget.item.WidgetViewModel;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class n3o implements s2o.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f7426a;

    public /* synthetic */ n3o(Function1 function1) {
        this.f7426a = function1;
    }

    @Override // com.oplus.aiunit.vision.s2o.a
    public final void a(Uri uri) {
        Map<Integer, WidgetViewModel.a.C1049a> map = WidgetViewModel.i;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Function1 function1 = this.f7426a;
        if (function1 != null) {
            function1.invoke(uri);
        }
    }
}
