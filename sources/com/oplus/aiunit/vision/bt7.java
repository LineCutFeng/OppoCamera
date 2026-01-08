package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackAnimatorHelper.kt */
/* loaded from: classes9.dex */
public final class bt7 {
    @JvmOverloads
    public static final void a(View.OnTouchListener onTouchListener, View view, COUIPressFeedbackHelper cOUIPressFeedbackHelper) {
        Intrinsics.checkNotNullParameter(cOUIPressFeedbackHelper, "<this>");
        kg8.F("FeedbackAnimatorHelper", "COUIPressFeedbackHelper.enablePressFeedback onTouch");
        if (view != null) {
            view.setOnTouchListener(new View.OnTouchListener(onTouchListener, view, cOUIPressFeedbackHelper) { // from class: com.oplus.aiunit.vision.zs7

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ COUIPressFeedbackHelper f13119a;
                public final /* synthetic */ View.OnTouchListener b;
                public final /* synthetic */ View c;

                {
                    this.f13119a = r3;
                    this.b = r1;
                    this.c = r2;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    COUIPressFeedbackHelper cOUIPressFeedbackHelper2 = this.f13119a;
                    Intrinsics.checkNotNullParameter(cOUIPressFeedbackHelper2, "$this_enablePressFeedback");
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        cOUIPressFeedbackHelper2.executeFeedbackAnimator(true);
                    } else if (action == 1 || action == 3) {
                        cOUIPressFeedbackHelper2.executeFeedbackAnimator(false);
                    }
                    View.OnTouchListener onTouchListener2 = this.b;
                    if (onTouchListener2 != null) {
                        return onTouchListener2.onTouch(this.c, motionEvent);
                    }
                    return false;
                }
            });
        }
    }

    public static final void b(COUIPressFeedbackHelper cOUIPressFeedbackHelper, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(cOUIPressFeedbackHelper, "<this>");
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (action == 0) {
            cOUIPressFeedbackHelper.executeFeedbackAnimator(true);
        } else if (action == 1 || action == 3) {
            cOUIPressFeedbackHelper.executeFeedbackAnimator(false);
        }
    }

    public static final void c(xs7 xs7, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(xs7, "<this>");
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (action == 0) {
            xs7.a(true);
        } else if (action == 1 || action == 3) {
            xs7.a(false);
        }
    }

    public static final void d(xs7 xs7, View view) {
        Intrinsics.checkNotNullParameter(xs7, "<this>");
        if (view != null) {
            view.setOnTouchListener(new View.OnTouchListener(view) { // from class: com.oplus.aiunit.vision.at7
                public final /* synthetic */ View b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    Integer num;
                    xs7 xs72 = xs7.this;
                    Intrinsics.checkNotNullParameter(xs72, "$this_enablePressFeedback");
                    if (motionEvent != null) {
                        num = Integer.valueOf(motionEvent.getAction());
                    } else {
                        num = null;
                    }
                    View view3 = this.b;
                    boolean z = true;
                    if (num != null && num.intValue() == 0) {
                        xs72.a(true);
                        kg8.F("FeedbackAnimatorHelper", "PressFeedbackHelper.enablePressFeedback ACTION_DOWN hashcode:" + view3.hashCode());
                    } else {
                        if ((num == null || num.intValue() != 1) && (num == null || num.intValue() != 3)) {
                            z = false;
                        }
                        if (z) {
                            xs72.a(false);
                            kg8.F("FeedbackAnimatorHelper", "PressFeedbackHelper.enablePressFeedback ACTION_UP hashcode:" + view3.hashCode());
                        }
                    }
                    return false;
                }
            });
        }
    }
}
