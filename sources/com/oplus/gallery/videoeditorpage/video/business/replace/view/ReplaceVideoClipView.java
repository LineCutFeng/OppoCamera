package com.oplus.gallery.videoeditorpage.video.business.replace.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.ewi;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.j9e;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.wc3;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.video.business.track.view.VideoClipExtractView;
import com.oplus.gallery.videoeditorpage.widget.ScrollDetectorHScrollView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ReplaceVideoClipView.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007R$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/replace/view/ReplaceVideoClipView;", "Landroid/widget/RelativeLayout;", "", "windowWidth", "", "setContentLayoutPadding", "getBorderViewWidth", "", "progress", "setTimelineSpanImageViewPlayProgress", "Lcom/oplus/aiunit/vision/j9e;", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/aiunit/vision/j9e;", "getOnClipViewScrollListener", "()Lcom/oplus/aiunit/vision/j9e;", "setOnClipViewScrollListener", "(Lcom/oplus/aiunit/vision/j9e;)V", "onClipViewScrollListener", "Landroid/widget/ImageView;", "d", "Lkotlin/Lazy;", "getTimeLineSpanImageView", "()Landroid/widget/ImageView;", "timeLineSpanImageView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nReplaceVideoClipView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReplaceVideoClipView.kt\ncom/oplus/gallery/videoeditorpage/video/business/replace/view/ReplaceVideoClipView\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,274:1\n46#2,3:275\n45#2,4:278\n45#2,4:282\n*S KotlinDebug\n*F\n+ 1 ReplaceVideoClipView.kt\ncom/oplus/gallery/videoeditorpage/video/business/replace/view/ReplaceVideoClipView\n*L\n145#1:275,3\n178#1:278,4\n194#1:282,4\n*E\n"})
/* loaded from: classes11.dex */
public final class ReplaceVideoClipView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public j9e f15783a;
    public final ScrollDetectorHScrollView b;
    public final ReplaceVideoMaskView c;
    public final Lazy d;
    public final VideoClipExtractView e;
    public final FrameLayout f;
    public final boolean g;
    public final int h;

    /* compiled from: ReplaceVideoClipView.kt */
    /* loaded from: classes11.dex */
    public static final class a implements ScrollDetectorHScrollView.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ReplaceVideoClipView f15784a;

        public a(ReplaceVideoClipView replaceVideoClipView) {
            this.f15784a = replaceVideoClipView;
        }

        @Override // com.oplus.gallery.videoeditorpage.widget.ScrollDetectorHScrollView.a
        public final void a(int i) {
            ReplaceVideoClipView replaceVideoClipView = this.f15784a;
            VideoClipExtractView videoClipExtractView = replaceVideoClipView.e;
            videoClipExtractView.v = 0.0f;
            videoClipExtractView.t = i;
            videoClipExtractView.u = System.currentTimeMillis();
            videoClipExtractView.invalidate();
            j9e onClipViewScrollListener = replaceVideoClipView.getOnClipViewScrollListener();
            if (onClipViewScrollListener != null) {
                onClipViewScrollListener.a(i);
            }
        }

        @Override // com.oplus.gallery.videoeditorpage.widget.ScrollDetectorHScrollView.a
        public final void b(int i) {
            j9e onClipViewScrollListener = this.f15784a.getOnClipViewScrollListener();
            if (onClipViewScrollListener != null) {
                onClipViewScrollListener.b(i);
            }
        }

        @Override // com.oplus.gallery.videoeditorpage.widget.ScrollDetectorHScrollView.a
        public final void onMove(int i) {
            ReplaceVideoClipView replaceVideoClipView = this.f15784a;
            ReplaceVideoMaskView replaceVideoMaskView = replaceVideoClipView.c;
            replaceVideoMaskView.b = (float) i;
            replaceVideoMaskView.c = (float) ((replaceVideoClipView.c.getWidth() - replaceVideoClipView.getBorderViewWidth()) - i);
            replaceVideoMaskView.invalidate();
            VideoClipExtractView videoClipExtractView = replaceVideoClipView.e;
            videoClipExtractView.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            int i2 = i - videoClipExtractView.t;
            long j = currentTimeMillis - videoClipExtractView.u;
            if (j > 0) {
                videoClipExtractView.v = Math.abs(((float) i2) / ((float) j));
            }
            videoClipExtractView.t = i;
            videoClipExtractView.u = currentTimeMillis;
            videoClipExtractView.invalidate();
            j9e onClipViewScrollListener = replaceVideoClipView.getOnClipViewScrollListener();
            if (onClipViewScrollListener != null) {
                onClipViewScrollListener.onMove(i);
            }
        }
    }

    /* compiled from: ReplaceVideoClipView.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<ImageView> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return new ImageView(this.$context);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ReplaceVideoClipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ScrollDetectorHScrollView(context, null, 6, 0);
        this.c = new ReplaceVideoMaskView(context, null);
        this.d = LazyKt.lazy(new b(context));
        this.e = new VideoClipExtractView(context, null);
        this.f = new FrameLayout(context);
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        this.g = ResourceUtils.e(context2);
        this.h = context.getResources().getDimensionPixelSize(R$dimen.videoeditor_track_timeline_axis_offset);
        ScrollDetectorHScrollView scrollDetectorHScrollView = new ScrollDetectorHScrollView(context, null, 6, 0);
        scrollDetectorHScrollView.setHorizontalScrollBarEnabled(true);
        scrollDetectorHScrollView.setOverScrollMode(2);
        scrollDetectorHScrollView.setOnScrollListener(new a(this));
        this.b = scrollDetectorHScrollView;
        addView(scrollDetectorHScrollView, new RelativeLayout.LayoutParams(-1, -2));
    }

    /* access modifiers changed from: private */
    public final int getBorderViewWidth() {
        return ogj.a(160);
    }

    private final ImageView getTimeLineSpanImageView() {
        return (ImageView) this.d.getValue();
    }

    private final void setContentLayoutPadding(int i) {
        int i2;
        int borderViewWidth = (i - getBorderViewWidth()) / 2;
        boolean z = this.g;
        if (z) {
            i2 = 0;
        } else {
            i2 = borderViewWidth;
        }
        if (!z) {
            borderViewWidth = 0;
        }
        this.f.setPadding(i2, this.h, borderViewWidth, 0);
    }

    public final void b(int i, Float f) {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        VideoClipExtractView videoClipExtractView = this.e;
        ViewGroup.LayoutParams layoutParams3 = videoClipExtractView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams4 = null;
        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams3;
        } else {
            layoutParams = null;
        }
        if (layoutParams == null) {
            kg8.K("the layoutParams of clipExtractView is null or not FrameLayout.LayoutParams", "getOrLog:  is null.", null);
            layoutParams = null;
        }
        if (layoutParams != null) {
            int borderViewWidth = (i - getBorderViewWidth()) / 2;
            layoutParams.setMarginEnd(borderViewWidth);
            setContentLayoutPadding(i);
            ReplaceVideoMaskView replaceVideoMaskView = this.c;
            if (replaceVideoMaskView.getWidth() > 0) {
                float width = (float) ((replaceVideoMaskView.getWidth() - getBorderViewWidth()) - getScrollX());
                replaceVideoMaskView.b = (float) getScrollX();
                replaceVideoMaskView.c = width;
                replaceVideoMaskView.invalidate();
            }
            if (f != null) {
                setTimelineSpanImageViewPlayProgress(f.floatValue());
            }
            FrameLayout frameLayout = this.f;
            ViewGroup.LayoutParams layoutParams5 = frameLayout.getLayoutParams();
            if (layoutParams5 instanceof FrameLayout.LayoutParams) {
                layoutParams2 = (FrameLayout.LayoutParams) layoutParams5;
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 == null) {
                kg8.K("the layoutParams of contentLayout is null or not FrameLayout.LayoutParams", "getOrLog:  is null.", null);
            } else {
                layoutParams4 = layoutParams2;
            }
            if (layoutParams4 != null) {
                layoutParams4.width = (borderViewWidth * 2) + videoClipExtractView.getLayoutParams().width;
                frameLayout.setLayoutParams(layoutParams4);
            }
        }
    }

    public final void c(long j, nc3 nc3) {
        ipa ipa;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(nc3, "clipModel");
        int a2 = wc3.a(nc3.f());
        int i = this.h;
        int i2 = (i * 2) + a2;
        setContentLayoutPadding(getContext().getResources().getDisplayMetrics().widthPixels);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, i2);
        FrameLayout frameLayout = this.f;
        frameLayout.setLayoutParams(layoutParams);
        this.b.addView(frameLayout);
        int borderViewWidth = getBorderViewWidth();
        float f = (float) borderViewWidth;
        int b2 = (int) (((((float) nc3.b()) * 1.0f) / ((float) j)) * f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(b2, a2);
        layoutParams2.setMarginEnd((getContext().getResources().getDisplayMetrics().widthPixels - getBorderViewWidth()) / 2);
        d6a d6a = nc3.i;
        if (d6a instanceof ipa) {
            ipa = (ipa) d6a;
        } else {
            ipa = null;
        }
        if (ipa != null) {
            Size G = ipa.G();
            Intrinsics.checkNotNullExpressionValue(G, "getFileVideoSize(...)");
            z = ewi.f(G, ewi.b("2K"));
        } else {
            z = false;
        }
        xmm xmm = xmm.f12190a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        xmm.getClass();
        float g = (((float) xmm.g(j, context)) * 1.0f) / f;
        String str2 = nc3.g;
        if (str2 == null) {
            str = null;
            kg8.K("ReplaceVideoClipView", "getOrLog: filePath is null is null.", null);
        } else {
            str = str2;
        }
        if (str != null) {
            VideoClipExtractView videoClipExtractView = this.e;
            videoClipExtractView.d(g, str, z);
            frameLayout.addView(videoClipExtractView, layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(b2, a2);
            ReplaceVideoMaskView replaceVideoMaskView = this.c;
            frameLayout.addView(replaceVideoMaskView, layoutParams3);
            replaceVideoMaskView.b = 0.0f;
            replaceVideoMaskView.c = (float) (b2 - getBorderViewWidth());
            replaceVideoMaskView.invalidate();
            View view = new View(getContext());
            view.setBackgroundResource(R$drawable.videoeditor_replace_clip_select_border);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(borderViewWidth, a2);
            layoutParams4.addRule(14);
            layoutParams4.topMargin = i;
            view.setLayoutParams(layoutParams4);
            addView(view);
            getTimeLineSpanImageView().setImageResource(R$drawable.videoeditor_timeline_axis);
            getTimeLineSpanImageView().setForceDarkAllowed(false);
            addView(getTimeLineSpanImageView(), new RelativeLayout.LayoutParams(-2, i2));
            setTimelineSpanImageViewPlayProgress(0.0f);
        }
    }

    public final j9e getOnClipViewScrollListener() {
        return this.f15783a;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f15783a = null;
    }

    public final void setOnClipViewScrollListener(j9e j9e) {
        this.f15783a = j9e;
    }

    public final void setTimelineSpanImageViewPlayProgress(float f) {
        RelativeLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = getTimeLineSpanImageView().getLayoutParams();
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            int i = getContext().getResources().getDisplayMetrics().widthPixels;
            int borderViewWidth = getBorderViewWidth();
            layoutParams.setMarginStart((((i - borderViewWidth) / 2) + ((int) (f * ((float) borderViewWidth)))) - ogj.a(2));
            getTimeLineSpanImageView().requestLayout();
        }
    }
}
