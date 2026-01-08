package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.icu.text.DateFormat;
import android.util.AttributeSet;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.uam;
import com.oplus.gallery.basebiz.R$string;
import com.support.appcompat.R$color;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PresentTypeGuideView.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002:\u00010J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u0007J\u0010\u0010\n\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u0007R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0014R\u001b\u0010\u001e\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u0014R\u001b\u0010!\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u0014R\u001b\u0010$\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u0014R$\u0010,\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u00078BX\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/PresentTypeGuideView;", "Landroid/widget/LinearLayout;", "Landroid/widget/Checkable;", "", "checked", "", "setChecked", "", "resId", "setImageResource", "setText", "Ljava/text/SimpleDateFormat;", "i", "Lkotlin/Lazy;", "getDateFormat", "()Ljava/text/SimpleDateFormat;", "dateFormat", "", "j", "getTitleDate", "()Ljava/lang/String;", "titleDate", "k", "getTitleImmersive", "titleImmersive", "l", "getLocationInfo", "locationInfo", "m", "getTitleToday", "titleToday", "n", "getTitleYesterday", "titleYesterday", "o", "getTitleOtherDay", "titleOtherDay", "Lcom/oplus/gallery/basebiz/widget/PresentTypeGuideView$a;", "q", "Lcom/oplus/gallery/basebiz/widget/PresentTypeGuideView$a;", "getCheckChangeListener", "()Lcom/oplus/gallery/basebiz/widget/PresentTypeGuideView$a;", "setCheckChangeListener", "(Lcom/oplus/gallery/basebiz/widget/PresentTypeGuideView$a;)V", "checkChangeListener", "getCurrentResValues", "()I", "currentResValues", com.baidu.mapauto.auth.net.a.b, "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPresentTypeGuideView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentTypeGuideView.kt\ncom/oplus/gallery/basebiz/widget/PresentTypeGuideView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,429:1\n162#2,8:430\n162#2,8:438\n162#2,8:446\n162#2,8:454\n262#2,2:462\n162#2,8:464\n162#2,8:472\n162#2,8:480\n162#2,8:488\n262#2,2:496\n162#2,8:498\n162#2,8:506\n162#2,8:514\n162#2,8:522\n262#2,2:530\n*S KotlinDebug\n*F\n+ 1 PresentTypeGuideView.kt\ncom/oplus/gallery/basebiz/widget/PresentTypeGuideView\n*L\n234#1:430,8\n243#1:438,8\n252#1:446,8\n261#1:454,8\n262#1:462,2\n292#1:464,8\n300#1:472,8\n309#1:480,8\n318#1:488,8\n319#1:496,2\n350#1:498,8\n358#1:506,8\n367#1:514,8\n376#1:522,8\n377#1:530,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PresentTypeGuideView extends LinearLayout implements Checkable {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f13518a;
    public final COUITextView b;
    public final COUITextView c;
    public final COUITextView d;
    public final COUITextView e;
    public final ImageView f;
    public final TextView g;
    public final RadioButton h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;
    public final Lazy o;
    public boolean p;
    public a q;

    /* compiled from: PresentTypeGuideView.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(PresentTypeGuideView presentTypeGuideView, boolean z);
    }

    /* compiled from: PresentTypeGuideView.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<SimpleDateFormat> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        }
    }

    /* compiled from: PresentTypeGuideView.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = this.$context.getString(R$string.base_common_location_nanshan_shenzhen);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PresentTypeGuideView.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = this.$context.getString(R$string.main_fragment_title_timeline);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PresentTypeGuideView.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ PresentTypeGuideView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PresentTypeGuideView presentTypeGuideView) {
            super(0);
            this.this$0 = presentTypeGuideView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Date parse = this.this$0.getDateFormat().parse("2025-03-18");
            uam.k kVar = uam.f10726a;
            return DateFormat.getInstanceForSkeleton("yMMMd").format(parse);
        }
    }

    /* compiled from: PresentTypeGuideView.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ PresentTypeGuideView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PresentTypeGuideView presentTypeGuideView) {
            super(0);
            this.this$0 = presentTypeGuideView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            Date parse = this.this$0.getDateFormat().parse("2025-03-16");
            uam.k kVar = uam.f10726a;
            sb.append(DateFormat.getInstanceForSkeleton("MMMd").format(parse));
            sb.append(" · ");
            sb.append(this.this$0.getLocationInfo());
            return sb.toString();
        }
    }

    /* compiled from: PresentTypeGuideView.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;
        final /* synthetic */ PresentTypeGuideView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context, PresentTypeGuideView presentTypeGuideView) {
            super(0);
            this.$context = context;
            this.this$0 = presentTypeGuideView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$context.getString(R$string.common_today) + " · " + this.this$0.getLocationInfo();
        }
    }

    /* compiled from: PresentTypeGuideView.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Context $context;
        final /* synthetic */ PresentTypeGuideView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, PresentTypeGuideView presentTypeGuideView) {
            super(0);
            this.$context = context;
            this.this$0 = presentTypeGuideView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$context.getString(R$string.common_yesterday) + " · " + this.this$0.getLocationInfo();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PresentTypeGuideView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getCurrentResValues() {
        int i = getResources().getConfiguration().smallestScreenWidthDp;
        if (i >= 700) {
            return 2;
        }
        if (i >= 480) {
            return 1;
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public final SimpleDateFormat getDateFormat() {
        return (SimpleDateFormat) this.i.getValue();
    }

    /* access modifiers changed from: private */
    public final String getLocationInfo() {
        return (String) this.l.getValue();
    }

    private final String getTitleDate() {
        return (String) this.j.getValue();
    }

    private final String getTitleImmersive() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    private final String getTitleOtherDay() {
        return (String) this.o.getValue();
    }

    private final String getTitleToday() {
        return (String) this.m.getValue();
    }

    private final String getTitleYesterday() {
        return (String) this.n.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0123, code lost:
        if (r0 != false) goto L_0x0127;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x023c, code lost:
        if (r0 != false) goto L_0x0240;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0355, code lost:
        if (r0 != false) goto L_0x0359;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
        // Method dump skipped, instructions count: 867
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.widget.PresentTypeGuideView.c():void");
    }

    public final a getCheckChangeListener() {
        return this.q;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.p;
    }

    @Override // android.view.View
    public final boolean performClick() {
        setChecked(true);
        return super.performClick();
    }

    public final void setCheckChangeListener(a aVar) {
        this.q = aVar;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        int i;
        if (this.p != z) {
            this.p = z;
            this.h.setChecked(z);
            boolean z2 = this.p;
            Context context = getContext();
            if (z2) {
                i = R$color.coui_color_primary_blue;
            } else {
                i = R$color.coui_color_label_primary;
            }
            int color = context.getColor(i);
            this.b.setTextColor(color);
            this.c.setTextColor(color);
            this.d.setTextColor(color);
            this.e.setTextColor(color);
            a aVar = this.q;
            if (aVar != null) {
                aVar.a(this, z);
            }
        }
    }

    public final void setImageResource(@DrawableRes int i) {
        this.f.setImageResource(i);
    }

    public final void setText(@StringRes int i) {
        this.g.setText(i);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.p);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PresentTypeGuideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PresentTypeGuideView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PresentTypeGuideView(android.content.Context r6, android.util.AttributeSet r7, int r8, int r9) {
        /*
        // Method dump skipped, instructions count: 298
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.widget.PresentTypeGuideView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
