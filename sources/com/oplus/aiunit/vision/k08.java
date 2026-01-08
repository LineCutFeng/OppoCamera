package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.ViewGroup;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class k08 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6108a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k08(int i, Object obj, Object obj2, Object obj3) {
        this.f6108a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6108a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                FilterSelector filterSelector = (FilterSelector) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                AppUiResponder.b bVar = (AppUiResponder.b) obj;
                Intrinsics.checkNotNullParameter(filterSelector, "this$0");
                Intrinsics.checkNotNullParameter(viewGroup, "$container");
                Intrinsics.checkNotNullParameter(bVar, "$appUiConfig");
                filterSelector.n(viewGroup, bVar);
                if (bVar.e.b()) {
                    filterSelector.o.cancel();
                    return;
                }
                return;
            case 1:
                Bitmap bitmap = (Bitmap) obj3;
                kyl kyl = (kyl) obj2;
                ie7 ie7 = (ie7) obj;
                Intrinsics.checkNotNullParameter(kyl, "this$0");
                Intrinsics.checkNotNullParameter(ie7, "$callback");
                if (bitmap == null || bitmap.isRecycled()) {
                    ie7.a(false, true);
                    return;
                }
                r52 r52 = new r52(bitmap, false);
                r52.load();
                Job unused = BuildersKt__Builders_commonKt.launch$default(kyl, tfj.i(Dispatchers.INSTANCE), null, new oyl(kyl, r52, ie7, null), 2, null);
                return;
            default:
                vhl vhl = (vhl) obj3;
                PointF pointF = (PointF) obj2;
                Ref.IntRef intRef = (Ref.IntRef) obj;
                Intrinsics.checkNotNullParameter(vhl, "this$0");
                Intrinsics.checkNotNullParameter(pointF, "$point");
                Intrinsics.checkNotNullParameter(intRef, "$moveIndex");
                vhl.b.o(pointF.x, intRef.element);
                return;
        }
    }
}
