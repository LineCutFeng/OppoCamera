package com.oplus.gallery.timelinepage.footer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.umn;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.timeline.view.TimelineCountTextView;
import com.oplus.gallery.timelinepage.R$id;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* compiled from: TimelineFooterLayout.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002R+\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028F@FX\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0017\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8FX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0011\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/oplus/gallery/timelinepage/footer/TimelineFooterLayout;", "Landroid/widget/LinearLayout;", "", "interactionDisabled", "", "setInteractionDisabled", "visible", "setCountViewVisible", "<set-?>", com.baidu.mapauto.auth.net.a.b, "Lkotlin/properties/ReadWriteProperty;", "isEmptyPageMode", "()Z", "setEmptyPageMode", "(Z)V", "", "b", "Lkotlin/Lazy;", "getFooterViewPaddingTop", "()I", "footerViewPaddingTop", "c", "getFooterViewPaddingBottom", "footerViewPaddingBottom", "Lcom/oplus/aiunit/vision/umn;", "Lcom/oplus/gallery/timelinepage/footer/TimeLineFooterCloudSyncTipsContainer;", "d", "getCloudSyncStateViewStub", "()Lcom/oplus/aiunit/vision/umn;", "cloudSyncStateViewStub", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineCountTextView;", "e", "getTimelineCountView", "()Lcom/oplus/gallery/business_lib/timeline/view/TimelineCountTextView;", "timelineCountView", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimelineFooterLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineFooterLayout.kt\ncom/oplus/gallery/timelinepage/footer/TimelineFooterLayout\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,191:1\n33#2,3:192\n262#3,2:195\n*S KotlinDebug\n*F\n+ 1 TimelineFooterLayout.kt\ncom/oplus/gallery/timelinepage/footer/TimelineFooterLayout\n*L\n46#1:192,3\n160#1:195,2\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineFooterLayout extends LinearLayout {
    public static final /* synthetic */ KProperty<Object>[] f = {it1.a(TimelineFooterLayout.class, "isEmptyPageMode", "isEmptyPageMode()Z", 0)};

    /* renamed from: a  reason: collision with root package name */
    public final d f15594a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    /* compiled from: TimelineFooterLayout.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<umn<TimeLineFooterCloudSyncTipsContainer>> {
        final /* synthetic */ TimelineFooterLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TimelineFooterLayout timelineFooterLayout) {
            super(0);
            this.this$0 = timelineFooterLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final umn<TimeLineFooterCloudSyncTipsContainer> invoke() {
            View findViewById = this.this$0.findViewById(R$id.timeline_cloudsync_tips_stub);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            return new umn<>((ViewStub) findViewById);
        }
    }

    /* compiled from: TimelineFooterLayout.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineFooterLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TimelineFooterLayout timelineFooterLayout) {
            super(0);
            this.this$0 = timelineFooterLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.base_timeline_footerview_padding_bottom));
        }
    }

    /* compiled from: TimelineFooterLayout.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineFooterLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TimelineFooterLayout timelineFooterLayout) {
            super(0);
            this.this$0 = timelineFooterLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.base_timeline_footerview_padding_top));
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 TimelineFooterLayout.kt\ncom/oplus/gallery/timelinepage/footer/TimelineFooterLayout\n*L\n1#1,73:1\n47#2,4:74\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineFooterLayout f15595a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Boolean bool, TimelineFooterLayout timelineFooterLayout) {
            super(bool);
            this.f15595a = timelineFooterLayout;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            TimeLineFooterCloudSyncTipsContainer timeLineFooterCloudSyncTipsContainer;
            Intrinsics.checkNotNullParameter(kProperty, "property");
            if (bool2.booleanValue() ^ bool.booleanValue()) {
                TimelineFooterLayout timelineFooterLayout = this.f15595a;
                if (timelineFooterLayout.f15594a.getValue(timelineFooterLayout, TimelineFooterLayout.f[0]).booleanValue() && (timeLineFooterCloudSyncTipsContainer = (TimeLineFooterCloudSyncTipsContainer) timelineFooterLayout.getCloudSyncStateViewStub().b) != null) {
                    timeLineFooterCloudSyncTipsContainer.c();
                }
            }
        }
    }

    /* compiled from: TimelineFooterLayout.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<TimelineCountTextView> {
        final /* synthetic */ TimelineFooterLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TimelineFooterLayout timelineFooterLayout) {
            super(0);
            this.this$0 = timelineFooterLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TimelineCountTextView invoke() {
            return (TimelineCountTextView) this.this$0.findViewById(R$id.timeline_item_count);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineFooterLayout(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* access modifiers changed from: private */
    public final umn<TimeLineFooterCloudSyncTipsContainer> getCloudSyncStateViewStub() {
        return (umn) this.d.getValue();
    }

    private final int getFooterViewPaddingBottom() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final int getFooterViewPaddingTop() {
        return ((Number) this.b.getValue()).intValue();
    }

    @Override // android.view.View, android.view.ViewGroup
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (getAlpha() == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public final TimelineCountTextView getTimelineCountView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TimelineCountTextView) value;
    }

    public final void setCountViewVisible(boolean z) {
        int i;
        TimelineCountTextView timelineCountView = getTimelineCountView();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        timelineCountView.setVisibility(i);
    }

    public final void setEmptyPageMode(boolean z) {
        this.f15594a.setValue(this, f[0], Boolean.valueOf(z));
    }

    public final void setInteractionDisabled(boolean z) {
        TimeLineFooterCloudSyncTipsContainer timeLineFooterCloudSyncTipsContainer = getCloudSyncStateViewStub().b;
        if (timeLineFooterCloudSyncTipsContainer != null) {
            timeLineFooterCloudSyncTipsContainer.setInteractionDisabled(z);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineFooterLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineFooterLayout(Context context, AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TimelineFooterLayout(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            kotlin.properties.Delegates r3 = kotlin.properties.Delegates.INSTANCE
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            com.oplus.gallery.timelinepage.footer.TimelineFooterLayout$d r4 = new com.oplus.gallery.timelinepage.footer.TimelineFooterLayout$d
            r4.<init>(r3, r1)
            r1.f15594a = r4
            com.oplus.gallery.timelinepage.footer.TimelineFooterLayout$c r3 = new com.oplus.gallery.timelinepage.footer.TimelineFooterLayout$c
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.b = r3
            com.oplus.gallery.timelinepage.footer.TimelineFooterLayout$b r3 = new com.oplus.gallery.timelinepage.footer.TimelineFooterLayout$b
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.c = r3
            com.oplus.gallery.timelinepage.footer.TimelineFooterLayout$a r3 = new com.oplus.gallery.timelinepage.footer.TimelineFooterLayout$a
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.d = r3
            com.oplus.gallery.timelinepage.footer.TimelineFooterLayout$e r3 = new com.oplus.gallery.timelinepage.footer.TimelineFooterLayout$e
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.e = r3
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            int r3 = com.oplus.gallery.timelinepage.R$layout.base_timeline_footer_layout
            r4 = 1
            r2.inflate(r3, r1, r4)
            r1.setOrientation(r4)
            android.content.res.Resources r2 = r1.getResources()
            int r3 = com.oplus.gallery.business_lib.R$dimen.base_timeline_cloudsync_tips_padding_horizontal
            int r2 = r2.getDimensionPixelSize(r3)
            int r3 = r1.getFooterViewPaddingTop()
            int r4 = r1.getFooterViewPaddingBottom()
            r1.setPadding(r2, r3, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.timelinepage.footer.TimelineFooterLayout.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
