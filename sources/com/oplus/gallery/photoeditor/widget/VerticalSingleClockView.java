package com.oplus.gallery.photoeditor.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.oplus.aiunit.vision.i6a;
import com.oplus.gallery.photoeditor.R$id;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VerticalSingleClockView.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/VerticalSingleClockView;", "Landroid/widget/RelativeLayout;", "Lcom/oplus/aiunit/vision/i6a;", "", "color", "", "setClockColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class VerticalSingleClockView extends RelativeLayout implements i6a {

    /* renamed from: a  reason: collision with root package name */
    public TextView f15167a;
    public TextView b;
    public TextView c;
    public TextView d;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalSingleClockView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00f2  */
    @Override // com.oplus.aiunit.vision.i6a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r9 = this;
            android.icu.util.Calendar r0 = android.icu.util.Calendar.getInstance()
            android.widget.TextView r1 = r9.f15167a
            r2 = 0
            if (r1 != 0) goto L_0x000f
            java.lang.String r1 = "dateTextView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = r2
        L_0x000f:
            android.content.Context r3 = r9.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            boolean r3 = com.oplus.aiunit.vision.xxb.f(r3)
            if (r3 == 0) goto L_0x0023
            java.lang.String r3 = com.oplus.aiunit.vision.uam.u(r0)
            goto L_0x0031
        L_0x0023:
            java.lang.String r3 = "MMMEd"
            android.icu.text.DateFormat r3 = android.icu.text.DateFormat.getInstanceForSkeleton(r3)
            java.util.Date r4 = r0.getTime()
            java.lang.String r3 = r3.format(r4)
        L_0x0031:
            r1.setText(r3)
            android.content.Context r1 = r9.getContext()
            boolean r1 = android.text.format.DateFormat.is24HourFormat(r1)
            java.lang.String r3 = "format(...)"
            if (r1 == 0) goto L_0x00a1
            java.lang.String r1 = "H"
            android.icu.text.DateFormat r1 = android.icu.text.DateFormat.getInstanceForSkeleton(r1)
            java.util.Date r4 = r0.getTime()
            java.lang.String r1 = r1.format(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0079
            kotlin.jvm.internal.StringCompanionObject r4 = kotlin.jvm.internal.StringCompanionObject.INSTANCE     // Catch: all -> 0x0079
            java.lang.String r4 = "%02d"
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch: all -> 0x0079
            int r7 = java.lang.Integer.parseInt(r1)     // Catch: all -> 0x0079
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: all -> 0x0079
            r8 = 0
            r6[r8] = r7     // Catch: all -> 0x0079
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r6, r5)     // Catch: all -> 0x0079
            java.lang.String r4 = java.lang.String.format(r4, r5)     // Catch: all -> 0x0079
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)     // Catch: all -> 0x0079
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0077
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x0077
            goto L_0x0086
        L_0x0077:
            r1 = move-exception
            goto L_0x007c
        L_0x0079:
            r3 = move-exception
            r4 = r1
            r1 = r3
        L_0x007c:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x0086:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            if (r1 == 0) goto L_0x009f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "fail to parse hour string to int, hour = "
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "VerticalSingleClockView"
            com.oplus.aiunit.vision.kg8.o(r3, r1, r2)
        L_0x009f:
            r1 = r2
            goto L_0x00c0
        L_0x00a1:
            java.lang.String r1 = "h"
            android.icu.text.DateFormat r1 = android.icu.text.DateFormat.getInstanceForSkeleton(r1)
            java.util.Date r4 = r0.getTime()
            java.lang.String r4 = r1.format(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            java.lang.String r1 = "a"
            java.util.Date r3 = r0.getTime()
            java.lang.CharSequence r1 = android.text.format.DateFormat.format(r1, r3)
            java.lang.String r1 = r1.toString()
        L_0x00c0:
            android.widget.TextView r3 = r9.b
            if (r3 != 0) goto L_0x00ca
            java.lang.String r3 = "timeHour"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r3 = r2
        L_0x00ca:
            r3.setText(r4)
            android.widget.TextView r3 = r9.c
            if (r3 != 0) goto L_0x00d7
            java.lang.String r3 = "timeMinute"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r3 = r2
        L_0x00d7:
            java.lang.String r4 = "m"
            android.icu.text.DateFormat r4 = android.icu.text.DateFormat.getInstanceForSkeleton(r4)
            java.util.Date r0 = r0.getTime()
            java.lang.String r0 = r4.format(r0)
            r3.setText(r0)
            android.widget.TextView r9 = r9.d
            if (r9 != 0) goto L_0x00f2
            java.lang.String r9 = "timeAmPm"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
            goto L_0x00f3
        L_0x00f2:
            r2 = r9
        L_0x00f3:
            r2.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.VerticalSingleClockView.a():void");
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View findViewById = findViewById(R$id.date_textview);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.f15167a = (TextView) findViewById;
        View findViewById2 = findViewById(R$id.lockscreen_time_hour);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.b = (TextView) findViewById2;
        View findViewById3 = findViewById(R$id.lockscreen_time_minute);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.c = (TextView) findViewById3;
        View findViewById4 = findViewById(R$id.lockscreen_time_ampm);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.d = (TextView) findViewById4;
    }

    @Override // com.oplus.aiunit.vision.i6a
    public void setClockColor(int i) {
        TextView textView = this.f15167a;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dateTextView");
            textView = null;
        }
        textView.setTextColor(i);
        TextView textView3 = this.b;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeHour");
            textView3 = null;
        }
        textView3.setTextColor(i);
        TextView textView4 = this.c;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeMinute");
            textView4 = null;
        }
        textView4.setTextColor(i);
        TextView textView5 = this.d;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeAmPm");
        } else {
            textView2 = textView5;
        }
        textView2.setTextColor(i);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalSingleClockView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VerticalSingleClockView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VerticalSingleClockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
