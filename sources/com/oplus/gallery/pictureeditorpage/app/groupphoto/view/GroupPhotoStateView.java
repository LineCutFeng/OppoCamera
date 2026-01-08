package com.oplus.gallery.pictureeditorpage.app.groupphoto.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ld6;
import com.oplus.aiunit.vision.md5;
import com.oplus.aiunit.vision.qk2;
import com.oplus.aiunit.vision.vf9;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.GPOptimizationOption;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoStateView.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR(\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@BX\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0018\u0010\u0019R(\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0000@BX\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006("}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/groupphoto/view/GroupPhotoStateView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "listener", "", "setActionNextClickListener", "Landroid/widget/TextView;", "b", "Lkotlin/Lazy;", "getTvActionNext", "()Landroid/widget/TextView;", "tvActionNext", "c", "getTvTitle", "tvTitle", "", "value", "d", "Ljava/lang/String;", "setTitleContent", "(Ljava/lang/String;)V", "titleContent", "Lcom/coui/appcompat/animation/COUIEaseInterpolator;", "e", "getEaseInterpolator", "()Lcom/coui/appcompat/animation/COUIEaseInterpolator;", "easeInterpolator", "Lcom/oplus/gallery/pictureeditorpage/app/groupphoto/GPOptimizationOption;", "<set-?>", "f", "Lcom/oplus/gallery/pictureeditorpage/app/groupphoto/GPOptimizationOption;", "getTipOption$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease", "()Lcom/oplus/gallery/pictureeditorpage/app/groupphoto/GPOptimizationOption;", "tipOption", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGroupPhotoStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoStateView.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/view/GroupPhotoStateView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,162:1\n260#2:163\n*S KotlinDebug\n*F\n+ 1 GroupPhotoStateView.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/view/GroupPhotoStateView\n*L\n138#1:163\n*E\n"})
/* loaded from: classes10.dex */
public final class GroupPhotoStateView extends FrameLayout {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public ObjectAnimator f15300a;
    public final Lazy b;
    public final Lazy c;
    public String d;
    public final Lazy e;
    public GPOptimizationOption f;

    /* compiled from: GroupPhotoStateView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15301a;

        static {
            int[] iArr = new int[GPOptimizationOption.values().length];
            try {
                iArr[GPOptimizationOption.OPTION_RESOLUTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GPOptimizationOption.OPTION_EXPRESSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15301a = iArr;
        }
    }

    /* compiled from: GroupPhotoStateView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<COUIEaseInterpolator> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIEaseInterpolator invoke() {
            return new COUIEaseInterpolator();
        }
    }

    /* compiled from: GroupPhotoStateView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<TextView> {
        final /* synthetic */ GroupPhotoStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(GroupPhotoStateView groupPhotoStateView) {
            super(0);
            this.this$0 = groupPhotoStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = (TextView) this.this$0.findViewById(R$id.group_photo_state_tv_cancel);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            textView.setMarqueeRepeatLimit(-1);
            textView.setSelected(true);
            return textView;
        }
    }

    /* compiled from: GroupPhotoStateView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<TextView> {
        final /* synthetic */ GroupPhotoStateView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(GroupPhotoStateView groupPhotoStateView) {
            super(0);
            this.this$0 = groupPhotoStateView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = (TextView) this.this$0.findViewById(R$id.group_photo_state_text);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            textView.setMarqueeRepeatLimit(-1);
            textView.setSelected(true);
            return textView;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupPhotoStateView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final COUIEaseInterpolator getEaseInterpolator() {
        return (COUIEaseInterpolator) this.e.getValue();
    }

    private final TextView getTvActionNext() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvTitle() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final void setTitleContent(String str) {
        if (!Intrinsics.areEqual(str, this.d)) {
            this.d = str;
            getTvTitle().setText(str);
        }
    }

    public final void a() {
        boolean z;
        ObjectAnimator objectAnimator = this.f15300a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.f15300a;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        boolean z2 = true;
        if (getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (getAlpha() != 0.0f) {
                z2 = false;
            }
            if (z2) {
                kg8.e("GroupPhotoStateView", "[hide] view is already hidden", null);
                return;
            }
        }
        this.f15300a = ld6.c(this, false, 0, 200, getEaseInterpolator(), new vf9(this, 0));
    }

    public final void b(GPOptimizationOption gPOptimizationOption) {
        String str;
        Intrinsics.checkNotNullParameter(gPOptimizationOption, "option");
        this.f = gPOptimizationOption;
        int i = a.f15301a[gPOptimizationOption.ordinal()];
        if (i == 1) {
            str = getContext().getString(R$string.picture_editor_group_photo_face_clarity);
        } else if (i == 2) {
            str = getContext().getString(R$string.picture_editor_group_photo_progress_optimize_face_expressions);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        setTitleContent(str);
        ObjectAnimator objectAnimator = this.f15300a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.f15300a;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        setVisibility(0);
        this.f15300a = ld6.c(this, true, 0, 200, getEaseInterpolator(), new qk2(this, 2));
    }

    public final GPOptimizationOption getTipOption$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease() {
        return this.f;
    }

    public final void setActionNextClickListener(View.OnClickListener onClickListener) {
        getTvActionNext().setOnClickListener(onClickListener);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GroupPhotoStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.picture3d_editor_group_photo_state_layout, (ViewGroup) this, true);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        md5.e(resources, false, false);
        this.b = LazyKt.lazy(new c(this));
        this.c = LazyKt.lazy(new d(this));
        this.e = LazyKt.lazy(b.INSTANCE);
    }
}
