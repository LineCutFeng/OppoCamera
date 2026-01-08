package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSuperTextSection.kt */
/* loaded from: classes9.dex */
public final class vyg extends Lambda implements Function2<Integer, MotionEvent, Boolean> {
    final /* synthetic */ PhotoSuperTextSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vyg(PhotoSuperTextSection photoSuperTextSection) {
        super(2);
        this.this$0 = photoSuperTextSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
        return invoke(num.intValue(), motionEvent);
    }

    public final Boolean invoke(int i, MotionEvent motionEvent) {
        boolean z;
        PhotoSuperTextSection photoSuperTextSection;
        SuperTextSelectionLayout superTextSelectionLayout;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (!e01.n().c() && !this.this$0.Z()) {
            Boolean value = this.this$0.D().K().q.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(this.this$0.D().I().l.getValue(), bool) && (superTextSelectionLayout = (photoSuperTextSection = this.this$0).d) != null) {
                if (motionEvent.getActionMasked() == 0) {
                    Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                    bd2.g((MutableLiveData) photoSuperTextSection.D().Z().d.getValue(), Boolean.valueOf(superTextSelectionLayout.g(motionEvent)));
                }
                z = superTextSelectionLayout.d(motionEvent);
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
