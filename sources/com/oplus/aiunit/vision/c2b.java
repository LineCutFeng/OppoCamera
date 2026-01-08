package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.meowai.client.InpaintClient;
import com.oplus.aiunit.vision.p8b;
import com.oplus.gallery.business_lib.saver.SaveStateLiveData;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent;
import com.oplus.gallery.searchpage.SearchActivity;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class c2b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2625a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c2b(Object obj, int i) {
        this.f2625a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2625a;
        Object obj = this.b;
        switch (i) {
            case 0:
                InpaintClient.InternalPaintCallback.a((InpaintClient.InternalPaintCallback) obj);
                return;
            case 1:
                SaveStateLiveData.a((SaveStateLiveData) obj);
                return;
            case 2:
                Function0 function0 = (Function0) obj;
                a.C0684a aVar = a.z;
                Intrinsics.checkNotNullParameter(function0, "$block");
                function0.invoke();
                return;
            case 3:
                BrightenCompareComponent brightenCompareComponent = (BrightenCompareComponent) obj;
                COUIEaseInterpolator cOUIEaseInterpolator = BrightenCompareComponent.l;
                Intrinsics.checkNotNullParameter(brightenCompareComponent, "this$0");
                xd2 xd2 = new xd2(brightenCompareComponent);
                yd2 yd2 = new yd2(brightenCompareComponent);
                View view = brightenCompareComponent.c;
                if (view != null) {
                    if (brightenCompareComponent.j) {
                        xd2.invoke();
                        yd2.invoke();
                        return;
                    }
                    p8b<Float> p8b = brightenCompareComponent.i;
                    if (p8b != null) {
                        p8b.a.a(p8b, new xx0(180, 0, CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f)}).toArray(new Float[0]), null, BrightenCompareComponent.l, null, null, 0.0f, 0.0f, 0, 1002), new c38(), new fd2(xd2, brightenCompareComponent, view), new gd2(view, yd2), null, 48);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                SearchActivity searchActivity = (SearchActivity) obj;
                int[] iArr = SearchActivity.o0;
                while (searchActivity.j() > 2) {
                    searchActivity.b0();
                }
                searchActivity.E.setVisibility(0);
                return;
            default:
                Iterator it = upc.this.f2793a.iterator();
                while (it.hasNext()) {
                    ((rpa) it.next()).U();
                }
                return;
        }
    }
}
