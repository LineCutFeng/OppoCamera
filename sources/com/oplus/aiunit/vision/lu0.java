package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.foundation.ui.animation.BaseItemAnimator;
import com.oplus.gallery.foundation.ui.animation.a;
import com.oplus.gallery.foundation.ui.animation.b;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class lu0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6920a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lu0(int i, Object obj, Object obj2) {
        this.f6920a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        int i = this.f6920a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                nu0 nu0 = (nu0) obj2;
                m5a m5a = (m5a) obj;
                nu0.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                dv0 dv0 = nu0.b;
                dv0.getClass();
                Intrinsics.checkNotNullParameter(m5a, "captionAbility");
                pma pma = dv0.j.f10222a;
                q03 q03 = dv0.h;
                q03.getClass();
                Intrinsics.checkNotNullParameter(m5a, "captionAbility");
                boolean m = m5a.m();
                q03.d = m;
                yzb.a("CaptionEngineProxy", "initEngine, isInit:" + m);
                if (q03.d) {
                    q03.f8765a = m5a;
                    q03.b = pma;
                }
                q03.b();
                yzb.a("AndesPhotosKit", "[setCaptionRetrieval] " + yzb.f(currentTimeMillis));
                return;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                BaseItemAnimator baseItemAnimator = (BaseItemAnimator) obj;
                Intrinsics.checkNotNullParameter(arrayList, "$changes");
                Intrinsics.checkNotNullParameter(baseItemAnimator, "this$0");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    BaseItemAnimator.a aVar = (BaseItemAnimator.a) it.next();
                    Intrinsics.checkNotNull(aVar);
                    baseItemAnimator.getClass();
                    Intrinsics.checkNotNullParameter(aVar, "changeInfo");
                    RecyclerView.ViewHolder viewHolder = aVar.f13997a;
                    View view2 = null;
                    if (viewHolder != null) {
                        view = viewHolder.itemView;
                    } else {
                        view = null;
                    }
                    RecyclerView.ViewHolder viewHolder2 = aVar.b;
                    if (viewHolder2 != null) {
                        view2 = viewHolder2.itemView;
                    }
                    ArrayList<RecyclerView.ViewHolder> arrayList2 = baseItemAnimator.p;
                    if (view != null) {
                        ViewPropertyAnimator duration = view.animate().setDuration(baseItemAnimator.getChangeDuration());
                        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                        arrayList2.add(aVar.f13997a);
                        duration.translationX(((float) aVar.e) - ((float) aVar.c));
                        duration.translationY(((float) aVar.f) - ((float) aVar.d));
                        duration.alpha(0.0f).setListener(new a(baseItemAnimator, aVar, duration, view)).start();
                    }
                    if (view2 != null) {
                        ViewPropertyAnimator animate = view2.animate();
                        arrayList2.add(aVar.b);
                        animate.translationX(0.0f).translationY(0.0f).setDuration(baseItemAnimator.getChangeDuration()).alpha(1.0f).setListener(new b(baseItemAnimator, aVar, animate, view2)).start();
                    }
                }
                arrayList.clear();
                baseItemAnimator.g.remove(arrayList);
                return;
            default:
                WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = (WatermarkPersonalizedEditSection) obj2;
                View view3 = (View) obj;
                int i2 = WatermarkPersonalizedEditSection.i1;
                Intrinsics.checkNotNullParameter(watermarkPersonalizedEditSection, "this$0");
                watermarkPersonalizedEditSection.R0(new RectF(new Rect(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom())));
                return;
        }
    }
}
