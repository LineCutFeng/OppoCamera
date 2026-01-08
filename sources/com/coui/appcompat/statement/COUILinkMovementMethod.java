package com.coui.appcompat.statement;

import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUILinkMovementMethod.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/coui/appcompat/statement/COUILinkMovementMethod;", "Landroid/text/method/LinkMovementMethod;", "()V", "clickableSpan", "Lcom/coui/appcompat/statement/COUIStatementClickableSpan;", "onTouchEvent", "", "widget", "Landroid/widget/TextView;", Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "Landroid/text/Spannable;", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "coui-support-statement_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class COUILinkMovementMethod extends LinkMovementMethod {
    public static final COUILinkMovementMethod INSTANCE = new COUILinkMovementMethod();
    private static COUIStatementClickableSpan clickableSpan;

    private COUILinkMovementMethod() {
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        boolean z;
        COUIStatementClickableSpan cOUIStatementClickableSpan;
        boolean z2;
        Intrinsics.checkNotNullParameter(textView, "widget");
        Intrinsics.checkNotNullParameter(spannable, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getAction() == 0) {
            int offsetForHorizontal = textView.getLayout().getOffsetForHorizontal(textView.getLayout().getLineForVertical(textView.getScrollY() + (((int) motionEvent.getY()) - textView.getTotalPaddingTop())), (float) (textView.getScrollX() + (((int) motionEvent.getX()) - textView.getTotalPaddingLeft())));
            COUIStatementClickableSpan[] cOUIStatementClickableSpanArr = (COUIStatementClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, COUIStatementClickableSpan.class);
            if (clickableSpan == null) {
                Intrinsics.checkNotNullExpressionValue(cOUIStatementClickableSpanArr, "links");
                if (cOUIStatementClickableSpanArr.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    COUIStatementClickableSpan cOUIStatementClickableSpan2 = cOUIStatementClickableSpanArr[0];
                    cOUIStatementClickableSpan2.setPressed(true);
                    textView.invalidate();
                    clickableSpan = cOUIStatementClickableSpan2;
                }
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3 || motionEvent.getAction() == 4) && (cOUIStatementClickableSpan = clickableSpan) != null) {
            cOUIStatementClickableSpan.setPressed(false);
            clickableSpan = null;
            textView.invalidate();
        }
        if (motionEvent.getAction() == 1) {
            int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
            int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
            int scrollX = textView.getScrollX() + x;
            int scrollY = textView.getScrollY() + y;
            int offsetForHorizontal2 = textView.getLayout().getOffsetForHorizontal(textView.getLayout().getLineForVertical(scrollY), (float) scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal2, offsetForHorizontal2, ClickableSpan.class);
            Intrinsics.checkNotNullExpressionValue(clickableSpanArr, "links");
            if (clickableSpanArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                ClickableSpan clickableSpan2 = clickableSpanArr[0];
                int spanStart = spannable.getSpanStart(clickableSpan2);
                int spanEnd = spannable.getSpanEnd(clickableSpan2);
                if (offsetForHorizontal2 < spanStart || offsetForHorizontal2 > spanEnd || scrollY > textView.getMeasuredHeight() || scrollY < 0) {
                    Selection.removeSelection(spannable);
                } else {
                    clickableSpan2.onClick(textView);
                }
                return true;
            }
            Selection.removeSelection(spannable);
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
