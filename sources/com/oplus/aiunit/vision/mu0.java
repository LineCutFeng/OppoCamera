package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.foundation.ui.animation.BaseItemAnimator;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.settingpage.SettingsActivity;
import com.oplus.tbl.exoplayer2.video.CompositingVideoSinkProvider;
import com.oplus.tbl.exoplayer2.video.VideoSink;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class mu0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7333a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mu0(int i, Object obj, Object obj2) {
        this.f7333a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        ViewPropertyAnimator viewPropertyAnimator;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator animate;
        ViewPropertyAnimator animate2;
        int i = this.f7333a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                nu0 nu0 = (nu0) obj2;
                vda vda = (vda) obj;
                nu0.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                dv0 dv0 = nu0.b;
                dv0.getClass();
                Intrinsics.checkNotNullParameter(vda, "multiModalAbility");
                pma pma = dv0.j.f10222a;
                wbd wbd = dv0.f;
                wbd.b = pma;
                wbd.f11633a = vda;
                vda.a(wbd.d);
                wbd.f11633a.c(wbd.e);
                wbd.a();
                yzb.a("AndesPhotosKit", "[setMultiModalRetrieval] " + yzb.f(currentTimeMillis));
                return;
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                BaseItemAnimator baseItemAnimator = (BaseItemAnimator) obj;
                Intrinsics.checkNotNullParameter(arrayList, "$moves");
                Intrinsics.checkNotNullParameter(baseItemAnimator, "this$0");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    BaseItemAnimator.b bVar = (BaseItemAnimator.b) it.next();
                    RecyclerView.ViewHolder viewHolder = bVar.f13998a;
                    baseItemAnimator.getClass();
                    if (viewHolder != null) {
                        view = viewHolder.itemView;
                    } else {
                        view = null;
                    }
                    int i2 = bVar.d - bVar.b;
                    int i3 = bVar.e - bVar.c;
                    if (!(i2 == 0 || view == null || (animate2 = view.animate()) == null)) {
                        animate2.translationX(0.0f);
                    }
                    if (!(i3 == 0 || view == null || (animate = view.animate()) == null)) {
                        animate.translationY(0.0f);
                    }
                    if (view != null) {
                        viewPropertyAnimator = view.animate();
                    } else {
                        viewPropertyAnimator = null;
                    }
                    baseItemAnimator.n.add(viewHolder);
                    if (!(viewPropertyAnimator == null || (duration = viewPropertyAnimator.setDuration(baseItemAnimator.getMoveDuration())) == null || (listener = duration.setListener(new iq1(baseItemAnimator, viewHolder, i2, view, i3, viewPropertyAnimator))) == null)) {
                        listener.start();
                    }
                }
                arrayList.clear();
                baseItemAnimator.f.remove(arrayList);
                return;
            case 2:
                chm chm = (chm) obj2;
                Intrinsics.checkNotNullParameter(chm, "this$0");
                Intrinsics.checkNotNullParameter(obj, "$event");
                chm.f2802a.a(obj);
                return;
            case 3:
                oc6.a((rc6) obj2, (NotificationAction) obj);
                return;
            case 4:
                int i4 = SettingsActivity.SettingFragment.R;
                ((SettingsActivity.b) obj2).d((FragmentActivity) obj);
                return;
            default:
                CompositingVideoSinkProvider.b((CompositingVideoSinkProvider) obj2, (VideoSink.Listener) obj);
                return;
        }
    }
}
