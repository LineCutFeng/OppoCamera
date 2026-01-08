package com.oplus.gallery.videoeditorpage.widget.ratioselector;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.oplus.aiunit.vision.dfi;
import com.oplus.aiunit.vision.ffi;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.videoeditorpage.widget.SpacingItemDecoration;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RatioSelectorView.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0014\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u001a\u0010\u000f\u001a\u00020\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\rJ\u0017\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0002J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0002J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/ratioselector/RatioSelectorView;", "Landroid/widget/FrameLayout;", "", "orientation", "", "setScrollOrientation", "Lcom/oplus/aiunit/vision/ffi;", "newConfig", IndexProtocol.METHOD_SET_CONFIG, "", "Lcom/oplus/aiunit/vision/dfi;", "options", "setRatioOptions", "Lkotlin/Function1;", "listener", "setOnRatioSelectedListener", "ratioId", "setSelected", "(Ljava/lang/Integer;)V", "padding", "setContentPaddingHorizontal", "setContentPaddingVertical", "", "clip", "setContentClipToPadding", "enabled", "setEnabled", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class RatioSelectorView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f15916a;
    public int b;
    public ffi c;
    public final RatioAdapter d;
    public Function1<? super dfi, Unit> e;
    public final COUIRecyclerView f;

    /* compiled from: RatioSelectorView.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<dfi, Unit> {
        final /* synthetic */ RatioSelectorView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(RatioSelectorView ratioSelectorView) {
            super(1);
            this.this$0 = ratioSelectorView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(dfi dfi) {
            invoke(dfi);
            return Unit.INSTANCE;
        }

        public final void invoke(dfi dfi) {
            Intrinsics.checkNotNullParameter(dfi, "selectedOption");
            Function1<? super dfi, Unit> function1 = this.this$0.e;
            if (function1 != null) {
                function1.invoke(dfi);
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RatioSelectorView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        COUIRecyclerView cOUIRecyclerView;
        boolean z;
        while (true) {
            cOUIRecyclerView = this.f;
            if (cOUIRecyclerView.getItemDecorationCount() <= 0) {
                break;
            }
            cOUIRecyclerView.removeItemDecorationAt(0);
        }
        if (this.b == 0) {
            z = true;
        } else {
            z = false;
        }
        ffi ffi = this.c;
        int i = ffi.f4114a;
        int i2 = ffi.c;
        int i3 = ffi.d;
        cOUIRecyclerView.addItemDecoration(new SpacingItemDecoration(i, i2, i3, i2, i3, z));
        cOUIRecyclerView.setPadding(0, 0, 0, 0);
    }

    public final void setConfig(ffi ffi) {
        boolean z;
        Intrinsics.checkNotNullParameter(ffi, "newConfig");
        this.c = ffi;
        RatioAdapter ratioAdapter = this.d;
        ratioAdapter.getClass();
        Intrinsics.checkNotNullParameter(ffi, "newConfig");
        ratioAdapter.f15914a = ffi;
        ratioAdapter.notifyDataSetChanged();
        COUIRecyclerView cOUIRecyclerView = this.f;
        boolean z2 = ffi.e;
        cOUIRecyclerView.setClipToPadding(z2);
        boolean z3 = false;
        int i = ffi.f;
        if (i > 0) {
            cOUIRecyclerView.setFadingEdgeLength(i);
            if (this.b == 0) {
                z = true;
            } else {
                z = false;
            }
            cOUIRecyclerView.setHorizontalFadingEdgeEnabled(z);
            if (this.b == 1) {
                z3 = true;
            }
            cOUIRecyclerView.setVerticalFadingEdgeEnabled(z3);
        } else {
            cOUIRecyclerView.setHorizontalFadingEdgeEnabled(false);
            cOUIRecyclerView.setVerticalFadingEdgeEnabled(false);
            cOUIRecyclerView.setClipToPadding(z2);
        }
        a();
    }

    public final void setContentClipToPadding(boolean z) {
        setConfig(ffi.a(this.c, 0, 0, z, 111));
    }

    public final void setContentPaddingHorizontal(int i) {
        setConfig(ffi.a(this.c, i, 0, false, 123));
    }

    public final void setContentPaddingVertical(int i) {
        setConfig(ffi.a(this.c, 0, i, false, 119));
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        int i;
        super.setEnabled(z);
        COUIRecyclerView cOUIRecyclerView = this.f;
        cOUIRecyclerView.setEnabled(z);
        cOUIRecyclerView.setNestedScrollingEnabled(z);
        if (z) {
            i = 0;
        } else {
            i = 2;
        }
        cOUIRecyclerView.setOverScrollMode(i);
        RatioAdapter ratioAdapter = this.d;
        ratioAdapter.e = z;
        ratioAdapter.notifyItemRangeChanged(0, ratioAdapter.c.size(), 1);
    }

    public final void setOnRatioSelectedListener(Function1<? super dfi, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.e = function1;
    }

    public final void setRatioOptions(List<dfi> list) {
        Intrinsics.checkNotNullParameter(list, "options");
        ArrayList arrayList = this.f15916a;
        arrayList.clear();
        arrayList.addAll(list);
        RatioAdapter ratioAdapter = this.d;
        ratioAdapter.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "newList");
        ArrayList arrayList2 = ratioAdapter.c;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        ratioAdapter.notifyDataSetChanged();
    }

    public final void setScrollOrientation(int i) {
        LinearLayoutManager linearLayoutManager;
        boolean z;
        this.b = i;
        boolean z2 = false;
        if (i == 1) {
            linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        } else {
            linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        }
        COUIRecyclerView cOUIRecyclerView = this.f;
        cOUIRecyclerView.setLayoutManager(linearLayoutManager);
        if (this.c.f > 0) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            cOUIRecyclerView.setHorizontalFadingEdgeEnabled(z);
            if (i == 1) {
                z2 = true;
            }
            cOUIRecyclerView.setVerticalFadingEdgeEnabled(z2);
        }
        a();
    }

    public final void setSelected(Integer num) {
        this.d.z(num);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RatioSelectorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RatioSelectorView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public RatioSelectorView(android.content.Context r11, android.util.AttributeSet r12, int r13, int r14) {
        /*
            r10 = this;
            r0 = r14 & 2
            if (r0 == 0) goto L_0x0005
            r12 = 0
        L_0x0005:
            r0 = r14 & 4
            if (r0 == 0) goto L_0x000b
            int r13 = com.oplus.gallery.videoeditorpage.R$attr.ratioSelectorViewStyle
        L_0x000b:
            r14 = r14 & 8
            r0 = 0
            if (r14 == 0) goto L_0x0013
            int r14 = com.oplus.gallery.videoeditorpage.R$style.Default_RatioSelectorView_Style
            goto L_0x0014
        L_0x0013:
            r14 = r0
        L_0x0014:
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            r10.<init>(r11, r12, r13)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r10.f15916a = r1
            int[] r1 = com.oplus.gallery.videoeditorpage.R$styleable.RatioSelectorView
            android.content.res.TypedArray r12 = r11.obtainStyledAttributes(r12, r1, r13, r14)
            int r13 = com.oplus.gallery.videoeditorpage.R$styleable.RatioSelectorView_scrollOrientation
            int r13 = r12.getInt(r13, r0)
            r10.b = r13
            com.oplus.aiunit.vision.ffi r13 = new com.oplus.aiunit.vision.ffi
            int r14 = com.oplus.gallery.videoeditorpage.R$styleable.RatioSelectorView_itemSpacing
            int r2 = r12.getDimensionPixelSize(r14, r0)
            int r14 = com.oplus.gallery.videoeditorpage.R$styleable.RatioSelectorView_iconTextSpacing
            int r3 = r12.getDimensionPixelSize(r14, r0)
            int r14 = com.oplus.gallery.videoeditorpage.R$styleable.RatioSelectorView_contentPaddingHorizontal
            int r5 = r12.getDimensionPixelSize(r14, r0)
            int r14 = com.oplus.gallery.videoeditorpage.R$styleable.RatioSelectorView_contentPaddingVertical
            int r6 = r12.getDimensionPixelSize(r14, r0)
            int r14 = com.oplus.gallery.videoeditorpage.R$styleable.RatioSelectorView_contentClipToPadding
            r9 = 1
            boolean r4 = r12.getBoolean(r14, r9)
            int r14 = com.oplus.gallery.videoeditorpage.R$styleable.RatioSelectorView_contentFadingEdgeLength
            int r7 = r12.getDimensionPixelSize(r14, r0)
            int r14 = com.oplus.gallery.videoeditorpage.R$styleable.RatioSelectorView_contentFadingEdgeColor
            int r8 = r12.getColor(r14, r0)
            r1 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r10.c = r13
            r12.recycle()
            com.oplus.gallery.videoeditorpage.widget.ratioselector.RatioAdapter r12 = new com.oplus.gallery.videoeditorpage.widget.ratioselector.RatioAdapter
            com.oplus.aiunit.vision.ffi r13 = r10.c
            com.oplus.gallery.videoeditorpage.widget.ratioselector.RatioSelectorView$a r14 = new com.oplus.gallery.videoeditorpage.widget.ratioselector.RatioSelectorView$a
            r14.<init>(r10)
            r12.<init>(r13, r14)
            r10.d = r12
            androidx.recyclerview.widget.COUIRecyclerView r13 = new androidx.recyclerview.widget.COUIRecyclerView
            r13.<init>(r11)
            r13.setAdapter(r12)
            r13.setHasFixedSize(r9)
            com.oplus.aiunit.vision.ffi r11 = r10.c
            int r12 = r11.f
            if (r12 <= 0) goto L_0x009c
            r13.setFadingEdgeLength(r12)
            int r11 = r10.b
            if (r11 != 0) goto L_0x008f
            r11 = r9
            goto L_0x0090
        L_0x008f:
            r11 = r0
        L_0x0090:
            r13.setHorizontalFadingEdgeEnabled(r11)
            int r11 = r10.b
            if (r11 != r9) goto L_0x0098
            r0 = r9
        L_0x0098:
            r13.setVerticalFadingEdgeEnabled(r0)
            goto L_0x00a1
        L_0x009c:
            boolean r11 = r11.e
            r13.setClipToPadding(r11)
        L_0x00a1:
            r10.f = r13
            r10.a()
            int r11 = r10.b
            r10.setScrollOrientation(r11)
            r10.addView(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.ratioselector.RatioSelectorView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    private static /* synthetic */ void getScrollOrientation$annotations() {
    }
}
