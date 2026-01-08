package com.oplus.gallery.photo_page.ui.section.intelliRecommend;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FuncRecyclerView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/intelliRecommend/FuncRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFuncRecyclerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FuncRecyclerView.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/FuncRecyclerView\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,55:1\n1247#2:56\n1248#2:58\n260#3:57\n*S KotlinDebug\n*F\n+ 1 FuncRecyclerView.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/FuncRecyclerView\n*L\n52#1:56\n52#1:58\n53#1:57\n*E\n"})
/* loaded from: classes9.dex */
public final class FuncRecyclerView extends RecyclerView {
    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FuncRecyclerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0054 A[EDGE_INSN: B:30:0x0054->B:25:0x0054 ?: BREAK  , SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L_0x0008
            r7 = 0
            boolean r6 = super.dispatchTouchEvent(r7)
            return r6
        L_0x0008:
            int r0 = r7.getAction()
            r1 = 3
            if (r0 == r1) goto L_0x005b
            int r0 = r7.getAction()
            r1 = 1
            if (r0 == r1) goto L_0x005b
            kotlin.sequences.Sequence r0 = androidx.core.view.ViewGroupKt.getChildren(r6)
            java.util.Iterator r0 = r0.iterator()
        L_0x001e:
            boolean r2 = r0.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x0053
            java.lang.Object r2 = r0.next()
            android.view.View r2 = (android.view.View) r2
            float r4 = r2.getAlpha()
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x004f
            int r4 = r2.getVisibility()
            if (r4 != 0) goto L_0x003c
            r4 = r1
            goto L_0x003d
        L_0x003c:
            r4 = r3
        L_0x003d:
            if (r4 == 0) goto L_0x004f
            float r4 = r7.getX()
            float r5 = r7.getY()
            boolean r2 = com.oplus.aiunit.vision.zln.b(r2, r4, r5)
            if (r2 == 0) goto L_0x004f
            r2 = r1
            goto L_0x0050
        L_0x004f:
            r2 = r3
        L_0x0050:
            if (r2 == 0) goto L_0x001e
            goto L_0x0054
        L_0x0053:
            r1 = r3
        L_0x0054:
            if (r1 == 0) goto L_0x0057
            goto L_0x005b
        L_0x0057:
            r6.setPressed(r3)
            goto L_0x005f
        L_0x005b:
            boolean r3 = super.dispatchTouchEvent(r7)
        L_0x005f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FuncRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FuncRecyclerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FuncRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
