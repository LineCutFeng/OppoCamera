package com.oplus.aiunit.vision;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.a0;
import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class rqf extends Lambda implements Function2<Integer, MotionEvent, Boolean> {
    final /* synthetic */ PhotoDetailsPanelSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rqf(PhotoDetailsPanelSection photoDetailsPanelSection) {
        super(2);
        this.this$0 = photoDetailsPanelSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
        return invoke(num.intValue(), motionEvent);
    }

    public final Boolean invoke(int i, MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        cla<PageArch, PageViewModel> cla;
        PhotoFragment photoFragment;
        cla<PageArch, PageViewModel> cla2;
        PhotoFragment photoFragment2;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        gqf b0 = PhotoDetailsPanelSection.b0(this.this$0);
        boolean z = false;
        if (b0 != null) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            if (bi8.Q()) {
                kg8.c("PhotoDetailsPanelTouchEventHandler", 5, new bqf(i, motionEvent, b0));
            }
            int action = motionEvent.getAction();
            Function0<Boolean> function0 = b0.c;
            if (action == 0) {
                b0.h = motionEvent;
                b0.n = false;
                b0.o = false;
                b0.p = false;
                b0.q = false;
                b0.t = false;
                b0.u = false;
                boolean booleanValue = function0.invoke().booleanValue();
                PhotoPagerSection photoPagerSection = b0.b;
                if (!booleanValue && photoPagerSection != null && (cla2 = photoPagerSection.f13946a) != 0 && (photoFragment2 = (PhotoFragment) cla2.w1()) != null && !photoFragment2.d.f14017a.b.b() && !photoFragment2.i2() && !photoFragment2.o1()) {
                    int intValue = photoFragment2.k().b.f14056a.intValue();
                    int M1 = photoFragment2.M1(true);
                    int i1 = photoFragment2.i1(true);
                    if (bi8.Q()) {
                        kg8.c("PhotoDetailsPanelTouchEventHandler", 3, new eqf(motionEvent, intValue, M1, i1));
                    }
                    if (motionEvent.getY() > ((float) (intValue - i1))) {
                        b0.t = true;
                        kg8.c("PhotoDetailsPanelTouchEventHandler", 3, fqf.INSTANCE);
                    }
                }
                if (!(!function0.invoke().booleanValue() || photoPagerSection == null || (cla = photoPagerSection.f13946a) == 0 || (photoFragment = (PhotoFragment) cla.w1()) == null)) {
                    int B = photoFragment.B(true);
                    if (bi8.Q()) {
                        kg8.c("PhotoDetailsPanelTouchEventHandler", 3, new cqf(motionEvent, B));
                    }
                    if (motionEvent.getRawY() <= ((float) B)) {
                        b0.u = true;
                        kg8.c("PhotoDetailsPanelTouchEventHandler", 3, dqf.INSTANCE);
                    }
                }
            }
            int action2 = motionEvent.getAction();
            Function1<? super a0, Boolean> function1 = b0.d;
            if (action2 == 1 || motionEvent.getAction() == 3) {
                if (b0.g) {
                    function1.invoke(a0.b.f14446a);
                }
                b0.h = null;
                b0.g = false;
            }
            if (motionEvent.getAction() == 2 && b0.g && (motionEvent2 = b0.h) != null) {
                function1.invoke(new a0.c(motionEvent2, motionEvent));
            }
            if (!b0.g) {
                if (function0.invoke().booleanValue()) {
                    if (motionEvent.getAction() == 0) {
                        b0.n = false;
                        b0.o = false;
                        b0.p = false;
                        b0.q = false;
                    }
                    ((GestureDetector) b0.v.getValue()).onTouchEvent(motionEvent);
                    if (bi8.Q()) {
                        kg8.c("PhotoDetailsPanelTouchEventHandler", 5, new aqf(b0));
                    }
                    if (!b0.o) {
                        int action3 = motionEvent.getAction();
                        ypf ypf = b0.j;
                        zpf zpf = b0.k;
                        if (action3 == 1 || motionEvent.getAction() == 3) {
                            if (b0.q && !b0.u) {
                                ypf.invoke((ypf) z.b.f14451a);
                            }
                            if (b0.p) {
                                zpf.invoke((zpf) a0.b.f14446a);
                            }
                        } else if (b0.p) {
                            if (b0.l == null) {
                                b0.l = motionEvent;
                            }
                            MotionEvent motionEvent3 = b0.l;
                            if (motionEvent3 != null) {
                                zpf.invoke((zpf) new a0.c(motionEvent3, motionEvent)).booleanValue();
                            }
                        } else if (b0.q) {
                            if (!b0.u) {
                                if (b0.m == null) {
                                    b0.m = motionEvent;
                                }
                                MotionEvent motionEvent4 = b0.m;
                                if (motionEvent4 != null) {
                                    ypf.invoke((ypf) new z.c(motionEvent4, motionEvent)).booleanValue();
                                }
                            }
                        }
                    }
                }
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
