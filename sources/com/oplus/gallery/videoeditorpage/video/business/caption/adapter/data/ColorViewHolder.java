package com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter;
import com.oplus.gallery.videoeditorpage.widget.ColorItemView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorViewHolder.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/ColorViewHolder;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/BaseAdapter$BaseVH;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/ColorItem;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "colorIndicator", "Landroid/widget/FrameLayout;", "getColorIndicator", "()Landroid/widget/FrameLayout;", "colorIndicator$delegate", "Lkotlin/Lazy;", "colorItemView", "Lcom/oplus/gallery/videoeditorpage/widget/ColorItemView;", "getColorItemView", "()Lcom/oplus/gallery/videoeditorpage/widget/ColorItemView;", "colorItemView$delegate", "bind", "", "colorItem", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ColorViewHolder extends BaseAdapter.BaseVH<ColorItem> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ColorViewHolder";
    private final Lazy colorItemView$delegate = LazyKt.lazy(new Function0<ColorItemView>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.ColorViewHolder$colorItemView$2
        final /* synthetic */ ColorViewHolder this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorItemView invoke() {
            return (ColorItemView) this.this$0.findViewById(R$id.caption_color_view);
        }
    });
    private final Lazy colorIndicator$delegate = LazyKt.lazy(new Function0<FrameLayout>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.ColorViewHolder$colorIndicator$2
        final /* synthetic */ ColorViewHolder this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.findViewById(R$id.caption_color_indicator);
        }
    });

    /* compiled from: ColorViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/ColorViewHolder$Companion;", "", "()V", "TAG", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ColorViewHolder(ViewGroup viewGroup) {
        super(viewGroup, R$layout.videoeditor_item_caption_color);
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
    }

    private final FrameLayout getColorIndicator() {
        return (FrameLayout) this.colorIndicator$delegate.getValue();
    }

    private final ColorItemView getColorItemView() {
        return (ColorItemView) this.colorItemView$delegate.getValue();
    }

    public void bind(ColorItem colorItem) {
        Object obj;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(colorItem, "colorItem");
        getColorIndicator().setSelected(colorItem.getSelected());
        try {
            Result.Companion companion = Result.Companion;
            int parseColor = Color.parseColor(colorItem.getColor());
            if (Intrinsics.areEqual(colorItem.getColor(), ColorItem.BACKGROUND_COLOR_HEX_STRING)) {
                i2 = getColorItemView().getResources().getColor(R$color.videoeditor_caption_color_item_ring_color, null);
                i = 0;
            } else if (Intrinsics.areEqual(colorItem.getColor(), ColorItem.CLEAR_COLOR_HEX_STRING)) {
                int i3 = R$drawable.videoeditor_caption_clear_color_icon;
                parseColor = getColorItemView().getResources().getColor(R$color.videoeditor_caption_color_item_clear_color, null);
                i = i3;
                i2 = 0;
            } else {
                i2 = 0;
                i = 0;
            }
            Resources resources = getColorItemView().getResources();
            getColorItemView().setItemData(new ColorItemView.a(resources.getDimension(R$dimen.videoeditor_item_caption_color_inner_stroke_width), parseColor, i2, resources.getDimension(R$dimen.videoeditor_item_caption_color_inner_stroke_radius), resources.getDimension(R$dimen.videoeditor_item_caption_color_outer_stroke_radius), i));
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.l(TAG, 3, "parseColor error", null);
        }
    }
}
