package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import androidx.collection.ArraySetKt;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class hzf extends Lambda implements Function1<MotionEvent, Boolean> {
    final /* synthetic */ tkb $launchParams;
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hzf(PhotoLnSSection photoLnSSection, tkb tkb) {
        super(1);
        this.this$0 = photoLnSSection;
        this.$launchParams = tkb;
    }

    public final Boolean invoke(MotionEvent motionEvent) {
        List<prb> list;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        PhotoLnSSection photoLnSSection = this.this$0;
        tkb tkb = this.$launchParams;
        int i = PhotoLnSSection.F;
        b K = photoLnSSection.D().K();
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        Rect rect = tkb.d;
        K.getClass();
        osb x = b.x(rect, pointF);
        boolean z = true;
        if (x == null) {
            PhotoPagerSection e0 = photoLnSSection.e0();
            if (e0 != null) {
                e0.B = true;
            }
            photoLnSSection.g0().m(TrackHelper.KEY_CANCEL, photoLnSSection.d0().a());
            photoLnSSection.h0("lnsTapLocation == null");
        } else {
            opb opb = tkb.c;
            ppb ppb = opb.b;
            prb a2 = ppb != null ? ppb.a(x) : null;
            if (a2 == null) {
                PhotoPagerSection e02 = photoLnSSection.e0();
                if (e02 != null) {
                    e02.B = true;
                }
                photoLnSSection.g0().m(TrackHelper.KEY_CANCEL, photoLnSSection.d0().a());
                photoLnSSection.h0("item == null");
            } else {
                vmb d0 = photoLnSSection.d0();
                d0.getClass();
                Intrinsics.checkNotNullParameter(a2, "lnSResultItem");
                rqb rqb = d0.f11328a;
                rqb.getClass();
                Intrinsics.checkNotNullParameter(a2, "hitItem");
                List<prb> list2 = rqb.e;
                int indexOf = list2 != null ? list2.indexOf(a2) : -1;
                kg8.i("LnSEffectImpl_Domestic", new gqb(indexOf), 2);
                if (indexOf == -1) {
                    kg8.P("LnSEffectImpl_Domestic", null, hqb.INSTANCE, 2);
                } else {
                    rqb.c(ArraySetKt.arraySetOf(Integer.valueOf(indexOf)));
                }
                if (photoLnSSection.d0().a().size() == 0) {
                    ppb ppb2 = opb.b;
                    if (((ppb2 == null || (list = ppb2.f8597a) == null) ? 0 : list.size()) == 1) {
                        PhotoPagerSection e03 = photoLnSSection.e0();
                        if (e03 != null) {
                            e03.B = true;
                        }
                        photoLnSSection.g0().m(TrackHelper.KEY_CANCEL, photoLnSSection.d0().a());
                        photoLnSSection.h0("has not SelectItem");
                    }
                }
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
