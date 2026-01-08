package com.oplus.gallery.basebiz.uikit.activity;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Size;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import com.coui.appcompat.emptyview.EmptyStateAnimView;
import com.oplus.aiunit.vision.tgc;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: PermissionEmptyView.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nR*\u0010\u0014\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u001b\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00158\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u0007\u0010\u001aR*\u0010\u001e\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00158\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u0005\u0010\u001aR*\u0010\"\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00158\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001aR*\u0010&\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b#\u0010\u000f\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R*\u0010*\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00158\u0006@FX\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001aR*\u0010.\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b+\u0010\u000f\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010\u0013R\"\u00106\u001a\u00020/8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010:\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u0010\u000f\u001a\u0004\b8\u0010\u0011\"\u0004\b9\u0010\u0013R\"\u0010>\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b;\u0010\u000f\u001a\u0004\b<\u0010\u0011\"\u0004\b=\u0010\u0013R\u001b\u0010C\u001a\u00020\u00018BX\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0002¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010GR\u001b\u0010K\u001a\u00020D8BX\u0002¢\u0006\f\n\u0004\bI\u0010@\u001a\u0004\bJ\u0010GR\u001b\u0010N\u001a\u00020D8BX\u0002¢\u0006\f\n\u0004\bL\u0010@\u001a\u0004\bM\u0010GR\u001b\u0010S\u001a\u00020O8BX\u0002¢\u0006\f\n\u0004\bP\u0010@\u001a\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/activity/PermissionEmptyView;", "Landroid/widget/LinearLayout;", "", "res", "", "setTitleText", "setSubtitle", "setActionText", "resId", "setAnimRes", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnButtonClickListener", "value", com.baidu.mapauto.auth.net.a.b, "I", "getEmptyViewSizeType", "()I", "setEmptyViewSizeType", "(I)V", "emptyViewSizeType", "", "b", "Ljava/lang/String;", "getActionText", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "actionText", "c", "getTitleText", "titleText", "d", "getSubtitleText", "setSubtitleText", "subtitleText", "e", "getRawAnimRes", "setRawAnimRes", "rawAnimRes", "f", "getAnimFileName", "setAnimFileName", "animFileName", "g", "getImageRes", "setImageRes", "imageRes", "", "h", "Z", "getAutoPlay", "()Z", "setAutoPlay", "(Z)V", "autoPlay", "i", "getAnimHeight", "setAnimHeight", "animHeight", "j", "getAnimWidth", "setAnimWidth", "animWidth", "n", "Lkotlin/Lazy;", "getEmptyStateGroup", "()Landroid/widget/LinearLayout;", "emptyStateGroup", "Landroid/widget/TextView;", "o", "getTitle", "()Landroid/widget/TextView;", "title", "p", "getSubTitle", "subTitle", "q", "getActionBt", "actionBt", "Lcom/coui/appcompat/emptyview/EmptyStateAnimView;", "r", "getAnimView", "()Lcom/coui/appcompat/emptyview/EmptyStateAnimView;", "animView", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPermissionEmptyView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionEmptyView.kt\ncom/oplus/gallery/basebiz/uikit/activity/PermissionEmptyView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,346:1\n262#2,2:347\n281#2:349\n262#2,2:350\n262#2,2:352\n*S KotlinDebug\n*F\n+ 1 PermissionEmptyView.kt\ncom/oplus/gallery/basebiz/uikit/activity/PermissionEmptyView\n*L\n260#1:347,2\n283#1:349\n296#1:350,2\n303#1:352,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PermissionEmptyView extends LinearLayout {
    public static final /* synthetic */ int s = 0;

    /* renamed from: a  reason: collision with root package name */
    public int f13487a;
    public String b;
    public String c;
    public String d;
    public int e;
    public String f;
    public int g;
    public boolean h;
    public int i;
    public int j;
    public final int k;
    public final int l;
    public final int m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    /* compiled from: PermissionEmptyView.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static final int a(View view, int i) {
            int i2 = PermissionEmptyView.s;
            return view.getContext().getResources().getDimensionPixelSize(i);
        }
    }

    /* compiled from: PermissionEmptyView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<TextView> {
        final /* synthetic */ PermissionEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PermissionEmptyView permissionEmptyView) {
            super(0);
            this.this$0 = permissionEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.empty_view_action);
        }
    }

    /* compiled from: PermissionEmptyView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<EmptyStateAnimView> {
        final /* synthetic */ PermissionEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PermissionEmptyView permissionEmptyView) {
            super(0);
            this.this$0 = permissionEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EmptyStateAnimView invoke() {
            return (EmptyStateAnimView) this.this$0.findViewById(R$id.empty_view_anim);
        }
    }

    /* compiled from: PermissionEmptyView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<LinearLayout> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            View inflate = View.inflate(this.$context, R$layout.permission_empty_view, null);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            return (LinearLayout) inflate;
        }
    }

    /* compiled from: PermissionEmptyView.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<TextView> {
        final /* synthetic */ PermissionEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PermissionEmptyView permissionEmptyView) {
            super(0);
            this.this$0 = permissionEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.empty_view_subtitle);
        }
    }

    /* compiled from: PermissionEmptyView.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<TextView> {
        final /* synthetic */ PermissionEmptyView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PermissionEmptyView permissionEmptyView) {
            super(0);
            this.this$0 = permissionEmptyView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.empty_view_title);
        }
    }

    static {
        new a();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PermissionEmptyView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(TextView textView, String str) {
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

    private final TextView getActionBt() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final EmptyStateAnimView getAnimView() {
        Object value = this.r.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EmptyStateAnimView) value;
    }

    private final LinearLayout getEmptyStateGroup() {
        return (LinearLayout) this.n.getValue();
    }

    private final TextView getSubTitle() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTitle() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final String getActionText() {
        return this.b;
    }

    public final String getAnimFileName() {
        return this.f;
    }

    public final int getAnimHeight() {
        return this.i;
    }

    public final int getAnimWidth() {
        return this.j;
    }

    public final boolean getAutoPlay() {
        return this.h;
    }

    public final int getEmptyViewSizeType() {
        return this.f13487a;
    }

    public final int getImageRes() {
        return this.g;
    }

    public final int getRawAnimRes() {
        return this.e;
    }

    public final String getSubtitleText() {
        return this.d;
    }

    public final String getTitleText() {
        return this.c;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        if (this.h) {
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
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f2;
        int measuredHeight = getEmptyStateGroup().getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        int i5 = this.f13487a;
        if (i5 == 0) {
            if (measuredHeight2 < this.m) {
                i5 = 1;
            } else if (measuredWidth < this.k || measuredHeight2 < this.l) {
                i5 = 2;
            } else {
                i5 = 3;
            }
        }
        if (i5 == 1) {
            f2 = 0.5f;
        } else {
            f2 = 0.45f;
        }
        int paddingTop = getPaddingTop() + RangesKt.coerceAtLeast(tgc.x(((float) (getMeasuredHeight() - measuredHeight)) * f2), 0);
        int measuredWidth2 = (getMeasuredWidth() - getEmptyStateGroup().getMeasuredWidth()) / 2;
        getEmptyStateGroup().layout(measuredWidth2, paddingTop, getEmptyStateGroup().getMeasuredWidth() + measuredWidth2, getEmptyStateGroup().getMeasuredHeight() + paddingTop);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int i3 = this.f13487a;
        if (i3 == 0) {
            if (size < this.m) {
                i3 = 1;
            } else if (size2 < this.k || size < this.l) {
                i3 = 2;
            } else {
                i3 = 3;
            }
        }
        EmptyStateAnimView animView = getAnimView();
        if (i3 == 1) {
            f2 = 0.0f;
        } else if (i3 != 2) {
            f2 = 1.0f;
        } else {
            f2 = 0.6f;
        }
        animView.setAnimSize(new Size((int) (((float) this.j) * f2), (int) (((float) this.i) * f2)));
        measureChild(getEmptyStateGroup(), i, i2);
        if (mode != 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(getEmptyStateGroup().getMeasuredHeight(), mode);
        }
        setMeasuredDimension(i, i2);
    }

    public final void setActionText(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        a(getActionBt(), str);
        this.b = str;
    }

    public final void setAnimFileName(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "value");
        if (!Intrinsics.areEqual(str, this.f)) {
            EmptyStateAnimView animView = getAnimView();
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                animView.setAnimation(str);
            }
            this.f = str;
        }
    }

    public final void setAnimHeight(int i) {
        this.i = i;
    }

    public final void setAnimRes(int i) {
        EmptyStateAnimView animView = getAnimView();
        if (i > 0) {
            animView.setAnimation(i);
        }
    }

    public final void setAnimWidth(int i) {
        this.j = i;
    }

    public final void setAutoPlay(boolean z) {
        this.h = z;
    }

    public final void setEmptyViewSizeType(int i) {
        if (i != this.f13487a) {
            getAnimView().requestLayout();
            this.f13487a = i;
        }
    }

    public final void setImageRes(int i) {
        if (i != this.g) {
            EmptyStateAnimView animView = getAnimView();
            if (i > 0) {
                animView.setImageResource(i);
            }
            this.g = i;
        }
    }

    public final void setOnButtonClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        getActionBt().setOnClickListener(onClickListener);
    }

    public final void setRawAnimRes(int i) {
        if (i != this.e) {
            EmptyStateAnimView animView = getAnimView();
            if (i > 0) {
                animView.setAnimation(i);
            }
            this.e = i;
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
        a(getSubTitle(), str);
        this.d = str;
    }

    public final void setTitleText(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        a(getTitle(), str);
        this.c = str;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PermissionEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PermissionEmptyView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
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

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PermissionEmptyView(android.content.Context r12, android.util.AttributeSet r13, int r14, int r15) {
        /*
        // Method dump skipped, instructions count: 341
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.uikit.activity.PermissionEmptyView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
    }
}
