package com.oplus.gallery.foundation.ui.widget;

import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewGroupKt;
import com.coui.appcompat.button.COUILoadingButton;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.oz2;
import com.oplus.aiunit.vision.pz2;
import com.oplus.aiunit.vision.wdo;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.ui.widget.CapsuleTextView;
import com.support.button.R$string;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CapsuleTextView.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\f\u001a\u00020\u00078BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000f\u001a\u00020\u00078BX\u0002¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/CapsuleTextView;", "Landroid/widget/FrameLayout;", "", "title", "", "setText", "setProgressText", "", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getMaxWidthWhenNoCancelButton", "()I", "maxWidthWhenNoCancelButton", "b", "getLeftLoadingViewWidth", "leftLoadingViewWidth", "Lcom/coui/appcompat/button/COUILoadingButton;", "c", "getTvTitleLoading", "()Lcom/coui/appcompat/button/COUILoadingButton;", "tvTitleLoading", "Lcom/coui/appcompat/textview/COUITextView;", "d", "getTvTitle", "()Lcom/coui/appcompat/textview/COUITextView;", "tvTitle", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCapsuleTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapsuleTextView.kt\ncom/oplus/gallery/foundation/ui/widget/CapsuleTextView\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,301:1\n32#2:302\n33#2:307\n379#3,2:303\n392#3,2:305\n*S KotlinDebug\n*F\n+ 1 CapsuleTextView.kt\ncom/oplus/gallery/foundation/ui/widget/CapsuleTextView\n*L\n280#1:302\n280#1:307\n281#1:303,2\n281#1:305,2\n*E\n"})
/* loaded from: classes9.dex */
public final class CapsuleTextView extends FrameLayout {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14029a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    /* compiled from: CapsuleTextView.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateMaxWidth] view is not a childView,unable to calculate result";
        }
    }

    /* compiled from: CapsuleTextView.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $parentWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$parentWidth = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateMaxWidth] parentWidth:" + this.$parentWidth;
        }
    }

    /* compiled from: CapsuleTextView.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $childHorizontalMargin;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.IntRef intRef) {
            super(0);
            this.$childHorizontalMargin = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return kj1.a(new StringBuilder("[calculateMaxWidth] childHorizontalMargin:"), this.$childHorizontalMargin.element, '}');
        }
    }

    /* compiled from: CapsuleTextView.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $maxWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$maxWidth = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculateMaxWidth] maxWidth:" + this.$maxWidth;
        }
    }

    /* compiled from: CapsuleTextView.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelOffset(R$dimen.common_progress_capsule_state_loading_size));
        }
    }

    /* compiled from: CapsuleTextView.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelOffset(R$dimen.common_progress_capsule_layout_maxWidth));
        }
    }

    /* compiled from: CapsuleTextView.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $dotWidth;
        final /* synthetic */ float $loadingTitleWidth;
        final /* synthetic */ int $minWidthUsingButtonLoading;
        final /* synthetic */ int $paddingHorizontal;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, int i2, int i3, float f) {
            super(0);
            this.$minWidthUsingButtonLoading = i;
            this.$dotWidth = i2;
            this.$paddingHorizontal = i3;
            this.$loadingTitleWidth = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setProgressText] minWidthUsingButtonLoading:" + this.$minWidthUsingButtonLoading + ",dotWidth:" + this.$dotWidth + ",paddingHorizontal:" + this.$paddingHorizontal + ",loadingTitleWidth:" + this.$loadingTitleWidth;
        }
    }

    /* compiled from: CapsuleTextView.kt */
    @SourceDebugExtension({"SMAP\nCapsuleTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapsuleTextView.kt\ncom/oplus/gallery/foundation/ui/widget/CapsuleTextView$setProgressText$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ int $dotWidth;
        final /* synthetic */ int $minWidthUsingButtonLoading;
        final /* synthetic */ int $paddingHorizontal;
        final /* synthetic */ TextPaint $paint;
        final /* synthetic */ String $title;
        final /* synthetic */ CapsuleTextView this$0;

        /* compiled from: CapsuleTextView.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $maxTitleWidth;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$maxTitleWidth = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[setProgressText] maxTitleWidth:" + this.$maxTitleWidth;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, int i2, int i3, CapsuleTextView capsuleTextView, String str, TextPaint textPaint) {
            super(1);
            this.$minWidthUsingButtonLoading = i;
            this.$paddingHorizontal = i2;
            this.$dotWidth = i3;
            this.this$0 = capsuleTextView;
            this.$title = str;
            this.$paint = textPaint;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            int i2 = this.$minWidthUsingButtonLoading;
            if (i < i2) {
                Integer valueOf = Integer.valueOf((i - this.$paddingHorizontal) - this.$dotWidth);
                if (!(valueOf.intValue() > 0)) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    CapsuleTextView capsuleTextView = this.this$0;
                    String str = this.$title;
                    TextPaint textPaint = this.$paint;
                    int intValue = valueOf.intValue();
                    kg8.c("CapsuleTextView", 3, new a(intValue));
                    Intrinsics.checkNotNull(textPaint);
                    int i3 = CapsuleTextView.e;
                    CapsuleTextView.b(capsuleTextView, i + 55, capsuleTextView.c(3, intValue + 1, textPaint, str));
                    return;
                }
                return;
            }
            CapsuleTextView.b(this.this$0, i2, this.$title);
        }
    }

    /* compiled from: CapsuleTextView.kt */
    @SourceDebugExtension({"SMAP\nCapsuleTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapsuleTextView.kt\ncom/oplus/gallery/foundation/ui/widget/CapsuleTextView$setText$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ int $minWidth;
        final /* synthetic */ int $paddingHorizontal;
        final /* synthetic */ TextPaint $paint;
        final /* synthetic */ String $tmpTitle;
        final /* synthetic */ CapsuleTextView this$0;

        /* compiled from: CapsuleTextView.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $maxTitleWidth;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$maxTitleWidth = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[setText] maxTitleWidth:" + this.$maxTitleWidth;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i, int i2, CapsuleTextView capsuleTextView, String str, TextPaint textPaint) {
            super(1);
            this.$minWidth = i;
            this.$paddingHorizontal = i2;
            this.this$0 = capsuleTextView;
            this.$tmpTitle = str;
            this.$paint = textPaint;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            if (i < this.$minWidth) {
                Integer valueOf = Integer.valueOf(i - this.$paddingHorizontal);
                if (!(valueOf.intValue() > 0)) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    CapsuleTextView capsuleTextView = this.this$0;
                    String str = this.$tmpTitle;
                    TextPaint textPaint = this.$paint;
                    int intValue = valueOf.intValue();
                    kg8.c("CapsuleTextView", 3, new a(intValue));
                    Intrinsics.checkNotNull(textPaint);
                    int i2 = CapsuleTextView.e;
                    String c = capsuleTextView.c(3, intValue + 1, textPaint, str);
                    capsuleTextView.getTvTitleLoading().getLayoutParams().width = i;
                    capsuleTextView.getTvTitleLoading().setText(c);
                }
            } else {
                this.this$0.getTvTitleLoading().getLayoutParams().width = this.$minWidth;
                this.this$0.getTvTitleLoading().setText(this.$tmpTitle);
            }
            this.this$0.requestLayout();
        }
    }

    /* compiled from: CapsuleTextView.kt */
    @SourceDebugExtension({"SMAP\nCapsuleTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapsuleTextView.kt\ncom/oplus/gallery/foundation/ui/widget/CapsuleTextView$tvTitle$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<COUITextView> {
        final /* synthetic */ CapsuleTextView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(CapsuleTextView capsuleTextView) {
            super(0);
            this.this$0 = capsuleTextView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUITextView invoke() {
            View findViewById = this.this$0.findViewById(R$id.progress_capsule_tv_title_normal);
            CapsuleTextView capsuleTextView = this.this$0;
            COUITextView cOUITextView = (COUITextView) findViewById;
            cOUITextView.setBackground(null);
            capsuleTextView.getClass();
            cOUITextView.setTextSize(1, 12.0f);
            return cOUITextView;
        }
    }

    /* compiled from: CapsuleTextView.kt */
    @SourceDebugExtension({"SMAP\nCapsuleTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapsuleTextView.kt\ncom/oplus/gallery/foundation/ui/widget/CapsuleTextView$tvTitleLoading$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<COUILoadingButton> {
        final /* synthetic */ CapsuleTextView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(CapsuleTextView capsuleTextView) {
            super(0);
            this.this$0 = capsuleTextView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUILoadingButton invoke() {
            View findViewById = this.this$0.findViewById(R$id.progress_capsule_tv_title_loading);
            CapsuleTextView capsuleTextView = this.this$0;
            COUILoadingButton cOUILoadingButton = (COUILoadingButton) findViewById;
            cOUILoadingButton.setBackground(null);
            capsuleTextView.getClass();
            cOUILoadingButton.setLoadingText(null);
            cOUILoadingButton.setTextSize(1, 12.0f);
            return cOUILoadingButton;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleTextView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void b(CapsuleTextView capsuleTextView, int i2, String str) {
        capsuleTextView.getTvTitleLoading().setVisibility(0);
        capsuleTextView.getTvTitle().setVisibility(8);
        capsuleTextView.getTvTitleLoading().switchToLoadingState();
        capsuleTextView.getTvTitleLoading().setLoadingText(str);
        capsuleTextView.getTvTitleLoading().getLayoutParams().width = i2;
        capsuleTextView.requestLayout();
    }

    private final int getLeftLoadingViewWidth() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final int getMaxWidthWhenNoCancelButton() {
        return ((Number) this.f14029a.getValue()).intValue();
    }

    private final COUITextView getTvTitle() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUITextView) value;
    }

    /* access modifiers changed from: private */
    public final COUILoadingButton getTvTitleLoading() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUILoadingButton) value;
    }

    public final String c(int i2, int i3, TextPaint textPaint, String str) {
        String str2;
        String str3;
        String str4;
        int length = str.length() / 2;
        int i4 = length - i2;
        if (i4 < 0) {
            return str;
        }
        if (i4 < 0) {
            str2 = "";
        } else {
            str2 = str.substring(0, i4);
            Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
        }
        int i5 = length + i2;
        int i6 = i5 - 1;
        int length2 = str.length();
        if (i6 > length2) {
            str3 = "";
        } else {
            str3 = str.substring(i6, length2);
            Intrinsics.checkNotNullExpressionValue(str3, "substring(...)");
        }
        int length3 = str.length();
        if (i5 > length3) {
            str4 = "";
        } else {
            str4 = str.substring(i5, length3);
            Intrinsics.checkNotNullExpressionValue(str4, "substring(...)");
        }
        float measureText = textPaint.measureText(str2 + "" + str3);
        float measureText2 = textPaint.measureText(str2 + "" + str4);
        float f2 = (float) i3;
        if (measureText < f2) {
            StringBuilder a2 = wdo.a(str2);
            a2.append(getResources().getString(R$string.loading_button_dots));
            a2.append(str3);
            String sb = a2.toString();
            kg8.c("CapsuleTextView", 3, new oz2(sb));
            return sb;
        } else if (measureText2 >= f2) {
            return c(i2 + 1, i3, textPaint, str);
        } else {
            StringBuilder a3 = wdo.a(str2);
            a3.append(getResources().getString(R$string.loading_button_dots));
            a3.append(str4);
            String sb2 = a3.toString();
            kg8.c("CapsuleTextView", 3, new pz2(sb2));
            return sb2;
        }
    }

    public final void d(Function1<? super Integer, Unit> function1) {
        int i2;
        int i3;
        if (!(getParent() instanceof ViewGroup)) {
            kg8.c("CapsuleTextView", 3, a.INSTANCE);
            return;
        }
        ViewParent parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        int width = ((ViewGroup) parent).getWidth();
        kg8.c("CapsuleTextView", 3, new b(width));
        ViewParent parent2 = getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent2;
        int paddingEnd = viewGroup.getPaddingEnd() + viewGroup.getPaddingStart();
        Ref.IntRef intRef = new Ref.IntRef();
        ViewParent parent3 = getParent();
        Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.ViewGroup");
        int i4 = 0;
        for (View view : ViewGroupKt.getChildren((ViewGroup) parent3)) {
            int i5 = intRef.element;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                i2 = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
            } else {
                i2 = 0;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                i3 = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2);
            } else {
                i3 = 0;
            }
            intRef.element = i2 + i3 + i5;
            kg8.c("CapsuleTextView", 3, new c(intRef));
            if (!(view instanceof CapsuleTextView) && view.getVisibility() != 8) {
                i4 += view.getMeasuredWidth();
            }
        }
        Integer valueOf = Integer.valueOf(((width - paddingEnd) - intRef.element) - i4);
        kg8.c("CapsuleTextView", 3, new d(valueOf.intValue()));
        function1.invoke(valueOf);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
            layoutParams.height = -1;
        }
    }

    public final void setProgressText(String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        TextPaint paint = getTvTitleLoading().getPaint();
        float measureText = paint.measureText(str);
        String string = getResources().getString(R$string.loading_button_dots);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int measureText2 = (int) paint.measureText(string);
        int paddingEnd = getTvTitleLoading().getPaddingEnd() + getTvTitleLoading().getPaddingStart();
        int ceil = (int) ((float) Math.ceil((double) (((float) measureText2) + measureText + ((float) paddingEnd) + ((float) 1))));
        kg8.c("CapsuleTextView", 3, new g(ceil, measureText2, paddingEnd, measureText));
        ViewParent parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).post(new Runnable(ceil, paddingEnd, measureText2, this, str, paint) { // from class: com.oplus.aiunit.vision.mz2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CapsuleTextView f7387a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ String e;
            public final /* synthetic */ TextPaint f;

            {
                this.f7387a = r4;
                this.b = r1;
                this.c = r2;
                this.d = r3;
                this.e = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CapsuleTextView capsuleTextView = this.f7387a;
                int i2 = this.b;
                int i3 = this.c;
                int i4 = this.d;
                String str2 = this.e;
                TextPaint textPaint = this.f;
                int i5 = CapsuleTextView.e;
                Intrinsics.checkNotNullParameter(capsuleTextView, "this$0");
                Intrinsics.checkNotNullParameter(str2, "$title");
                capsuleTextView.d(new CapsuleTextView.h(i2, i3, i4, capsuleTextView, str2, textPaint));
            }
        });
    }

    public final void setText(String str) {
        if (str == null) {
            str = "";
        }
        if (getTvTitleLoading().getVisibility() != 0) {
            getTvTitleLoading().setVisibility(0);
        }
        TextPaint paint = getTvTitleLoading().getPaint();
        float measureText = paint.measureText(str);
        int paddingEnd = getTvTitleLoading().getPaddingEnd() + getTvTitleLoading().getPaddingStart();
        int ceil = (int) ((float) Math.ceil((double) (measureText + ((float) paddingEnd) + ((float) 1))));
        ViewParent parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).post(new Runnable(ceil, paddingEnd, this, str, paint) { // from class: com.oplus.aiunit.vision.nz2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CapsuleTextView f7841a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;
            public final /* synthetic */ String d;
            public final /* synthetic */ TextPaint e;

            {
                this.f7841a = r3;
                this.b = r1;
                this.c = r2;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CapsuleTextView capsuleTextView = this.f7841a;
                int i2 = this.b;
                int i3 = this.c;
                String str2 = this.d;
                TextPaint textPaint = this.e;
                int i4 = CapsuleTextView.e;
                Intrinsics.checkNotNullParameter(capsuleTextView, "this$0");
                Intrinsics.checkNotNullParameter(str2, "$tmpTitle");
                capsuleTextView.d(new CapsuleTextView.i(i2, i3, capsuleTextView, str2, textPaint));
            }
        });
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CapsuleTextView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public CapsuleTextView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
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
            com.oplus.gallery.foundation.ui.widget.CapsuleTextView$f r3 = new com.oplus.gallery.foundation.ui.widget.CapsuleTextView$f
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.f14029a = r3
            com.oplus.gallery.foundation.ui.widget.CapsuleTextView$e r3 = new com.oplus.gallery.foundation.ui.widget.CapsuleTextView$e
            r3.<init>(r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.b = r3
            com.oplus.gallery.foundation.ui.widget.CapsuleTextView$k r3 = new com.oplus.gallery.foundation.ui.widget.CapsuleTextView$k
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.c = r3
            com.oplus.gallery.foundation.ui.widget.CapsuleTextView$j r3 = new com.oplus.gallery.foundation.ui.widget.CapsuleTextView$j
            r3.<init>(r1)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r1.d = r3
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            int r3 = com.oplus.gallery.foundation.ui.R$layout.common_progress_capsule_text_layout
            r4 = 1
            r2.inflate(r3, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.ui.widget.CapsuleTextView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
