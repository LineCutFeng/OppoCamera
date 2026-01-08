package com.oplus.gallery.photoeditor.widget.layout;

import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewGroupKt;
import com.coui.appcompat.button.COUILoadingButton;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qz2;
import com.oplus.aiunit.vision.rz2;
import com.oplus.aiunit.vision.sz2;
import com.oplus.aiunit.vision.tz2;
import com.oplus.aiunit.vision.uz2;
import com.oplus.aiunit.vision.vz2;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.wdo;
import com.support.button.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CapsuleTitleView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/layout/CapsuleTitleView;", "Lcom/coui/appcompat/button/COUILoadingButton;", "", "b", "Lkotlin/Lazy;", "getDotTitle", "()Ljava/lang/String;", "dotTitle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCapsuleTitleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapsuleTitleView.kt\ncom/oplus/gallery/photoeditor/widget/layout/CapsuleTitleView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,211:1\n1#2:212\n1313#3:213\n1314#3:218\n379#4,2:214\n392#4,2:216\n*S KotlinDebug\n*F\n+ 1 CapsuleTitleView.kt\ncom/oplus/gallery/photoeditor/widget/layout/CapsuleTitleView\n*L\n170#1:213\n170#1:218\n171#1:214,2\n171#1:216,2\n*E\n"})
/* loaded from: classes10.dex */
public final class CapsuleTitleView extends COUILoadingButton {

    /* renamed from: a  reason: collision with root package name */
    public int f15171a;
    public final Lazy b;

    /* compiled from: CapsuleTitleView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ CapsuleTitleView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CapsuleTitleView capsuleTitleView) {
            super(0);
            this.this$0 = capsuleTitleView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getResources().getString(R$string.loading_button_dots);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleTitleView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String b(int i, int i2, TextPaint textPaint, String str, String str2) {
        if (Intrinsics.areEqual(str, "")) {
            return "";
        }
        int length = str.length() / 2;
        String o = w07.o(0, length - i, str);
        int i3 = length + i;
        String o2 = w07.o(i3 - 1, str.length() - 1, str);
        String o3 = w07.o(i3, str.length() - 1, str);
        float measureText = textPaint.measureText(o + str2 + o2);
        float measureText2 = textPaint.measureText(o + str2 + o3);
        float f = (float) i2;
        if (measureText < f) {
            StringBuilder a2 = wdo.a(o);
            a2.append(getResources().getString(R$string.loading_button_dots));
            a2.append(o2);
            String sb = a2.toString();
            kg8.c("CapsuleTitleView", 3, new qz2(sb));
            return sb;
        } else if (measureText2 >= f) {
            return b(i + 1, i2, textPaint, str, str2);
        } else {
            StringBuilder a3 = wdo.a(o);
            a3.append(getResources().getString(R$string.loading_button_dots));
            a3.append(o3);
            String sb2 = a3.toString();
            kg8.c("CapsuleTitleView", 3, new rz2(sb2));
            return sb2;
        }
    }

    public final void c(int i, String str) {
        Pair pair;
        boolean z;
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(str, "title");
        if (i > 0) {
            kg8.c("CapsuleTitleView", 3, new tz2(i, str));
            int i5 = 0;
            if (!(getParent() instanceof ViewGroup)) {
                kg8.c("CapsuleTitleView", 3, sz2.INSTANCE);
            } else {
                Integer valueOf = Integer.valueOf(i);
                int intValue = valueOf.intValue();
                ViewParent parent = getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                if (intValue > ((ViewGroup) parent).getWidth()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    i2 = valueOf.intValue();
                } else {
                    ViewParent parent2 = getParent();
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                    i2 = ((ViewGroup) parent2).getWidth();
                }
                ViewParent parent3 = getParent();
                Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) parent3;
                int paddingEnd = viewGroup.getPaddingEnd() + viewGroup.getPaddingStart();
                ViewParent parent4 = getParent();
                Intrinsics.checkNotNull(parent4, "null cannot be cast to non-null type android.view.ViewGroup");
                int i6 = 0;
                int i7 = 0;
                for (View view : ViewGroupKt.getChildren((ViewGroup) parent4)) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        i3 = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
                    } else {
                        i3 = 0;
                    }
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        i4 = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2);
                    } else {
                        i4 = 0;
                    }
                    i6 += i3 + i4;
                    if (!(view instanceof CapsuleTitleView) && !(view instanceof TextView) && view.getVisibility() != 8) {
                        i7 += view.getMeasuredWidth();
                    }
                }
                i5 = ((i2 - paddingEnd) - i6) - i7;
            }
            String str2 = str + ' ';
            TextPaint paint = getPaint();
            int measureText = (int) paint.measureText(getDotTitle());
            float measureText2 = paint.measureText(str2);
            int paddingEnd2 = getPaddingEnd() + getPaddingStart();
            int ceil = (int) ((float) Math.ceil((double) (measureText2 + ((float) measureText) + ((float) paddingEnd2) + ((float) 1))));
            if (i5 < ceil) {
                Integer valueOf2 = Integer.valueOf(i5);
                String dotTitle = getDotTitle();
                Intrinsics.checkNotNullExpressionValue(dotTitle, "<get-dotTitle>(...)");
                TextPaint paint2 = getPaint();
                Intrinsics.checkNotNullExpressionValue(paint2, "getPaint(...)");
                pair = TuplesKt.to(valueOf2, b(1, ((i5 - paddingEnd2) - measureText) + 1, paint2, str2, dotTitle));
            } else {
                pair = TuplesKt.to(Integer.valueOf(ceil), str2);
            }
            int intValue2 = ((Number) pair.component1()).intValue();
            String str3 = (String) pair.component2();
            kg8.c("CapsuleTitleView", 3, new uz2(intValue2, str3));
            switchToLoadingState();
            setShowLoadingText(true);
            setLoadingText(str3);
            this.f15171a = intValue2;
            if (isAttachedToWindow()) {
                requestLayout();
            } else {
                addOnAttachStateChangeListener(new vz2());
            }
        }
    }

    public final String getDotTitle() {
        return (String) this.b.getValue();
    }

    @Override // com.coui.appcompat.button.COUIButton, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f15171a, 1073741824);
        int paddingBottom = getPaddingBottom() + getPaddingTop() + ((int) (getPaint().getFontMetrics().bottom - getPaint().getFontMetrics().top));
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(paddingBottom, View.MeasureSpec.getSize(i2)), 1073741824);
        } else if (mode != 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824);
        }
        setMeasuredDimension(makeMeasureSpec, i2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CapsuleTitleView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleTitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt.lazy(new a(this));
    }
}
