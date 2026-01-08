package com.oplus.gallery.photo_page.ui.section.castingsection;

import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCastingSection.kt */
/* loaded from: classes9.dex */
public final class f extends Lambda implements Function2<Integer, MotionEvent, Boolean> {
    final /* synthetic */ PhotoCastingSection this$0;

    /* compiled from: PhotoCastingSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $action;
        final /* synthetic */ int $slot;
        final /* synthetic */ PhotoCastingSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, PhotoCastingSection photoCastingSection, int i2) {
            super(0);
            this.$slot = i;
            this.this$0 = photoCastingSection;
            this.$action = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "slotTouchEventListener slot=" + this.$slot + " slideDownState=" + this.this$0.g + " action=" + MotionEvent.actionToString(this.$action);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(PhotoCastingSection photoCastingSection) {
        super(2);
        this.this$0 = photoCastingSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num, MotionEvent motionEvent) {
        return invoke(num.intValue(), motionEvent);
    }

    public final Boolean invoke(int i, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (bi8.l()) {
            kg8.c("PhotoCastingSection", 3, new a(i, this.this$0, action));
        }
        this.this$0.j.onTouchEvent(motionEvent);
        if (action == 0) {
            this.this$0.g = PhotoCastingSection.a.IDLE;
        } else if (action == 1) {
            this.this$0.getClass();
            this.this$0.f = 0.0f;
        }
        return Boolean.FALSE;
    }
}
