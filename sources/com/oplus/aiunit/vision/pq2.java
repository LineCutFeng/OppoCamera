package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPagerSection.kt */
/* loaded from: classes8.dex */
public final class pq2 extends Lambda implements Function2<Integer, MotionEvent, Boolean> {
    final /* synthetic */ CShotPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pq2(CShotPagerSection cShotPagerSection) {
        super(2);
        this.this$0 = cShotPagerSection;
    }

    public final Boolean invoke(int i, MotionEvent motionEvent) {
        d k;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        CShotPagerSection cShotPagerSection = this.this$0;
        cShotPagerSection.getClass();
        int action = motionEvent.getAction() & 255;
        if ((action == 1 || action == 3) && cShotPagerSection.q) {
            PhotoPager photoPager = cShotPagerSection.e;
            if (!(photoPager == null || (k = photoPager.k(i)) == null)) {
                Object obj = k.g;
                hq2 hq2 = null;
                d.C0756d dVar = obj instanceof d.C0756d ? (d.C0756d) obj : null;
                if (dVar != null) {
                    hq2 = dVar.d;
                }
                if (hq2 != null) {
                    hq2.b.setVisibility(0);
                }
                gwk gwk = k.e;
                gwk.l = false;
                gwk.i = true;
                ky8 ky8 = k.e().m;
                float floatValue = ky8.G.invoke().floatValue();
                ky8.f(floatValue, floatValue, 0.0f, 0.0f);
                View view = cShotPagerSection.d;
                sye sye = cShotPagerSection.t;
                if (view != null) {
                    view.removeCallbacks(sye);
                }
                View view2 = cShotPagerSection.d;
                if (view2 != null) {
                    view2.postDelayed(sye, 300);
                }
            }
            cShotPagerSection.q = false;
        }
        return Boolean.FALSE;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
        return invoke(num.intValue(), motionEvent);
    }
}
