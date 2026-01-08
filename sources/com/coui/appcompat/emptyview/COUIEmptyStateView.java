package com.coui.appcompat.emptyview;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Size;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import com.coui.appcompat.accessibilityutil.COUIAccessibilityUtil;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.emptyview.R$dimen;
import com.support.emptyview.R$id;
import com.support.emptyview.R$layout;
import com.support.emptyview.R$styleable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: COUIEmptyStateView.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 x2\u00020\u0001:\u0001xB/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010P\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020\u0007H\u0002J\u0006\u0010R\u001a\u00020SJ\u0018\u0010T\u001a\u00020S2\u000e\u0010U\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010VH\u0014J\u0010\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u0007H\u0002J\u001c\u0010[\u001a\u00020\u00072\b\b\u0002\u0010\\\u001a\u00020\u00072\b\b\u0002\u0010]\u001a\u00020\u0007H\u0002J\u0010\u0010^\u001a\u00020_2\u0006\u0010Z\u001a\u00020\u0007H\u0002J\b\u0010`\u001a\u00020SH\u0014J0\u0010a\u001a\u00020S2\u0006\u0010b\u001a\u00020(2\u0006\u0010c\u001a\u00020\u00072\u0006\u0010d\u001a\u00020\u00072\u0006\u0010e\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u0007H\u0014J\u0018\u0010g\u001a\u00020S2\u0006\u0010h\u001a\u00020\u00072\u0006\u0010i\u001a\u00020\u0007H\u0014J\u0006\u0010j\u001a\u00020SJ\u0010\u0010\u0015\u001a\u00020S2\b\b\u0001\u0010k\u001a\u00020\u0007J\u000e\u0010l\u001a\u00020S2\u0006\u0010m\u001a\u00020\u0007J\u000e\u0010n\u001a\u00020S2\u0006\u0010o\u001a\u00020pJ\u0010\u0010q\u001a\u00020S2\b\b\u0001\u0010k\u001a\u00020\u0007J\u0010\u0010N\u001a\u00020S2\b\b\u0001\u0010k\u001a\u00020\u0007J\u0014\u0010r\u001a\u00020\u0007*\u00020s2\u0006\u0010m\u001a\u00020\u0007H\u0002J\u0014\u0010t\u001a\u00020S*\u00020u2\u0006\u0010;\u001a\u00020\u0007H\u0002J\u0014\u0010t\u001a\u00020S*\u00020u2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J\u0016\u0010v\u001a\u00020S*\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\u0014\u0010w\u001a\u00020S*\u00020u2\u0006\u00108\u001a\u00020\u0007H\u0002R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010\u001f\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b#\u0010\u000f\u001a\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR\u001a\u0010'\u001a\u00020(X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010/\u001a\u00020\u00018BX\u0002¢\u0006\f\n\u0004\b2\u0010\u000f\u001a\u0004\b0\u00101R$\u00103\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001c\"\u0004\b5\u0010\u001eR\u000e\u00106\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R$\u00108\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001c\"\u0004\b:\u0010\u001eR$\u0010;\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001c\"\u0004\b=\u0010\u001eR\u001b\u0010>\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b@\u0010\u000f\u001a\u0004\b?\u0010\rR$\u0010A\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0014\"\u0004\bC\u0010\u0016R\u001b\u0010D\u001a\u00020E8BX\u0002¢\u0006\f\n\u0004\bH\u0010\u000f\u001a\u0004\bF\u0010GR\u001b\u0010I\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\bK\u0010\u000f\u001a\u0004\bJ\u0010\rR$\u0010L\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0014\"\u0004\bN\u0010\u0016R\u000e\u0010O\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006y"}, d2 = {"Lcom/coui/appcompat/emptyview/COUIEmptyStateView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "actionBt", "Landroid/widget/TextView;", "getActionBt", "()Landroid/widget/TextView;", "actionBt$delegate", "Lkotlin/Lazy;", "value", "", "actionText", "getActionText", "()Ljava/lang/String;", "setActionText", "(Ljava/lang/String;)V", "animFileName", "getAnimFileName", "setAnimFileName", "animHeight", "getAnimHeight", "()I", "setAnimHeight", "(I)V", "animView", "Lcom/coui/appcompat/emptyview/EmptyStateAnimView;", "getAnimView", "()Lcom/coui/appcompat/emptyview/EmptyStateAnimView;", "animView$delegate", "animWidth", "getAnimWidth", "setAnimWidth", "autoPlay", "", "getAutoPlay", "()Z", "setAutoPlay", "(Z)V", "defaultAnimHeight", "defaultAnimWidth", "emptyStateGroup", "getEmptyStateGroup", "()Landroid/widget/LinearLayout;", "emptyStateGroup$delegate", "emptyViewSizeType", "getEmptyViewSizeType", "setEmptyViewSizeType", "heightThresholdMedium", "heightThresholdSmall", "imageRes", "getImageRes", "setImageRes", "rawAnimRes", "getRawAnimRes", "setRawAnimRes", "subTitle", "getSubTitle", "subTitle$delegate", "subtitleText", "getSubtitleText", "setSubtitleText", "textContent", "Lcom/coui/appcompat/statement/COUIMaxHeightScrollView;", "getTextContent", "()Lcom/coui/appcompat/statement/COUIMaxHeightScrollView;", "textContent$delegate", "title", "getTitle", "title$delegate", "titleText", "getTitleText", "setTitleText", "widthThresholdMedium", "calculateTopMargin", "groupHeight", "cancelAnimation", "", "dispatchRestoreInstanceState", TtmlNode.RUBY_CONTAINER, "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "getAnimTargetSize", "Landroid/util/Size;", "sizeType", "getEmptyStateGroupSizeType", "width", "height", "getMarginTopHeightRatio", "", "onAttachedToWindow", "onLayout", "changed", "l", "t", "r", "b", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "playAnimation", "res", "setAnimRes", "resId", "setOnButtonClickListener", "onClickListener", "Landroid/view/View$OnClickListener;", "setSubtitle", "getDimenPx", "Landroid/view/View;", "updateAnimRes", "Lcom/oplus/anim/EffectiveAnimationView;", "updateContentOrVisibility", "updateImageRes", "Companion", "coui-support-emptyview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIEmptyStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIEmptyStateView.kt\ncom/coui/appcompat/emptyview/COUIEmptyStateView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,362:1\n254#2,2:363\n273#2:365\n254#2,2:366\n254#2,2:368\n*S KotlinDebug\n*F\n+ 1 COUIEmptyStateView.kt\ncom/coui/appcompat/emptyview/COUIEmptyStateView\n*L\n275#1:363,2\n298#1:365\n311#1:366,2\n318#1:368,2\n*E\n"})
/* loaded from: classes5.dex */
public final class COUIEmptyStateView extends LinearLayout {
    private static final float ANIM_SIZE_SCALE_VALUE_NORMAL = 1.0f;
    private static final float ANIM_SIZE_SCALE_VALUE_SMALL = 0.6f;
    public static final Companion Companion = new Companion(null);
    private static final String EMPTY_STRING = "";
    public static final int EMPTY_VIEW_SIZE_TYPE_AUTO = 0;
    public static final int EMPTY_VIEW_SIZE_TYPE_LARGE = 3;
    public static final int EMPTY_VIEW_SIZE_TYPE_MEDIUM = 2;
    public static final int EMPTY_VIEW_SIZE_TYPE_SMALL = 1;
    private static final float HEIGHT_RATIO_NORMAL = 0.45f;
    private static final float HEIGHT_RATIO_SMALL = 0.5f;
    private static final int INVALID_VALUE = -1;
    private final Lazy actionBt$delegate;
    private String actionText;
    private String animFileName;
    private int animHeight;
    private final Lazy animView$delegate;
    private int animWidth;
    private boolean autoPlay;
    private final int defaultAnimHeight;
    private final int defaultAnimWidth;
    private final Lazy emptyStateGroup$delegate;
    private int emptyViewSizeType;
    private final int heightThresholdMedium;
    private final int heightThresholdSmall;
    private int imageRes;
    private int rawAnimRes;
    private final Lazy subTitle$delegate;
    private String subtitleText;
    private final Lazy textContent$delegate;
    private final Lazy title$delegate;
    private String titleText;
    private final int widthThresholdMedium;

    /* compiled from: COUIEmptyStateView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/coui/appcompat/emptyview/COUIEmptyStateView$Companion;", "", "()V", "ANIM_SIZE_SCALE_VALUE_NORMAL", "", "ANIM_SIZE_SCALE_VALUE_SMALL", "EMPTY_STRING", "", "EMPTY_VIEW_SIZE_TYPE_AUTO", "", "EMPTY_VIEW_SIZE_TYPE_LARGE", "EMPTY_VIEW_SIZE_TYPE_MEDIUM", "EMPTY_VIEW_SIZE_TYPE_SMALL", "HEIGHT_RATIO_NORMAL", "HEIGHT_RATIO_SMALL", "INVALID_VALUE", "coui-support-emptyview_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
    public COUIEmptyStateView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int calculateTopMargin(int i) {
        return RangesKt.coerceAtLeast(MathKt.roundToInt(((float) (getMeasuredHeight() - i)) * getMarginTopHeightRatio(getEmptyStateGroupSizeType$default(this, 0, 0, 3, null))), 0);
    }

    private final TextView getActionBt() {
        Object value = this.actionBt$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-actionBt>(...)");
        return (TextView) value;
    }

    private final Size getAnimTargetSize(int i) {
        float f;
        if (i == 1) {
            f = 0.0f;
        } else if (i != 2) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        return new Size((int) (((float) this.animWidth) * f), (int) (((float) this.animHeight) * f));
    }

    private final EmptyStateAnimView getAnimView() {
        Object value = this.animView$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-animView>(...)");
        return (EmptyStateAnimView) value;
    }

    private final int getDimenPx(View view, int i) {
        return view.getContext().getResources().getDimensionPixelSize(i);
    }

    private final LinearLayout getEmptyStateGroup() {
        return (LinearLayout) this.emptyStateGroup$delegate.getValue();
    }

    private final int getEmptyStateGroupSizeType(int i, int i2) {
        int i3 = this.emptyViewSizeType;
        if (i3 != 0) {
            return i3;
        }
        if (i2 < this.heightThresholdSmall) {
            return 1;
        }
        if (i < this.widthThresholdMedium || i2 < this.heightThresholdMedium) {
            return 2;
        }
        return 3;
    }

    public static /* synthetic */ int getEmptyStateGroupSizeType$default(COUIEmptyStateView cOUIEmptyStateView, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = cOUIEmptyStateView.getMeasuredWidth();
        }
        if ((i3 & 2) != 0) {
            i2 = cOUIEmptyStateView.getMeasuredHeight();
        }
        return cOUIEmptyStateView.getEmptyStateGroupSizeType(i, i2);
    }

    private final float getMarginTopHeightRatio(int i) {
        if (i == 1) {
            return 0.5f;
        }
        return HEIGHT_RATIO_NORMAL;
    }

    private final TextView getSubTitle() {
        Object value = this.subTitle$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-subTitle>(...)");
        return (TextView) value;
    }

    private final COUIMaxHeightScrollView getTextContent() {
        Object value = this.textContent$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-textContent>(...)");
        return (COUIMaxHeightScrollView) value;
    }

    private final TextView getTitle() {
        Object value = this.title$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-title>(...)");
        return (TextView) value;
    }

    private final void updateAnimRes(EffectiveAnimationView effectiveAnimationView, int i) {
        if (i > 0) {
            effectiveAnimationView.setAnimation(i);
        }
    }

    private final void updateContentOrVisibility(TextView textView, String str) {
        boolean z;
        textView.setText(str);
        int i = 0;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!(!z)) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    private final void updateImageRes(EffectiveAnimationView effectiveAnimationView, int i) {
        if (i != 0) {
            effectiveAnimationView.setImageResource(i);
        }
    }

    public final void cancelAnimation() {
        getAnimView().cancelAnimation();
    }

    public final String getActionText() {
        return this.actionText;
    }

    public final String getAnimFileName() {
        return this.animFileName;
    }

    public final int getAnimHeight() {
        return this.animHeight;
    }

    public final int getAnimWidth() {
        return this.animWidth;
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final int getEmptyViewSizeType() {
        return this.emptyViewSizeType;
    }

    public final int getImageRes() {
        return this.imageRes;
    }

    public final int getRawAnimRes() {
        return this.rawAnimRes;
    }

    public final String getSubtitleText() {
        return this.subtitleText;
    }

    public final String getTitleText() {
        return this.titleText;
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
                getAnimView().playAnimation();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingTop = getPaddingTop() + calculateTopMargin(getEmptyStateGroup().getMeasuredHeight());
        int measuredWidth = (getMeasuredWidth() - getEmptyStateGroup().getMeasuredWidth()) / 2;
        int measuredWidth2 = getEmptyStateGroup().getMeasuredWidth() + measuredWidth;
        getEmptyStateGroup().layout(measuredWidth, paddingTop, measuredWidth2, getEmptyStateGroup().getMeasuredHeight() + paddingTop);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        getAnimView().setAnimSize(getAnimTargetSize(getEmptyStateGroupSizeType(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2))));
        measureChild(getEmptyStateGroup(), i, i2);
        if (mode != 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(getEmptyStateGroup().getMeasuredHeight(), mode);
        }
        setMeasuredDimension(i, i2);
    }

    public final void playAnimation() {
        getAnimView().playAnimation();
    }

    public final void setActionText(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        updateContentOrVisibility(getActionBt(), str);
        this.actionText = str;
    }

    public final void setAnimFileName(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        if (!Intrinsics.areEqual(str, this.animFileName)) {
            updateAnimRes(getAnimView(), str);
            this.animFileName = str;
        }
    }

    public final void setAnimHeight(int i) {
        this.animHeight = i;
    }

    public final void setAnimRes(int i) {
        updateAnimRes(getAnimView(), i);
    }

    public final void setAnimWidth(int i) {
        this.animWidth = i;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setEmptyViewSizeType(int i) {
        if (i != this.emptyViewSizeType) {
            getAnimView().requestLayout();
            this.emptyViewSizeType = i;
        }
    }

    public final void setImageRes(int i) {
        if (i != this.imageRes) {
            updateImageRes(getAnimView(), i);
            this.imageRes = i;
        }
    }

    public final void setOnButtonClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        getActionBt().setOnClickListener(onClickListener);
    }

    public final void setRawAnimRes(int i) {
        if (i != this.rawAnimRes) {
            updateAnimRes(getAnimView(), i);
            this.rawAnimRes = i;
        }
    }

    public final void setSubtitle(@StringRes int i) {
        boolean z;
        TextView subTitle = getSubTitle();
        subTitle.setText(i);
        CharSequence text = subTitle.getText();
        int i2 = 0;
        if (text == null || text.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!(!z)) {
            i2 = 8;
        }
        subTitle.setVisibility(i2);
    }

    public final void setSubtitleText(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        updateContentOrVisibility(getSubTitle(), str);
        this.subtitleText = str;
    }

    public final void setTitleText(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        updateContentOrVisibility(getTitle(), str);
        this.titleText = str;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIEmptyStateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void updateAnimRes(EffectiveAnimationView effectiveAnimationView, String str) {
        if (str.length() > 0) {
            effectiveAnimationView.setAnimation(str);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIEmptyStateView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setActionText(@StringRes int i) {
        getActionBt().setText(i);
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

    public /* synthetic */ COUIEmptyStateView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUIEmptyStateView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        this.actionText = str;
        this.titleText = str;
        this.subtitleText = str;
        this.rawAnimRes = -1;
        this.animFileName = str;
        this.imageRes = -1;
        int dimenPx = getDimenPx(this, R$dimen.coui_component_empty_anim_view_height_normal);
        this.defaultAnimHeight = dimenPx;
        int dimenPx2 = getDimenPx(this, R$dimen.coui_component_empty_anim_view_width_normal);
        this.defaultAnimWidth = dimenPx2;
        this.widthThresholdMedium = getDimenPx(this, R$dimen.coui_component_width_threshold_medium);
        this.heightThresholdMedium = getDimenPx(this, R$dimen.coui_component_height_threshold_medium);
        this.heightThresholdSmall = getDimenPx(this, R$dimen.coui_component_height_threshold_small);
        this.emptyStateGroup$delegate = LazyKt.lazy(new Function0<LinearLayout>(context) { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$emptyStateGroup$2
            final /* synthetic */ Context $context;

            {
                this.$context = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final LinearLayout invoke() {
                View inflate = View.inflate(this.$context, R$layout.coui_component_empty_state, null);
                Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
                return (LinearLayout) inflate;
            }
        });
        this.title$delegate = LazyKt.lazy(new Function0<TextView>(this) { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$title$2
            final /* synthetic */ COUIEmptyStateView this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.empty_view_title);
            }
        });
        this.subTitle$delegate = LazyKt.lazy(new Function0<TextView>(this) { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$subTitle$2
            final /* synthetic */ COUIEmptyStateView this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.empty_view_subtitle);
            }
        });
        this.actionBt$delegate = LazyKt.lazy(new Function0<TextView>(this) { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$actionBt$2
            final /* synthetic */ COUIEmptyStateView this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.empty_view_action);
            }
        });
        this.animView$delegate = LazyKt.lazy(new Function0<EmptyStateAnimView>(this) { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$animView$2
            final /* synthetic */ COUIEmptyStateView this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final EmptyStateAnimView invoke() {
                return (EmptyStateAnimView) this.this$0.findViewById(R$id.empty_view_anim);
            }
        });
        this.textContent$delegate = LazyKt.lazy(new Function0<COUIMaxHeightScrollView>(this) { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView$textContent$2
            final /* synthetic */ COUIEmptyStateView this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final COUIMaxHeightScrollView invoke() {
                return (COUIMaxHeightScrollView) this.this$0.findViewById(R$id.empty_view_content);
            }
        });
        setOverScrollMode(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(getEmptyStateGroup(), new LinearLayout.LayoutParams(-1, -2));
        COUITextViewCompatUtil.setPressRippleDrawable(getActionBt());
        getActionBt().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.coui.appcompat.emptyview.COUIEmptyStateView.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                Intrinsics.checkNotNullParameter(view, "host");
                Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(COUIAccessibilityUtil.BUTTON_CLASS_NAME);
            }
        });
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIEmptyStateView, i, i2);
        this.autoPlay = obtainStyledAttributes.getBoolean(R$styleable.COUIEmptyStateView_anim_autoPlay, false);
        String string = obtainStyledAttributes.getString(R$styleable.COUIEmptyStateView_actionText);
        if (string == null) {
            string = str;
        } else {
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.styleable.CO…tionText) ?: EMPTY_STRING");
        }
        setActionText(string);
        String string2 = obtainStyledAttributes.getString(R$styleable.COUIEmptyStateView_titleText);
        if (string2 == null) {
            string2 = str;
        } else {
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.styleable.CO…itleText) ?: EMPTY_STRING");
        }
        setTitleText(string2);
        String string3 = obtainStyledAttributes.getString(R$styleable.COUIEmptyStateView_subtitleText);
        if (string3 == null) {
            string3 = str;
        } else {
            Intrinsics.checkNotNullExpressionValue(string3, "getString(R.styleable.CO…itleText) ?: EMPTY_STRING");
        }
        setSubtitleText(string3);
        setRawAnimRes(obtainStyledAttributes.getResourceId(R$styleable.COUIEmptyStateView_anim_rawRes, -1));
        String string4 = obtainStyledAttributes.getString(R$styleable.COUIEmptyStateView_anim_fileName);
        if (string4 != null) {
            Intrinsics.checkNotNullExpressionValue(string4, "getString(R.styleable.CO…fileName) ?: EMPTY_STRING");
            str = string4;
        }
        setAnimFileName(str);
        setImageRes(obtainStyledAttributes.getResourceId(R$styleable.COUIEmptyStateView_android_src, -1));
        this.animHeight = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEmptyStateView_animHeight, dimenPx);
        this.animWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEmptyStateView_animWidth, dimenPx2);
        setEmptyViewSizeType(obtainStyledAttributes.getInteger(R$styleable.COUIEmptyStateView_emptyViewSizeType, 0));
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View, android.view.ViewGroup
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
    }
}
