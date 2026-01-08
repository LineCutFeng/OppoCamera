package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.scrollview.COUINestedScrollView;
import com.oplus.gallery.business_lib.ui.dialog.SpringFestivalWatermarkGuideFragment;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class l8d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6658a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l8d(int i, Object obj, Object obj2) {
        this.f6658a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6658a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                n8d n8d = (n8d) obj2;
                HashMap hashMap = (HashMap) obj;
                Intrinsics.checkNotNullParameter(n8d, "this$0");
                Intrinsics.checkNotNullParameter(hashMap, "$resultMap");
                gxc.m(n8d, "result_success", hashMap, null, false, 12);
                return;
            default:
                COUINestedScrollView cOUINestedScrollView = (COUINestedScrollView) obj2;
                View view = (View) obj;
                int i2 = SpringFestivalWatermarkGuideFragment.G;
                Intrinsics.checkNotNullParameter(cOUINestedScrollView, "$this_apply");
                Intrinsics.checkNotNullParameter(view, "$divider");
                if (cOUINestedScrollView.canScrollVertically(1)) {
                    view.setVisibility(0);
                    return;
                } else {
                    view.setVisibility(4);
                    return;
                }
        }
    }
}
