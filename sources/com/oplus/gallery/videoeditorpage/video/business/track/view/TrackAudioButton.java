package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.bt7;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$integer;
import com.oplus.gallery.videoeditorpage.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TrackAudioButton.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0013\u0010\u0017B!\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0013\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/track/view/TrackAudioButton;", "Lcom/coui/appcompat/cardview/COUICardView;", "", "selected", "", "setSelected", "Landroid/widget/ImageView;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getIconView", "()Landroid/widget/ImageView;", "iconView", "Landroid/widget/TextView;", "b", "getTextView", "()Landroid/widget/TextView;", "textView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class TrackAudioButton extends COUICardView {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15816a = LazyKt.lazy(new a(this));
    public final Lazy b = LazyKt.lazy(new b(this));

    /* compiled from: TrackAudioButton.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<ImageView> {
        final /* synthetic */ TrackAudioButton this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TrackAudioButton trackAudioButton) {
            super(0);
            this.this$0 = trackAudioButton;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.this$0.getContext());
            imageView.setImageTintMode(PorterDuff.Mode.SRC_IN);
            imageView.setImageTintList(ContextCompat.getColorStateList(this.this$0.getContext(), R$color.videoeditor_track_audio_btn_selector_color));
            return imageView;
        }
    }

    /* compiled from: TrackAudioButton.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<TextView> {
        final /* synthetic */ TrackAudioButton this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TrackAudioButton trackAudioButton) {
            super(0);
            this.this$0 = trackAudioButton;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            float dimension = this.this$0.getContext().getResources().getDimension(R$dimen.videoeditor_track_audio_btn_text_size);
            int dimensionPixelSize = this.this$0.getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_track_audio_text_padding);
            TextView textView = new TextView(this.this$0.getContext());
            textView.setTextSize(0, dimension);
            textView.setText(R$string.videoeditor_text_music_icon_original);
            textView.setTextColor(this.this$0.getContext().getResources().getColorStateList(R$color.videoeditor_track_audio_btn_selector_color, null));
            textView.setPadding(dimensionPixelSize, textView.getPaddingTop(), dimensionPixelSize, textView.getPaddingBottom());
            textView.setMaxLines(2);
            textView.setGravity(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setTypeface(Typeface.create(Typeface.create(this.this$0.getContext().getResources().getString(R$string.videoeditor_font_family_oppo_sans_4_0_sc), 0), this.this$0.getContext().getResources().getInteger(R$integer.font_weight_400), false));
            return textView;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAudioButton(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_track_audio_icon_width);
        setRadius((float) getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_track_audio_btn_radius));
        setCardBackgroundColor(getContext().getResources().getColor(R$color.videoeditor_track_audio_btn_bg_color, null));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, dimensionPixelSize);
        layoutParams.gravity = 1;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 1;
        linearLayout.addView(getIconView(), layoutParams);
        linearLayout.addView(getTextView(), layoutParams2);
        addView(linearLayout);
        bt7.a(null, this, new COUIPressFeedbackHelper(this, 0));
    }

    private final ImageView getIconView() {
        return (ImageView) this.f15816a.getValue();
    }

    private final TextView getTextView() {
        return (TextView) this.b.getValue();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        int i;
        super.setSelected(z);
        if (isSelected()) {
            i = R$drawable.videoeditor_track_audio_btn_off_icon;
        } else {
            i = R$drawable.videoeditor_track_audio_btn_on_icon;
        }
        getIconView().setImageResource(i);
        getIconView().setSelected(z);
        getIconView().refreshDrawableState();
        getTextView().setSelected(z);
        getTextView().refreshDrawableState();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAudioButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_track_audio_icon_width);
        setRadius((float) getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_track_audio_btn_radius));
        setCardBackgroundColor(getContext().getResources().getColor(R$color.videoeditor_track_audio_btn_bg_color, null));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, dimensionPixelSize);
        layoutParams.gravity = 1;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 1;
        linearLayout.addView(getIconView(), layoutParams);
        linearLayout.addView(getTextView(), layoutParams2);
        addView(linearLayout);
        bt7.a(null, this, new COUIPressFeedbackHelper(this, 0));
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAudioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_track_audio_icon_width);
        setRadius((float) getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_track_audio_btn_radius));
        setCardBackgroundColor(getContext().getResources().getColor(R$color.videoeditor_track_audio_btn_bg_color, null));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, dimensionPixelSize);
        layoutParams.gravity = 1;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 1;
        linearLayout.addView(getIconView(), layoutParams);
        linearLayout.addView(getTextView(), layoutParams2);
        addView(linearLayout);
        bt7.a(null, this, new COUIPressFeedbackHelper(this, 0));
    }
}
