package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PopupMenuConfigRuleImpl.kt */
@SourceDebugExtension({"SMAP\nPopupMenuConfigRuleImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopupMenuConfigRuleImpl.kt\ncom/oplus/gallery/basebiz/widget/PopupMenuConfigRuleImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
/* loaded from: classes8.dex */
public final class hjh implements gjh {

    /* renamed from: a  reason: collision with root package name */
    public final View f5111a;
    public final Context b;
    public final Rect c = new Rect();
    public boolean d;
    public int e;
    public int f;

    /* compiled from: PopupMenuConfigRuleImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ViewGroup.MarginLayoutParams $params;
        final /* synthetic */ int $viewOnScreenX;
        final /* synthetic */ hjh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(hjh hjh, int i, ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(0);
            this.this$0 = hjh;
            this.$viewOnScreenX = i;
            this.$params = marginLayoutParams;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getDisplayFrame():: " + this.this$0.f5111a.getMeasuredWidth() + ",screenX: " + this.$viewOnScreenX + ",params.getMarginStart: " + this.$params.getMarginStart();
        }
    }

    /* compiled from: PopupMenuConfigRuleImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$width = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isViewInLeftHalfOrCenterScreen : widthPixels : " + this.$width;
        }
    }

    /* compiled from: PopupMenuConfigRuleImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isLeft;
        final /* synthetic */ Ref.IntRef $localWindowWidth;
        final /* synthetic */ hjh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, hjh hjh, Ref.IntRef intRef) {
            super(0);
            this.$isLeft = z;
            this.this$0 = hjh;
            this.$localWindowWidth = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isViewInLeftHalfOrCenterScreen return: " + this.$isLeft + " screenWidth:" + this.this$0.f + " localWindowWidth:" + this.$localWindowWidth.element;
        }
    }

    public hjh(View view, Context context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5111a = view;
        this.b = context;
    }

    public final int a(View view, boolean z) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        RectF rectF = new RectF(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            Matrix matrix2 = new Matrix();
            matrix.invert(matrix2);
            matrix2.mapRect(rectF);
        }
        if (this.e != 0 && !z && !ResourceUtils.e(this.b)) {
            iArr[0] = iArr[0] - this.e;
        }
        return (int) (((float) iArr[0]) + rectF.left);
    }

    public final boolean b() {
        Activity activity;
        int i;
        Context context = this.b;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null) {
            i = ogj.f(activity).x;
        } else {
            i = context.getResources().getDisplayMetrics().widthPixels;
            kg8.c("PopupMenuConfigRuleHelper", 3, new b(i));
        }
        this.f = i;
        Ref.IntRef intRef = new Ref.IntRef();
        int i2 = this.f;
        intRef.element = i2;
        int i3 = this.e;
        if (i3 != 0) {
            intRef.element = i2 - i3;
        }
        View view = this.f5111a;
        boolean z = false;
        if ((view.getWidth() / 2) + a(view, false) <= intRef.element / 2) {
            z = true;
        }
        kg8.c("PopupMenuConfigRuleHelper", 3, new c(z, this, intRef));
        return z;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public final int getBarrierDirection() {
        if (b()) {
            return 0;
        }
        return 2;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public final Rect getDisplayFrame() {
        Rect rect = new Rect();
        View view = this.f5111a;
        int a2 = a(view, true);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        kg8.c("PopupMenuConfigRuleHelper", 3, new a(this, a2, (ViewGroup.MarginLayoutParams) layoutParams));
        Context context = this.b;
        int a3 = ResourceUtils.a(context, 16.0f);
        if (b()) {
            if (!ResourceUtils.e(context)) {
                int i = this.e + a3;
                if (a2 < i || a2 < a3) {
                    a2 = i;
                }
            } else if (a2 < a3) {
                a2 = a3;
            }
            rect.right = a2;
        } else {
            int measuredWidth = view.getMeasuredWidth() + a2;
            if (!ResourceUtils.e(context)) {
                int i2 = this.f - a3;
                if (measuredWidth > i2) {
                    measuredWidth = i2;
                }
            } else {
                int i3 = (this.f - this.e) - a3;
                if (measuredWidth > i3) {
                    measuredWidth = i3;
                }
            }
            rect.left = measuredWidth;
        }
        return rect;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public final Rect getOutsets() {
        return this.c;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public final boolean getPopupMenuRuleEnabled() {
        return this.d;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public final int getType() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.gjh
    public final void setOffsetX(int i) {
        this.e = i;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public final void setPopupMenuRuleEnabled(boolean z) {
        this.d = z;
    }
}
