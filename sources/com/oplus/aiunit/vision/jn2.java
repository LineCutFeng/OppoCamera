package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.cshot_page.ui.section.CShotContainerSection;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotContainerSection.kt */
/* loaded from: classes8.dex */
public final class jn2 extends Lambda implements Function1<MotionEvent, Unit> {
    final /* synthetic */ CShotContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jn2(CShotContainerSection cShotContainerSection) {
        super(1);
        this.this$0 = cShotContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MotionEvent motionEvent) {
        invoke(motionEvent);
        return Unit.INSTANCE;
    }

    public final void invoke(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        CShotContainerSection cShotContainerSection = this.this$0;
        Rect rect = CShotContainerSection.e;
        CShotPagerSection W = cShotContainerSection.W();
        if (W != null) {
            boolean z = motionEvent.getAction() != 0;
            PhotoPager photoPager = W.e;
            if (photoPager != null) {
                photoPager.setUserInputEnabled(z);
            }
        }
    }
}
