package com.coui.appcompat.completeview;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.annotation.StringRes;
import com.coui.appcompat.grid.COUIPercentWidthLinearLayout;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.component.R$id;
import com.support.component.R$layout;
import com.support.component.R$raw;
import com.support.component.R$styleable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COUICompleteStateView.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001@B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0018\u0010/\u001a\u0002002\u000e\u00101\u001a\n\u0012\u0004\u0012\u000203\u0018\u000102H\u0014J\u0006\u00104\u001a\u00020\u000bJ\b\u00105\u001a\u000200H\u0014J\b\u00106\u001a\u000200H\u0014J\u0006\u00107\u001a\u000200J\u000e\u00108\u001a\u0002002\u0006\u00109\u001a\u00020:J\u0010\u00108\u001a\u0002002\b\b\u0001\u0010;\u001a\u00020\u0007J\u000e\u0010<\u001a\u0002002\u0006\u0010=\u001a\u00020:J\u0010\u0010<\u001a\u0002002\b\b\u0001\u0010;\u001a\u00020\u0007J\u0010\u0010>\u001a\u0002002\u0006\u0010?\u001a\u00020\u0007H\u0002R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u000f\u001a\u0004\b \u0010!R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010*\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b,\u0010\u000f\u001a\u0004\b+\u0010!R\u0010\u0010-\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/coui/appcompat/completeview/COUICompleteStateView;", "Lcom/coui/appcompat/grid/COUIPercentWidthLinearLayout;", "context", "Landroid/content/Context;", "attributes", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "animView", "Lcom/oplus/anim/EffectiveAnimationView;", "getAnimView", "()Lcom/oplus/anim/EffectiveAnimationView;", "animView$delegate", "Lkotlin/Lazy;", "autoPlay", "", "getAutoPlay", "()Z", "setAutoPlay", "(Z)V", "value", "completeType", "getCompleteType", "()I", "setCompleteType", "(I)V", "failedAnimRes", "rawAnimRes", "subTitle", "Landroid/widget/TextView;", "getSubTitle", "()Landroid/widget/TextView;", "subTitle$delegate", "subtitleText", "", "getSubtitleText", "()Ljava/lang/String;", "setSubtitleText", "(Ljava/lang/String;)V", "successAnimRes", "title", "getTitle", "title$delegate", "titleText", "waitAnimRes", "dispatchRestoreInstanceState", "", TtmlNode.RUBY_CONTAINER, "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "getAnimationView", "onAttachedToWindow", "onDetachedFromWindow", "playAnimatorRes", "setSubtitle", "subTitleStr", "", "res", "setTitleText", "titleStr", "updateAnimRes", "rawRes", "Companion", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUICompleteStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUICompleteStateView.kt\ncom/coui/appcompat/completeview/COUICompleteStateView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,195:1\n273#2:196\n254#2,2:197\n254#2,2:199\n254#2,2:201\n254#2,2:203\n*S KotlinDebug\n*F\n+ 1 COUICompleteStateView.kt\ncom/coui/appcompat/completeview/COUICompleteStateView\n*L\n147#1:196\n167#1:197,2\n174#1:199,2\n181#1:201,2\n188#1:203,2\n*E\n"})
/* loaded from: classes5.dex */
public final class COUICompleteStateView extends COUIPercentWidthLinearLayout {
    public static final int COMPLETE_TYPE_DEFAULT = 0;
    public static final int COMPLETE_TYPE_FAILED = 2;
    public static final int COMPLETE_TYPE_SUCCESS = 1;
    public static final int COMPLETE_TYPE_WAIT = 3;
    public static final Companion Companion = new Companion(null);
    private final Lazy animView$delegate;
    private boolean autoPlay;
    private int completeType;
    private final int failedAnimRes;
    private int rawAnimRes;
    private final Lazy subTitle$delegate;
    private String subtitleText;
    private final int successAnimRes;
    private final Lazy title$delegate;
    private String titleText;
    private final int waitAnimRes;

    /* compiled from: COUICompleteStateView.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/coui/appcompat/completeview/COUICompleteStateView$Companion;", "", "()V", "COMPLETE_TYPE_DEFAULT", "", "COMPLETE_TYPE_FAILED", "COMPLETE_TYPE_SUCCESS", "COMPLETE_TYPE_WAIT", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICompleteStateView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final EffectiveAnimationView getAnimView() {
        Object value = this.animView$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-animView>(...)");
        return (EffectiveAnimationView) value;
    }

    private final TextView getSubTitle() {
        Object value = this.subTitle$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-subTitle>(...)");
        return (TextView) value;
    }

    private final TextView getTitle() {
        Object value = this.title$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-title>(...)");
        return (TextView) value;
    }

    private final void updateAnimRes(int i) {
        if (i > 0) {
            this.rawAnimRes = i;
        }
    }

    public final EffectiveAnimationView getAnimationView() {
        return getAnimView();
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final int getCompleteType() {
        return this.completeType;
    }

    public final String getSubtitleText() {
        return this.subtitleText;
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        if (this.autoPlay) {
            if (getAnimView().getVisibility() == 4) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                playAnimatorRes();
            }
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (getAnimView().isAnimating()) {
            getAnimView().cancelAnimation();
        }
    }

    public final void playAnimatorRes() {
        if (getAnimView().isAnimating()) {
            getAnimView().cancelAnimation();
        }
        if (this.rawAnimRes > 0) {
            getAnimView().setAnimation(this.rawAnimRes);
            getAnimView().playAnimation();
        }
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setCompleteType(int i) {
        if (i != this.completeType) {
            this.completeType = i;
            if (i == 1) {
                updateAnimRes(this.successAnimRes);
            } else if (i == 2) {
                updateAnimRes(this.failedAnimRes);
            } else if (i == 3) {
                updateAnimRes(this.waitAnimRes);
            }
            requestLayout();
        }
    }

    public final void setSubtitle(@StringRes int i) {
        TextView subTitle = getSubTitle();
        subTitle.setText(i);
        CharSequence text = subTitle.getText();
        int i2 = 0;
        if (!(!(text == null || text.length() == 0))) {
            i2 = 8;
        }
        subTitle.setVisibility(i2);
    }

    public final void setSubtitleText(String str) {
        this.subtitleText = str;
    }

    public final void setTitleText(@StringRes int i) {
        TextView title = getTitle();
        title.setText(i);
        CharSequence text = title.getText();
        int i2 = 0;
        if (!(!(text == null || text.length() == 0))) {
            i2 = 8;
        }
        title.setVisibility(i2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICompleteStateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICompleteStateView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ COUICompleteStateView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICompleteStateView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.successAnimRes = R$raw.complete_page_success_anim;
        this.failedAnimRes = R$raw.complete_page_fail_anim;
        this.waitAnimRes = R$raw.complete_page_wait_anim;
        this.title$delegate = LazyKt.lazy(new Function0<TextView>(this) { // from class: com.coui.appcompat.completeview.COUICompleteStateView$title$2
            final /* synthetic */ COUICompleteStateView this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.complete_title);
            }
        });
        this.subTitle$delegate = LazyKt.lazy(new Function0<TextView>(this) { // from class: com.coui.appcompat.completeview.COUICompleteStateView$subTitle$2
            final /* synthetic */ COUICompleteStateView this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.complete_subtitle);
            }
        });
        this.animView$delegate = LazyKt.lazy(new Function0<EffectiveAnimationView>(this) { // from class: com.coui.appcompat.completeview.COUICompleteStateView$animView$2
            final /* synthetic */ COUICompleteStateView this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final EffectiveAnimationView invoke() {
                return (EffectiveAnimationView) this.this$0.findViewById(R$id.complete_anim);
            }
        });
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        LayoutInflater.from(context).inflate(R$layout.coui_component_complete_state, this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICompleteStateView, i, i2);
        this.autoPlay = obtainStyledAttributes.getBoolean(R$styleable.COUICompleteStateView_anim_autoPlay, true);
        this.titleText = obtainStyledAttributes.getString(R$styleable.COUICompleteStateView_titleText);
        this.subtitleText = obtainStyledAttributes.getString(R$styleable.COUICompleteStateView_subtitleText);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.COUICompleteStateView_anim_rawRes, 0);
        if (resourceId > 0) {
            updateAnimRes(resourceId);
        } else {
            setCompleteType(obtainStyledAttributes.getInteger(R$styleable.COUICompleteStateView_completeType, 0));
        }
        obtainStyledAttributes.recycle();
        getTitle().setText(this.titleText);
        getSubTitle().setText(this.subtitleText);
    }

    public final void setSubtitle(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "subTitleStr");
        TextView subTitle = getSubTitle();
        subTitle.setText(charSequence);
        CharSequence text = subTitle.getText();
        int i = 0;
        if (!(!(text == null || text.length() == 0))) {
            i = 8;
        }
        subTitle.setVisibility(i);
    }

    public final void setTitleText(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "titleStr");
        TextView title = getTitle();
        title.setText(charSequence);
        CharSequence text = title.getText();
        int i = 0;
        if (!(!(text == null || text.length() == 0))) {
            i = 8;
        }
        title.setVisibility(i);
    }

    @Override // android.view.View, android.view.ViewGroup
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
    }
}
