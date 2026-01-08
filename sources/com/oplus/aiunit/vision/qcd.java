package com.oplus.aiunit.vision;

import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MultiFunctionSpan.kt */
/* loaded from: classes5.dex */
public final class qcd extends LinkMovementMethod {

    /* renamed from: a  reason: collision with root package name */
    public ibd f8923a;

    public static ibd a(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        boolean z;
        int offsetForHorizontal = textView.getLayout().getOffsetForHorizontal(textView.getLayout().getLineForVertical((int) ((motionEvent.getY() - ((float) textView.getTotalPaddingTop())) + ((float) textView.getScrollY()))), (float) ((int) ((motionEvent.getX() - ((float) textView.getTotalPaddingLeft())) + ((float) textView.getScrollX()))));
        ibd[] ibdArr = (ibd[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ibd.class);
        Intrinsics.checkNotNullExpressionValue(ibdArr, "links");
        if (ibdArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return ibdArr[0];
        }
        return null;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (textView == null || spannable == null || motionEvent == null) {
            return super.onTouchEvent(textView, spannable, motionEvent);
        }
        int action = motionEvent.getAction();
        ibd ibd = null;
        if (action == 0) {
            ibd a2 = a(textView, spannable, motionEvent);
            if (a2 != null) {
                a2.b = true;
                Unit unit = Unit.INSTANCE;
                ibd = a2;
            }
            this.f8923a = ibd;
        } else if (action != 2) {
            ibd ibd2 = this.f8923a;
            if (ibd2 != null) {
                ibd2.b = false;
            }
            this.f8923a = null;
        } else {
            ibd a3 = a(textView, spannable, motionEvent);
            ibd ibd3 = this.f8923a;
            if (ibd3 != null && !Intrinsics.areEqual(ibd3, a3)) {
                ibd ibd4 = this.f8923a;
                if (ibd4 != null) {
                    ibd4.b = false;
                }
                this.f8923a = null;
            }
        }
        textView.invalidate();
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
