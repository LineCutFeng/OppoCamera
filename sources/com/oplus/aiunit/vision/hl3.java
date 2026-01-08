package com.oplus.aiunit.vision;

import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;

/* compiled from: CloudLinkMovementMethod.java */
/* loaded from: classes6.dex */
public final class hl3 extends LinkMovementMethod {

    /* renamed from: a  reason: collision with root package name */
    public gl3 f5127a;

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        gl3 gl3;
        if (motionEvent.getAction() == 0) {
            int x = ((int) motionEvent.getX()) - textView.getTotalPaddingStart();
            int offsetForHorizontal = textView.getLayout().getOffsetForHorizontal(textView.getLayout().getLineForVertical(textView.getScrollY() + (((int) motionEvent.getY()) - textView.getTotalPaddingTop())), (float) (textView.getScrollX() + x));
            gl3[] gl3Arr = (gl3[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, gl3.class);
            if (this.f5127a == null && gl3Arr.length > 0) {
                gl3 gl32 = gl3Arr[0];
                this.f5127a = gl32;
                gl32.c = true;
                textView.invalidate();
            }
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 4) && (gl3 = this.f5127a) != null) {
            gl3.c = false;
            this.f5127a = null;
            textView.invalidate();
        }
        if (motionEvent.getAction() == 1) {
            int x2 = ((int) motionEvent.getX()) - textView.getTotalPaddingStart();
            int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
            int scrollX = textView.getScrollX() + x2;
            int scrollY = textView.getScrollY() + y;
            int offsetForHorizontal2 = textView.getLayout().getOffsetForHorizontal(textView.getLayout().getLineForVertical(scrollY), (float) scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal2, offsetForHorizontal2, ClickableSpan.class);
            if (clickableSpanArr.length > 0) {
                ClickableSpan clickableSpan = clickableSpanArr[0];
                int spanStart = spannable.getSpanStart(clickableSpan);
                int spanEnd = spannable.getSpanEnd(clickableSpan);
                if (offsetForHorizontal2 < spanStart || offsetForHorizontal2 > spanEnd || scrollY < 0 || scrollY > textView.getMeasuredHeight()) {
                    Selection.removeSelection(spannable);
                } else {
                    clickableSpan.onClick(textView);
                }
                return true;
            }
            Selection.removeSelection(spannable);
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
