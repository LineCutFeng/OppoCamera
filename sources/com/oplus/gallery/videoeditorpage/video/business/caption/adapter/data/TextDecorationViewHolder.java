package com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.oplus.aiunit.vision.e0m;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: TextDecorationViewHolder.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/TextDecorationViewHolder;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/BaseAdapter$BaseVH;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/TextDecorationItem;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "captionFontImageView", "Landroid/widget/ImageView;", "getCaptionFontImageView", "()Landroid/widget/ImageView;", "captionFontImageView$delegate", "Lkotlin/Lazy;", "captionFontItemView", "Landroid/widget/FrameLayout;", "getCaptionFontItemView", "()Landroid/widget/FrameLayout;", "captionFontItemView$delegate", "selectBackgroundColor", "", "getSelectBackgroundColor", "()I", "selectBackgroundColor$delegate", "bind", "", "textDecorationItem", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TextDecorationViewHolder extends BaseAdapter.BaseVH<TextDecorationItem> {
    public static final Companion Companion = new Companion(null);
    private static final float DISABLED_ALPHA = 0.3f;
    private static final float ENABLED_ALPHA = 1.0f;
    private static final float SELECT_COLOR_ALPHA = 38.25f;
    private static final String TAG = "TextDecorationViewHolder";
    private static final int UN_SELECT_COLOR_ALPHA = 352321535;
    private final Lazy selectBackgroundColor$delegate;
    private final Lazy captionFontItemView$delegate = LazyKt.lazy(new Function0<FrameLayout>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecorationViewHolder$captionFontItemView$2
        final /* synthetic */ TextDecorationViewHolder this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.findViewById(R$id.caption_decoration_item_view);
        }
    });
    private final Lazy captionFontImageView$delegate = LazyKt.lazy(new Function0<ImageView>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecorationViewHolder$captionFontImageView$2
        final /* synthetic */ TextDecorationViewHolder this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.caption_decoration_item_image);
        }
    });

    /* compiled from: TextDecorationViewHolder.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/TextDecorationViewHolder$Companion;", "", "()V", "DISABLED_ALPHA", "", "ENABLED_ALPHA", "SELECT_COLOR_ALPHA", "TAG", "", "UN_SELECT_COLOR_ALPHA", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TextDecorationViewHolder(ViewGroup viewGroup) {
        super(viewGroup, R$layout.videoeditor_item_caption_decoration);
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        this.selectBackgroundColor$delegate = LazyKt.lazy(new Function0<Integer>(viewGroup) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecorationViewHolder$selectBackgroundColor$2
            final /* synthetic */ ViewGroup $parent;

            {
                this.$parent = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                Context context = this.$parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int a2 = e0m.a(context);
                return Integer.valueOf(Color.argb(MathKt.roundToInt(38.25f), (a2 >> 16) & 255, (a2 >> 8) & 255, a2 & 255));
            }
        });
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNull(context);
        int access$getDimensionPixelSizeByScreenSize = TextDecorationViewHolderKt.access$getDimensionPixelSizeByScreenSize(context, R$dimen.videoeditor_item_caption_decoration_width, R$dimen.videoeditor_item_caption_decoration_middle_and_large_width);
        int access$getDimensionPixelSizeByScreenSize2 = TextDecorationViewHolderKt.access$getDimensionPixelSizeByScreenSize(context, R$dimen.videoeditor_item_caption_decoration_height, R$dimen.videoeditor_item_caption_decoration_middle_and_large_height);
        FrameLayout captionFontItemView = getCaptionFontItemView();
        ViewGroup.LayoutParams layoutParams = getCaptionFontItemView().getLayoutParams();
        layoutParams.width = access$getDimensionPixelSizeByScreenSize;
        layoutParams.height = access$getDimensionPixelSizeByScreenSize2;
        captionFontItemView.setLayoutParams(layoutParams);
    }

    private final ImageView getCaptionFontImageView() {
        return (ImageView) this.captionFontImageView$delegate.getValue();
    }

    private final FrameLayout getCaptionFontItemView() {
        return (FrameLayout) this.captionFontItemView$delegate.getValue();
    }

    private final int getSelectBackgroundColor() {
        return ((Number) this.selectBackgroundColor$delegate.getValue()).intValue();
    }

    public void bind(TextDecorationItem textDecorationItem) {
        Intrinsics.checkNotNullParameter(textDecorationItem, "textDecorationItem");
        getCaptionFontImageView().setSelected(textDecorationItem.isBoldEnabled() && textDecorationItem.getSelected());
        Drawable background = getCaptionFontItemView().getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor((!textDecorationItem.getSelected() || !textDecorationItem.isBoldEnabled()) ? UN_SELECT_COLOR_ALPHA : getSelectBackgroundColor());
        }
        getCaptionFontImageView().setAlpha(textDecorationItem.isBoldEnabled() ? 1.0f : 0.3f);
        getCaptionFontImageView().setImageResource(textDecorationItem.getBackgroundResId());
    }
}
