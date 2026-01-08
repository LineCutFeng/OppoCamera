package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.AdapterView;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class zd0 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12943a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zd0(int i, Object obj, Object obj2) {
        this.f12943a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = this.f12943a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                de0 de0 = (de0) obj2;
                COUIPopupListWindow cOUIPopupListWindow = (COUIPopupListWindow) obj;
                Intrinsics.checkNotNullParameter(de0, "this$0");
                Intrinsics.checkNotNullParameter(cOUIPopupListWindow, "$this_apply");
                if (!e8k.g()) {
                    if (i == 0) {
                        de0.b();
                    } else if (i != 1) {
                        de0.getClass();
                    } else {
                        de0.c.T();
                    }
                    de0.b.postDelayed(new f53(cOUIPopupListWindow, 3), 50);
                    return;
                }
                return;
            default:
                Function2 function2 = (Function2) obj2;
                List list = (List) obj;
                Intrinsics.checkNotNullParameter(function2, "$onItemClick");
                Intrinsics.checkNotNullParameter(list, "$items");
                function2.invoke(Integer.valueOf(i), list.get(i));
                return;
        }
    }
}
