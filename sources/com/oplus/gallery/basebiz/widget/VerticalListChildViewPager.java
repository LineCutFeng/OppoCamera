package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import com.coui.appcompat.viewpager.COUIViewPager2;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VerticalListChildViewPager.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/VerticalListChildViewPager;", "Lcom/coui/appcompat/viewpager/COUIViewPager2;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class VerticalListChildViewPager extends COUIViewPager2 {

    /* renamed from: a  reason: collision with root package name */
    public float f13526a;
    public float b;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalListChildViewPager(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        if (r0 != 3) goto L_0x0067;
     */
    @Override // android.view.ViewGroup
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.getAction()
            if (r0 == 0) goto L_0x005b
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L_0x0057
            r3 = 2
            if (r0 == r3) goto L_0x0016
            r2 = 3
            if (r0 == r2) goto L_0x0057
            goto L_0x0067
        L_0x0016:
            float r0 = r8.getX()
            float r3 = r7.f13526a
            float r0 = r0 - r3
            float r3 = r8.getY()
            float r4 = r7.b
            float r3 = r3 - r4
            r4 = -1
            boolean r4 = r7.canScrollHorizontally(r4)
            boolean r5 = r7.canScrollHorizontally(r2)
            float r6 = java.lang.Math.abs(r0)
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0051
            float r3 = java.lang.Math.abs(r0)
            r6 = 1092616192(0x41200000, float:10.0)
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 <= 0) goto L_0x0051
            r3 = 0
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 <= 0) goto L_0x004a
            if (r4 != 0) goto L_0x0050
        L_0x004a:
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto L_0x0051
            if (r5 == 0) goto L_0x0051
        L_0x0050:
            r1 = r2
        L_0x0051:
            if (r1 == 0) goto L_0x0067
            r7.requestDisallowInterceptTouchEvent(r2)
            goto L_0x0067
        L_0x0057:
            r7.requestDisallowInterceptTouchEvent(r1)
            goto L_0x0067
        L_0x005b:
            float r0 = r8.getX()
            r7.f13526a = r0
            float r0 = r8.getY()
            r7.b = r0
        L_0x0067:
            boolean r7 = super.onInterceptTouchEvent(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.widget.VerticalListChildViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalListChildViewPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VerticalListChildViewPager(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalListChildViewPager(Context context, AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
