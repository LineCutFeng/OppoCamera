package com.oplus.gallery.sharedalbumpage.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.de8;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ppg;
import com.oplus.aiunit.vision.wgk;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.framework.datatmp.R$drawable;
import com.oplus.gallery.standard_lib.ui.prompt.SingleActionTopTipView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTimelineTopTipView.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0010\u0010\u0014B#\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0010\u0010\u0017R<\u0010\r\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\u0004\u0012\u00020\u00060\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/widget/SharedAlbumTimelineTopTipView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "", "", "", "", "f", "Lkotlin/jvm/functions/Function1;", "getOnViewDetachTrack", "()Lkotlin/jvm/functions/Function1;", "setOnViewDetachTrack", "(Lkotlin/jvm/functions/Function1;)V", "onViewDetachTrack", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumTimelineTopTipView extends FrameLayout {
    public static final /* synthetic */ int g = 0;
    public TimelineView c;
    public long d;

    /* renamed from: a  reason: collision with root package name */
    public final PathInterpolator f15443a = new PathInterpolator(0.3f, 0.0f, 0.1f, 0.0f);
    public final b b = new b(this, Looper.getMainLooper());
    public Map<String, Object> e = new LinkedHashMap();
    public Function1<? super Map<String, ? extends Object>, Unit> f = c.INSTANCE;

    /* compiled from: SharedAlbumTimelineTopTipView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SharedAlbumTimelineTopTipView f15444a;

        public a(SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView) {
            this.f15444a = sharedAlbumTimelineTopTipView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView = this.f15444a;
            sharedAlbumTimelineTopTipView.setVisibility(8);
            sharedAlbumTimelineTopTipView.setAlpha(0.0f);
            sharedAlbumTimelineTopTipView.removeAllViews();
            sharedAlbumTimelineTopTipView.e.put("end_type", 2);
            sharedAlbumTimelineTopTipView.e.put("duration", Long.valueOf(System.currentTimeMillis() - sharedAlbumTimelineTopTipView.d));
            sharedAlbumTimelineTopTipView.getOnViewDetachTrack().invoke(sharedAlbumTimelineTopTipView.e);
        }
    }

    /* compiled from: SharedAlbumTimelineTopTipView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SharedAlbumTimelineTopTipView f15445a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView, Looper looper) {
            super(looper);
            this.f15445a = sharedAlbumTimelineTopTipView;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            if (message.what == 111) {
                int i = SharedAlbumTimelineTopTipView.g;
                this.f15445a.a(true);
                return;
            }
            super.handleMessage(message);
        }
    }

    /* compiled from: SharedAlbumTimelineTopTipView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Map<String, ? extends Object>, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map) {
            invoke(map);
            return Unit.INSTANCE;
        }

        public final void invoke(Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, "<anonymous parameter 0>");
            kg8.e("SharedAlbumTimelineTopTipView", "onViewDetachTrack", null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumTimelineTopTipView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(boolean z) {
        this.b.removeMessages(111);
        if (!z) {
            setVisibility(8);
            setAlpha(0.0f);
            removeAllViews();
            this.e.put("end_type", 0);
            this.e.put("duration", Long.valueOf(System.currentTimeMillis() - this.d));
            this.f.invoke(this.e);
            return;
        }
        animate().alpha(0.0f).setDuration(500).setListener(new a(this)).setInterpolator(this.f15443a).start();
    }

    public final void b(Function0 function0, String str, String str2) {
        boolean z;
        boolean z2;
        jt1<?> jt1;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, TrackHelper.KEY_ACTION_NAME);
        Intrinsics.checkNotNullParameter(function0, "click");
        removeAllViews();
        TimelineView timelineView = this.c;
        if (timelineView != null) {
            if (timelineView.w()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                TimelineView timelineView2 = this.c;
                if (timelineView2 == null || (jt1 = timelineView2.n.d) == null || jt1.j != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    SingleActionTopTipView singleActionTopTipView = new SingleActionTopTipView(context, null, 0, 14);
                    singleActionTopTipView.setIconDrawable(R$drawable.icon_warning);
                    singleActionTopTipView.setContentText(str);
                    ppg ppg = new ppg(function0, 3);
                    View findViewById = singleActionTopTipView.findViewById(R$id.tv_top_tip_action_btn);
                    Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                    TextView textView = (TextView) findViewById;
                    Intrinsics.checkNotNullParameter(textView, "actionButton");
                    if (TextUtils.isEmpty(str2)) {
                        textView.setVisibility(8);
                        textView.setOnClickListener(null);
                    } else {
                        textView.setVisibility(0);
                        textView.setText(str2);
                        textView.setOnClickListener(new de8(ppg, 1));
                    }
                    singleActionTopTipView.setLayoutSetEnable(true);
                    singleActionTopTipView.invalidate();
                    View findViewById2 = singleActionTopTipView.findViewById(R$id.top_tips);
                    int dimensionPixelSize = singleActionTopTipView.getResources().getDimensionPixelSize(R$dimen.common_top_tip_content_margin_start);
                    findViewById2.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
                    findViewById2.setBackgroundResource(com.oplus.gallery.basebiz.R$drawable.base_shape_top_tips);
                    ViewPropertyAnimator listener = animate().alpha(1.0f).setDuration(500).setListener(new wgk(this, singleActionTopTipView));
                    PathInterpolator pathInterpolator = this.f15443a;
                    listener.setInterpolator(pathInterpolator).start();
                    singleActionTopTipView.animate().alpha(1.0f).setDuration(260).setInterpolator(pathInterpolator).setStartDelay(130);
                    b bVar = this.b;
                    bVar.removeMessages(111);
                    bVar.sendEmptyMessageDelayed(111, 7000);
                    this.d = System.currentTimeMillis();
                    this.e = MapsKt.mutableMapOf(TuplesKt.to("text", str), TuplesKt.to("button", str2));
                    return;
                }
            }
        }
        kg8.e("SharedAlbumTimelineTopTipView", "show top view error", null);
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.util.Map<java.lang.String, ? extends java.lang.Object>, kotlin.Unit>, kotlin.jvm.functions.Function1<java.util.Map<java.lang.String, ? extends java.lang.Object>, kotlin.Unit> */
    public final Function1<Map<String, ? extends Object>, Unit> getOnViewDetachTrack() {
        return this.f;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a(false);
        kg8.e("SharedAlbumTimelineTopTipView", "onDetachedFromWindow", null);
    }

    public final void setOnViewDetachTrack(Function1<? super Map<String, ? extends Object>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.f = function1;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumTimelineTopTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumTimelineTopTipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
