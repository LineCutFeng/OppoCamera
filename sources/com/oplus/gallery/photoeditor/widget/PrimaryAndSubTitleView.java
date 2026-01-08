package com.oplus.gallery.photoeditor.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.aiunit.vision.wvh;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: PrimaryAndSubTitleView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/PrimaryAndSubTitleView;", "Landroid/widget/LinearLayout;", "", "shouldShow", "", "setSubTitleColor", "", "d", "Lkotlin/Lazy;", "getRestrictWatermarkPaddingHorizontal", "()I", "restrictWatermarkPaddingHorizontal", "e", "getOriginalWatermarkPaddingHorizontal", "originalWatermarkPaddingHorizontal", "Lcom/coui/appcompat/animation/COUIOutEaseInterpolator;", "f", "getEaseInterpolator", "()Lcom/coui/appcompat/animation/COUIOutEaseInterpolator;", "easeInterpolator", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPrimaryAndSubTitleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrimaryAndSubTitleView.kt\ncom/oplus/gallery/photoeditor/widget/PrimaryAndSubTitleView\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,323:1\n95#2,14:324\n95#2,14:338\n95#2,14:352\n*S KotlinDebug\n*F\n+ 1 PrimaryAndSubTitleView.kt\ncom/oplus/gallery/photoeditor/widget/PrimaryAndSubTitleView\n*L\n287#1:324,14\n296#1:338,14\n304#1:352,14\n*E\n"})
/* loaded from: classes10.dex */
public final class PrimaryAndSubTitleView extends LinearLayout {
    public static final /* synthetic */ int k = 0;

    /* renamed from: a  reason: collision with root package name */
    public final AppCompatTextView f15156a;
    public final AppCompatTextView b;
    public final AppCompatTextView c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final ObjectAnimator g;
    public final ObjectAnimator h;
    public final ObjectAnimator i;
    public final ObjectAnimator j;

    /* compiled from: PrimaryAndSubTitleView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<COUIOutEaseInterpolator> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIOutEaseInterpolator invoke() {
            return new COUIOutEaseInterpolator();
        }
    }

    /* compiled from: PrimaryAndSubTitleView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Resources resources = this.$context.getResources();
            return Integer.valueOf(resources != null ? resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_master_series_title_margin_h) : 0);
        }
    }

    /* compiled from: PrimaryAndSubTitleView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Resources resources = this.$context.getResources();
            return Integer.valueOf(resources != null ? resources.getDimensionPixelSize(R$dimen.picture3d_editor_watermark_master_series_title_margin_v) : 0);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PrimaryAndSubTitleView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void d(PrimaryAndSubTitleView primaryAndSubTitleView, int i, int i2) {
        String string = primaryAndSubTitleView.getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = primaryAndSubTitleView.getResources().getString(i2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        primaryAndSubTitleView.c(string, string2, true, false, null, null);
    }

    private final COUIOutEaseInterpolator getEaseInterpolator() {
        return (COUIOutEaseInterpolator) this.f.getValue();
    }

    private final int getOriginalWatermarkPaddingHorizontal() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final int getRestrictWatermarkPaddingHorizontal() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final void setSubTitleColor(boolean z) {
        AppCompatTextView appCompatTextView = this.b;
        if (z) {
            appCompatTextView.setTextColor(getContext().getColor(R$color.picture3d_editor_watermark_series_title_text_color));
        } else {
            appCompatTextView.setTextColor(getContext().getColor(R$color.picture3d_editor_watermark_series_expand_title_text_color));
        }
    }

    public final void a(boolean z) {
        if (getVisibility() != 4) {
            if (z) {
                ObjectAnimator objectAnimator = this.j;
                Intrinsics.checkNotNull(objectAnimator);
                objectAnimator.addListener(new wvh(this));
                objectAnimator.start();
                return;
            }
            setVisibility(4);
        }
    }

    public final void b(String str, String str2, String str3) {
        boolean z;
        boolean z2 = false;
        if (str2 == null || StringsKt.isBlank(str2)) {
            z = true;
        } else {
            z = false;
        }
        AppCompatTextView appCompatTextView = this.b;
        if (!z) {
            if (str3 == null || StringsKt.isBlank(str3)) {
                z2 = true;
            }
            if (!z2) {
                appCompatTextView.setText(str2);
                this.c.setText(str3);
                return;
            }
        }
        if (str == null) {
            str = "";
        }
        appCompatTextView.setText(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003e, code lost:
        if (r8.getText().equals(r4) != false) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0049, code lost:
        if (r9.getText().equals(r2) == false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004d, code lost:
        r7 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x011a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.lang.String r18, java.lang.String r19, boolean r20, boolean r21, java.lang.String r22, java.lang.String r23) {
        /*
        // Method dump skipped, instructions count: 315
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.PrimaryAndSubTitleView.c(java.lang.String, java.lang.String, boolean, boolean, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PrimaryAndSubTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PrimaryAndSubTitleView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PrimaryAndSubTitleView(android.content.Context r6, android.util.AttributeSet r7, int r8, int r9) {
        /*
        // Method dump skipped, instructions count: 304
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.widget.PrimaryAndSubTitleView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
