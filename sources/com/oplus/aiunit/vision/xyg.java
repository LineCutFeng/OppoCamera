package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSuperTextSection.kt */
/* loaded from: classes9.dex */
public final class xyg extends Lambda implements Function2<Integer, MotionEvent, Unit> {
    final /* synthetic */ PhotoSuperTextSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xyg(PhotoSuperTextSection photoSuperTextSection) {
        super(2);
        this.this$0 = photoSuperTextSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, MotionEvent motionEvent) {
        invoke(num.intValue(), motionEvent);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bd2.g((MutableLiveData) this.this$0.D().Z().d.getValue(), Boolean.FALSE);
        }
    }
}
