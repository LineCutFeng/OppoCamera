package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.gallery.basebiz.widget.GestureType;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SuperTextSelectionLayout.kt */
/* loaded from: classes8.dex */
public final class kjl extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.BooleanRef $ans;
    final /* synthetic */ MotionEvent $event;
    final /* synthetic */ GestureType $gestureType;
    final /* synthetic */ SuperTextSelectionLayout this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kjl(GestureType gestureType, SuperTextSelectionLayout superTextSelectionLayout, MotionEvent motionEvent, Ref.BooleanRef booleanRef) {
        super(0);
        this.$gestureType = gestureType;
        this.this$0 = superTextSelectionLayout;
        this.$event = motionEvent;
        this.$ans = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processEventWithGestureType type=" + this.$gestureType + " isSelectedText=" + this.this$0.b() + " touchOnText=" + this.this$0.g(this.$event) + " touchOnSelectedText=" + this.this$0.f(this.$event) + " ans=" + this.$ans.element + " action=" + MotionEvent.actionToString(this.$event.getAction());
    }
}
