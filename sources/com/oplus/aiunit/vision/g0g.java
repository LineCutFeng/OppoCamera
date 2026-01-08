package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class g0g extends Lambda implements Function2<Integer, MotionEvent, Unit> {
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g0g(PhotoLnSSection photoLnSSection) {
        super(2);
        this.this$0 = photoLnSSection;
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
        if (motionEvent.getAction() == 0) {
            MutableLiveData<Boolean> mutableLiveData = this.this$0.D().K().o;
            Boolean bool = Boolean.FALSE;
            bd2.g(mutableLiveData, bool);
            bd2.g(this.this$0.D().K().p, bool);
        }
        if (motionEvent.getAction() == 1) {
            Job job = this.this$0.k;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.this$0.k = null;
        }
    }
}
