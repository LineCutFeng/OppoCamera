package com.oplus.aiunit.vision;

import android.view.View;
import com.coloros.gallery3d.app.tab.TabFragment;
import com.coloros.gallery3d.app.tab.TabFragmentAdapter;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class cql implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2957a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cql(Object obj, int i) {
        this.f2957a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj;
        Boolean bool;
        boolean z;
        int i = this.f2957a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                TabFragment tabFragment = (TabFragment) obj2;
                int i2 = TabFragment.f1;
                Intrinsics.checkNotNullParameter(tabFragment, "this$0");
                TabFragmentAdapter tabFragmentAdapter = null;
                if (view != null) {
                    obj = view.getTag();
                } else {
                    obj = null;
                }
                if (obj instanceof Boolean) {
                    bool = (Boolean) obj;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = false;
                }
                if (z) {
                    TabFragmentAdapter tabFragmentAdapter2 = tabFragment.h0;
                    if (tabFragmentAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
                    } else {
                        tabFragmentAdapter = tabFragmentAdapter2;
                    }
                    TemplateFragment z2 = tabFragmentAdapter.z(tabFragment.w0);
                    if (z2 != null) {
                        z2.m0();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((hqk) obj2).a();
                return;
        }
    }
}
