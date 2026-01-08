package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.AdapterView;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class kxc implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ tae f6509a;
    public final /* synthetic */ List b;
    public final /* synthetic */ mxc c;

    public /* synthetic */ kxc(di0 di0, ArrayList arrayList, mxc mxc) {
        this.f6509a = di0;
        this.b = arrayList;
        this.c = mxc;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        List list = this.b;
        Intrinsics.checkNotNullParameter(list, "$menuList");
        mxc mxc = this.c;
        Intrinsics.checkNotNullParameter(mxc, "this$0");
        tae tae = this.f6509a;
        if (tae != null) {
            tae.a((zwc) list.get(i));
        }
        COUIPopupListWindow cOUIPopupListWindow = mxc.f7367a;
        if (cOUIPopupListWindow != null) {
            if (!cOUIPopupListWindow.isShowing()) {
                cOUIPopupListWindow = null;
            }
            if (cOUIPopupListWindow != null) {
                cOUIPopupListWindow.dismiss();
            }
        }
    }
}
