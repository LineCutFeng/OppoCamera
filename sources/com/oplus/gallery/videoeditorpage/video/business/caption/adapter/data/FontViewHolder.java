package com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter;
import com.oplus.gallery.videoeditorpage.widget.RoundProgressView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FontViewHolder.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0002H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewHolder;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/BaseAdapter$BaseVH;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewData;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "captionFontDownloadStateView", "Landroid/widget/ViewAnimator;", "getCaptionFontDownloadStateView", "()Landroid/widget/ViewAnimator;", "captionFontDownloadStateView$delegate", "Lkotlin/Lazy;", "captionFontItemView", "Landroid/widget/FrameLayout;", "getCaptionFontItemView", "()Landroid/widget/FrameLayout;", "captionFontItemView$delegate", "captionFontItemViewImg", "Landroid/widget/ImageView;", "getCaptionFontItemViewImg", "()Landroid/widget/ImageView;", "captionFontItemViewImg$delegate", "captionFontNameView", "Landroid/widget/TextView;", "getCaptionFontNameView", "()Landroid/widget/TextView;", "captionFontNameView$delegate", "downloadProgressView", "Lcom/oplus/gallery/videoeditorpage/widget/RoundProgressView;", "getDownloadProgressView", "()Lcom/oplus/gallery/videoeditorpage/widget/RoundProgressView;", "downloadProgressView$delegate", "bind", "", "captionFont", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FontViewHolder extends BaseAdapter.BaseVH<FontViewData> {
    public static final Companion Companion = new Companion(null);
    public static final int INDEX_DOWNLOAD = 0;
    public static final int INDEX_DOWNLOADING = 1;
    private static final String TAG = "FontViewHolder";
    private final Lazy captionFontItemView$delegate = LazyKt.lazy(new Function0<FrameLayout>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewHolder$captionFontItemView$2
        final /* synthetic */ FontViewHolder this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.findViewById(R$id.item_caption_font_parent);
        }
    });
    private final Lazy captionFontItemViewImg$delegate = LazyKt.lazy(new Function0<ImageView>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewHolder$captionFontItemViewImg$2
        final /* synthetic */ FontViewHolder this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.iv_item_caption_font_img);
        }
    });
    private final Lazy captionFontNameView$delegate = LazyKt.lazy(new Function0<TextView>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewHolder$captionFontNameView$2
        final /* synthetic */ FontViewHolder this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.item_caption_font_name);
        }
    });
    private final Lazy captionFontDownloadStateView$delegate = LazyKt.lazy(new Function0<ViewAnimator>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewHolder$captionFontDownloadStateView$2
        final /* synthetic */ FontViewHolder this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewAnimator invoke() {
            return (ViewAnimator) this.this$0.findViewById(R$id.va_caption_font_download_state);
        }
    });
    private final Lazy downloadProgressView$delegate = LazyKt.lazy(new Function0<RoundProgressView>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewHolder$downloadProgressView$2
        final /* synthetic */ FontViewHolder this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RoundProgressView invoke() {
            return (RoundProgressView) this.this$0.findViewById(R$id.download_progress);
        }
    });

    /* compiled from: FontViewHolder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewHolder$Companion;", "", "()V", "INDEX_DOWNLOAD", "", "INDEX_DOWNLOADING", "TAG", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FontViewHolder(ViewGroup viewGroup) {
        super(viewGroup, R$layout.videoeditor_item_caption_font);
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
    }

    private final ViewAnimator getCaptionFontDownloadStateView() {
        return (ViewAnimator) this.captionFontDownloadStateView$delegate.getValue();
    }

    private final FrameLayout getCaptionFontItemView() {
        return (FrameLayout) this.captionFontItemView$delegate.getValue();
    }

    private final ImageView getCaptionFontItemViewImg() {
        return (ImageView) this.captionFontItemViewImg$delegate.getValue();
    }

    private final TextView getCaptionFontNameView() {
        return (TextView) this.captionFontNameView$delegate.getValue();
    }

    private final RoundProgressView getDownloadProgressView() {
        return (RoundProgressView) this.downloadProgressView$delegate.getValue();
    }

    public void bind(FontViewData fontViewData) {
        Intrinsics.checkNotNullParameter(fontViewData, "captionFont");
        getCaptionFontItemView().setSelected(fontViewData.getSelected());
        if (fontViewData.getDownloadState() == 0) {
            getCaptionFontDownloadStateView().setVisibility(0);
            if (fontViewData.getProgress() > 0) {
                getCaptionFontDownloadStateView().setDisplayedChild(1);
                getDownloadProgressView().setProgress(fontViewData.getProgress());
            } else {
                getCaptionFontDownloadStateView().setDisplayedChild(0);
            }
        } else {
            getCaptionFontDownloadStateView().setVisibility(8);
        }
        getCaptionFontNameView().setText(fontViewData.getFontDisplayName());
        loadImage(fontViewData.getIconUrl(), getCaptionFontItemViewImg());
    }
}
