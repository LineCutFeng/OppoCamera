package com.oplus.aiunit.vision;

import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NoLineClickSpan.kt */
@SourceDebugExtension({"SMAP\nNoLineClickSpan.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoLineClickSpan.kt\ncom/oplus/gallery/standard_lib/ui/view/NoLineLinkMovementMethod\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,137:1\n1#2:138\n13309#3,2:139\n*S KotlinDebug\n*F\n+ 1 NoLineClickSpan.kt\ncom/oplus/gallery/standard_lib/ui/view/NoLineLinkMovementMethod\n*L\n94#1:139,2\n*E\n"})
/* loaded from: classes10.dex */
public final class yjd extends LinkMovementMethod {
    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        boolean z;
        xjd xjd;
        xjd[] xjdArr;
        boolean z2;
        if (!(textView == null || spannable == null || motionEvent == null)) {
            int offsetForHorizontal = textView.getLayout().getOffsetForHorizontal(textView.getLayout().getLineForVertical((int) ((motionEvent.getY() - ((float) textView.getTotalPaddingTop())) + ((float) textView.getScrollY()))), (float) ((int) ((motionEvent.getX() - ((float) textView.getTotalPaddingLeft())) + ((float) textView.getScrollX()))));
            xjd[] xjdArr2 = (xjd[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, xjd.class);
            Intrinsics.checkNotNull(xjdArr2);
            if (xjdArr2.length == 0) {
                z = true;
            } else {
                z = false;
            }
            xjd[] xjdArr3 = null;
            if (!z) {
                xjd = xjdArr2[0];
            } else {
                xjd = null;
            }
            if (xjd != null) {
                if (xjd.a(textView, motionEvent)) {
                    return false;
                }
            } else if (3 == motionEvent.getAction() && (xjdArr = (xjd[]) spannable.getSpans(0, spannable.length(), xjd.class)) != null) {
                if (xjdArr.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    xjdArr3 = xjdArr;
                }
                if (xjdArr3 != null) {
                    for (xjd xjd2 : xjdArr3) {
                        xjd2.a(textView, motionEvent);
                    }
                }
            }
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
