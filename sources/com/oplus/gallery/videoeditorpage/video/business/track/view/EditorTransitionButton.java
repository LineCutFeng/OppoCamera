package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.cardview.widget.CardView;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransitionButton.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015B\u001b\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0014\u0010\u0018B#\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tR\u001b\u0010\u0011\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/track/view/EditorTransitionButton;", "Landroidx/cardview/widget/CardView;", "", "selected", "", "setSelected", "", "resId", "setImageResource", "Landroid/graphics/drawable/Drawable;", "drawable", "setImageDrawable", "Landroid/widget/ImageView;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getIconView", "()Landroid/widget/ImageView;", "iconView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorTransitionButton extends CardView {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15810a = LazyKt.lazy(new a(this));

    /* compiled from: EditorTransitionButton.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<ImageView> {
        final /* synthetic */ EditorTransitionButton this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorTransitionButton editorTransitionButton) {
            super(0);
            this.this$0 = editorTransitionButton;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.this$0.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.this$0.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
            return imageView;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorTransitionButton(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.dp_1_33);
        setContentPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        setRadius((float) getContext().getResources().getDimensionPixelSize(R$dimen.dp_3_33));
        setCardBackgroundColor(0);
    }

    private final ImageView getIconView() {
        return (ImageView) this.f15810a.getValue();
    }

    public final void setImageDrawable(Drawable drawable) {
        getIconView().setImageDrawable(drawable);
    }

    public final void setImageResource(@DrawableRes int i) {
        getIconView().setImageResource(i);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        Drawable drawable;
        super.setSelected(z);
        if (z) {
            drawable = getContext().getDrawable(R$drawable.videoeditor_transition_button_background);
        } else {
            drawable = null;
        }
        setBackground(drawable);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorTransitionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.dp_1_33);
        setContentPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        setRadius((float) getContext().getResources().getDimensionPixelSize(R$dimen.dp_3_33));
        setCardBackgroundColor(0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorTransitionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.dp_1_33);
        setContentPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        setRadius((float) getContext().getResources().getDimensionPixelSize(R$dimen.dp_3_33));
        setCardBackgroundColor(0);
    }
}
