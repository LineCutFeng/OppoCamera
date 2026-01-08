package com.oplus.gallery.foundation.ui.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.ViewConfiguration;
import com.coui.appcompat.scrollview.COUIScrollView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NestScollView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/NestScollView;", "Lcom/coui/appcompat/scrollview/COUIScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class NestScollView extends COUIScrollView {

    /* renamed from: a  reason: collision with root package name */
    public final int f14040a;
    public final PointF b;
    public boolean c;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NestScollView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
        if (r0 != 3) goto L_0x007d;
     */
    @Override // com.coui.appcompat.scrollview.COUIScrollView, android.view.View, android.view.ViewGroup
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.getAction()
            r1 = 0
            android.graphics.PointF r2 = r7.b
            if (r0 == 0) goto L_0x006f
            r3 = 1
            if (r0 == r3) goto L_0x0067
            r4 = 2
            if (r0 == r4) goto L_0x0018
            r2 = 3
            if (r0 == r2) goto L_0x0067
            goto L_0x007d
        L_0x0018:
            boolean r0 = r7.c
            if (r0 != 0) goto L_0x007d
            float r0 = r8.getX()
            float r4 = r2.x
            float r0 = r0 - r4
            float r0 = java.lang.Math.abs(r0)
            float r4 = r8.getY()
            float r5 = r2.y
            float r4 = r4 - r5
            float r4 = java.lang.Math.abs(r4)
            float r5 = r0 * r0
            float r6 = r4 * r4
            float r6 = r6 + r5
            double r5 = (double) r6
            double r5 = java.lang.Math.sqrt(r5)
            float r5 = (float) r5
            float r6 = r8.getX()
            float r2 = r2.x
            float r6 = r6 - r2
            int r2 = (int) r6
            boolean r2 = r7.canScrollHorizontally(r2)
            int r6 = r7.f14040a
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L_0x007d
            r7.c = r3
            if (r2 == 0) goto L_0x0058
            int r5 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r5 > 0) goto L_0x005e
        L_0x0058:
            if (r2 != 0) goto L_0x005f
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x005f
        L_0x005e:
            r1 = r3
        L_0x005f:
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L_0x007d
        L_0x0067:
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L_0x007d
        L_0x006f:
            r7.c = r1
            float r0 = r8.getX()
            r2.x = r0
            float r0 = r8.getY()
            r2.y = r0
        L_0x007d:
            boolean r7 = super.dispatchTouchEvent(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.ui.widget.NestScollView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NestScollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ NestScollView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NestScollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14040a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.b = new PointF();
        setItemClickableWhileSlowScrolling(false);
    }
}
