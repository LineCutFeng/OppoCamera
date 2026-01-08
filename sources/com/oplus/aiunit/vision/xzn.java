package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.AdapterView;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.i;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class xzn implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zzn f12337a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ xzn(zzn zzn, i iVar) {
        this.f12337a = zzn;
        this.b = iVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        zzn zzn = this.f12337a;
        Intrinsics.checkNotNullParameter(zzn, "this$0");
        boolean z = zzn.f13203a.get(i).d;
        ArrayList<dxc> arrayList = zzn.f13203a;
        Function2 function2 = this.b;
        if (z) {
            if (function2 != null) {
                Integer valueOf = Integer.valueOf(i);
                dxc dxc = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(dxc, "get(...)");
                function2.invoke(valueOf, dxc);
            }
            zzn.dismiss();
        } else if (function2 != null) {
            Integer valueOf2 = Integer.valueOf(i);
            dxc dxc2 = arrayList.get(i);
            Intrinsics.checkNotNullExpressionValue(dxc2, "get(...)");
            function2.invoke(valueOf2, dxc2);
        }
    }
}
