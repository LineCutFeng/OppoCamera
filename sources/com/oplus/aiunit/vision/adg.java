package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class adg extends FunctionReferenceImpl implements Function2<Integer, MotionEvent, Boolean> {
    public adg(Object obj) {
        super(2, obj, PhotoMenuSection.class, "onSlotTouchWhileHalfImmersive", "onSlotTouchWhileHalfImmersive(ILandroid/view/MotionEvent;)Z", 0);
    }

    public final Boolean invoke(int i, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "p1");
        PhotoMenuSection photoMenuSection = (PhotoMenuSection) this.receiver;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = i == photoMenuSection.W();
        Boolean value = photoMenuSection.D().I().m.getValue();
        Boolean bool = Boolean.TRUE;
        boolean areEqual = Intrinsics.areEqual(value, bool);
        if (z3 && !areEqual && !Intrinsics.areEqual(photoMenuSection.D().S().U.getValue(), bool)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                photoMenuSection.l = new Pair<>(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()));
            } else if (action == 2) {
                float abs = Math.abs(photoMenuSection.l.getFirst().floatValue() - motionEvent.getX());
                float f = (float) photoMenuSection.t;
                if ((abs > f || Math.abs(photoMenuSection.l.getSecond().floatValue() - motionEvent.getY()) > f) && !Intrinsics.areEqual(photoMenuSection.D().M().f.getValue(), bool)) {
                    PhotoPageManagementViewModel.n(photoMenuSection.D().S(), true, null, 6);
                    z = true;
                }
            }
            z2 = z;
        }
        return Boolean.valueOf(z2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
        return invoke(num.intValue(), motionEvent);
    }
}
