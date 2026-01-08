package com.oplus.gallery.albumsetpage.travel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelHeaderView.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 B\u001b\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001f\u0010#B#\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b\u001f\u0010&J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0003\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001c\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0018¨\u0006'"}, d2 = {"Lcom/oplus/gallery/albumsetpage/travel/TravelHeaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/graphics/drawable/Drawable;", "cover", "", "setCover", "", "title", "setTitle", "subtitle", "setSubTitleDate", "Landroid/view/ViewGroup;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getHeaderContainer", "()Landroid/view/ViewGroup;", "headerContainer", "Landroid/widget/ImageView;", "b", "getCover", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", "c", "getTitleTextView", "()Landroid/widget/TextView;", "titleTextView", "d", "getDateTextView", "dateTextView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class TravelHeaderView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13444a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    /* compiled from: TravelHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ImageView> {
        final /* synthetic */ TravelHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TravelHeaderView travelHeaderView) {
            super(0);
            this.this$0 = travelHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.getHeaderContainer().findViewById(R$id.travel_cover);
        }
    }

    /* compiled from: TravelHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<TextView> {
        final /* synthetic */ TravelHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TravelHeaderView travelHeaderView) {
            super(0);
            this.this$0 = travelHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.getHeaderContainer().findViewById(R$id.travel_date_text);
        }
    }

    /* compiled from: TravelHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<ViewGroup> {
        final /* synthetic */ TravelHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TravelHeaderView travelHeaderView) {
            super(0);
            this.this$0 = travelHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            View inflate = LayoutInflater.from(this.this$0.getContext()).inflate(R$layout.albumsetpage_main_travel_header_view_layout, (ViewGroup) this.this$0, true);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) inflate;
        }
    }

    /* compiled from: TravelHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<TextView> {
        final /* synthetic */ TravelHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TravelHeaderView travelHeaderView) {
            super(0);
            this.this$0 = travelHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.getHeaderContainer().findViewById(R$id.travel_title_text);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public TravelHeaderView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ImageView getCover() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView getDateTextView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* access modifiers changed from: private */
    public final ViewGroup getHeaderContainer() {
        return (ViewGroup) this.f13444a.getValue();
    }

    private final TextView getTitleTextView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void setCover(Drawable drawable) {
        getCover().setImageDrawable(drawable);
    }

    public final void setSubTitleDate(String str) {
        Intrinsics.checkNotNullParameter(str, "subtitle");
        getDateTextView().setText(str);
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        getTitleTextView().setText(str);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public TravelHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TravelHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13444a = LazyKt.lazy(new c(this));
        this.b = LazyKt.lazy(new a(this));
        this.c = LazyKt.lazy(new d(this));
        this.d = LazyKt.lazy(new b(this));
    }
}
