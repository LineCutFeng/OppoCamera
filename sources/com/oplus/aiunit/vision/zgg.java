package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class zgg extends Lambda implements Function2<Integer, MotionEvent, Unit> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("uninterruptedSlotTouchListener slot="), this.$slot, " action_up, stop play olive.");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zgg(PhotoOliveSection photoOliveSection) {
        super(2);
        this.this$0 = photoOliveSection;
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
            PhotoOliveSection photoOliveSection = this.this$0;
            photoOliveSection.f = false;
            photoOliveSection.m = false;
            photoOliveSection.D().M().t(this.this$0.f);
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            PhotoOliveSection photoOliveSection2 = this.this$0;
            photoOliveSection2.m = true;
            if (photoOliveSection2.f) {
                photoOliveSection2.D().M().x();
                kg8.i("PhotoOliveSection", new a(i), 2);
            }
            PhotoOliveSection photoOliveSection3 = this.this$0;
            photoOliveSection3.f = false;
            photoOliveSection3.D().M().t(this.this$0.f);
        }
    }
}
