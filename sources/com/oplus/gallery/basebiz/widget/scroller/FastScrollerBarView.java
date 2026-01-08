package com.oplus.gallery.basebiz.widget.scroller;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastScrollerBarView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0007\u001a\u00020\u00028VX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/scroller/FastScrollerBarView;", "Lcom/oplus/gallery/basebiz/widget/scroller/BaseFastScrollerView;", "Landroid/widget/ImageView;", "c", "Lkotlin/Lazy;", "getScrollerImgView", "()Landroid/widget/ImageView;", "scrollerImgView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FastScrollerBarView extends BaseFastScrollerView {
    public final Lazy c;

    /* compiled from: FastScrollerBarView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ImageView> {
        final /* synthetic */ FastScrollerBarView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FastScrollerBarView fastScrollerBarView) {
            super(0);
            this.this$0 = fastScrollerBarView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.full_screen_fast_scroller_img);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FastScrollerBarView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.basebiz.widget.scroller.BaseFastScrollerView
    public final void b(boolean z) {
        if (z) {
            getScrollerImgView().setImageResource(R$drawable.gallery_scrollbar);
        } else {
            getScrollerImgView().setImageResource(R$drawable.gallery_scrollbar_pressed);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FastScrollerBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.basebiz.widget.scroller.BaseFastScrollerView
    public ImageView getScrollerImgView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public /* synthetic */ FastScrollerBarView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FastScrollerBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt.lazy(new a(this));
        LayoutInflater.from(context).inflate(R$layout.common_gallery_scrollbar_layout, (ViewGroup) this, true);
    }
}
