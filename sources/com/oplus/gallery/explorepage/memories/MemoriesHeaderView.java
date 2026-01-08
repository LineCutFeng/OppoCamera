package com.oplus.gallery.explorepage.memories;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.rg4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: MemoriesHeaderView.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'B\u001b\b\u0016\u0012\u0006\u0010%\u001a\u00020$\u0012\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b&\u0010*B#\b\u0016\u0012\u0006\u0010%\u001a\u00020$\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b&\u0010-J\u0018\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0007\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001b\u0010\t\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010#\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u001f¨\u0006."}, d2 = {"Lcom/oplus/gallery/explorepage/memories/MemoriesHeaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/Function0;", "", Constants.METHOD_CALLBACK, "setClickCallback", "Landroid/graphics/drawable/Drawable;", "cover", "setCover", "backgroundCover", "setBackgroundCover", "", "title", "setTitle", "subtitle", "setSubTitle", "Landroid/view/ViewGroup;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getHeaderContainer", "()Landroid/view/ViewGroup;", "headerContainer", "b", "getCover", "Landroid/widget/ImageView;", "c", "getBackgroundCover", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", "d", "getTitleTextView", "()Landroid/widget/TextView;", "titleTextView", "e", "getDateTextView", "dateTextView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMemoriesHeaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoriesHeaderView.kt\ncom/oplus/gallery/explorepage/memories/MemoriesHeaderView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,106:1\n262#2,2:107\n*S KotlinDebug\n*F\n+ 1 MemoriesHeaderView.kt\ncom/oplus/gallery/explorepage/memories/MemoriesHeaderView\n*L\n104#1:107,2\n*E\n"})
/* loaded from: classes8.dex */
public final class MemoriesHeaderView extends ConstraintLayout {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13931a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public Function0<Unit> f;

    /* compiled from: MemoriesHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ImageView> {
        final /* synthetic */ MemoriesHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MemoriesHeaderView memoriesHeaderView) {
            super(0);
            this.this$0 = memoriesHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.getHeaderContainer().findViewById(R$id.memories_background);
        }
    }

    /* compiled from: MemoriesHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<ViewGroup> {
        final /* synthetic */ MemoriesHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MemoriesHeaderView memoriesHeaderView) {
            super(0);
            this.this$0 = memoriesHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            return (ViewGroup) this.this$0.getHeaderContainer().findViewById(R$id.memories_cover);
        }
    }

    /* compiled from: MemoriesHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<TextView> {
        final /* synthetic */ MemoriesHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MemoriesHeaderView memoriesHeaderView) {
            super(0);
            this.this$0 = memoriesHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.getHeaderContainer().findViewById(R$id.memories_date_text);
        }
    }

    /* compiled from: MemoriesHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<ViewGroup> {
        final /* synthetic */ MemoriesHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MemoriesHeaderView memoriesHeaderView) {
            super(0);
            this.this$0 = memoriesHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            View inflate = LayoutInflater.from(this.this$0.getContext()).inflate(R$layout.main_memories_header_view_layout, (ViewGroup) this.this$0, true);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) inflate;
        }
    }

    /* compiled from: MemoriesHeaderView.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<TextView> {
        final /* synthetic */ MemoriesHeaderView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MemoriesHeaderView memoriesHeaderView) {
            super(0);
            this.this$0 = memoriesHeaderView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.getHeaderContainer().findViewById(R$id.memories_title_text);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public MemoriesHeaderView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ImageView getBackgroundCover() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final ViewGroup getCover() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final TextView getDateTextView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* access modifiers changed from: private */
    public final ViewGroup getHeaderContainer() {
        return (ViewGroup) this.f13931a.getValue();
    }

    private final TextView getTitleTextView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void setBackgroundCover(Drawable drawable) {
        getBackgroundCover().setBackground(drawable);
    }

    public final void setClickCallback(Function0<Unit> function0) {
        this.f = function0;
    }

    public final void setCover(Drawable drawable) {
        getCover().setBackground(drawable);
    }

    public final void setSubTitle(String str) {
        boolean z;
        getDateTextView().setText(str);
        TextView dateTextView = getDateTextView();
        int i = 0;
        if (str == null || StringsKt.isBlank(str)) {
            z = true;
        } else {
            z = false;
        }
        if (!(!z)) {
            i = 8;
        }
        dateTextView.setVisibility(i);
    }

    public final void setTitle(String str) {
        getTitleTextView().setText(str);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public MemoriesHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13931a = LazyKt.lazy(new d(this));
        this.b = LazyKt.lazy(new b(this));
        this.c = LazyKt.lazy(new a(this));
        this.d = LazyKt.lazy(new e(this));
        this.e = LazyKt.lazy(new c(this));
        Button button = (Button) getHeaderContainer().findViewById(R$id.memories_play_button);
        button.setOnClickListener(new rg4(1, this, button));
        bt7.a(null, button, new COUIPressFeedbackHelper(button, 0));
    }
}
