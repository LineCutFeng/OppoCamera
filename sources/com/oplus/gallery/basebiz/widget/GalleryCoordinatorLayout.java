package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.g31;
import com.oplus.aiunit.vision.kg8;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GalleryCoordinatorLayout.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/GalleryCoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Landroid/view/ViewGroup$LayoutParams;", "params", "", "setLayoutParams", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGalleryCoordinatorLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryCoordinatorLayout.kt\ncom/oplus/gallery/basebiz/widget/GalleryCoordinatorLayout\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n*L\n1#1,76:1\n59#2,2:77\n*S KotlinDebug\n*F\n+ 1 GalleryCoordinatorLayout.kt\ncom/oplus/gallery/basebiz/widget/GalleryCoordinatorLayout\n*L\n48#1:77,2\n*E\n"})
/* loaded from: classes8.dex */
public final class GalleryCoordinatorLayout extends CoordinatorLayout {
    public static final /* synthetic */ int b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f13513a;

    /* compiled from: GalleryCoordinatorLayout.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ GalleryCoordinatorLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GalleryCoordinatorLayout galleryCoordinatorLayout) {
            super(0);
            this.this$0 = galleryCoordinatorLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "init:tryEnable=" + this.this$0.f13513a;
        }
    }

    /* compiled from: GalleryCoordinatorLayout.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $h;
        final /* synthetic */ int $oldh;
        final /* synthetic */ int $oldw;
        final /* synthetic */ int $w;
        final /* synthetic */ GalleryCoordinatorLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2, int i3, int i4, GalleryCoordinatorLayout galleryCoordinatorLayout) {
            super(0);
            this.$oldw = i;
            this.$w = i2;
            this.$oldh = i3;
            this.$h = i4;
            this.this$0 = galleryCoordinatorLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSizeChanged:" + this.$oldw + "->" + this.$w + FileHighlighter.PARAMS_DIVIDER + this.$oldh + "->" + this.$h + ",show=" + this.this$0.getVisibility();
        }
    }

    /* compiled from: GalleryCoordinatorLayout.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ ViewGroup.LayoutParams $params;
        final /* synthetic */ GalleryCoordinatorLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(GalleryCoordinatorLayout galleryCoordinatorLayout, ViewGroup.LayoutParams layoutParams) {
            super(0);
            this.this$0 = galleryCoordinatorLayout;
            this.$params = layoutParams;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setLayoutParams:size:[");
            ViewGroup.LayoutParams layoutParams = this.this$0.getLayoutParams();
            Integer num = null;
            sb.append(layoutParams != null ? Integer.valueOf(layoutParams.width) : null);
            sb.append("->");
            ViewGroup.LayoutParams layoutParams2 = this.$params;
            sb.append(layoutParams2 != null ? Integer.valueOf(layoutParams2.width) : null);
            sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            ViewGroup.LayoutParams layoutParams3 = this.this$0.getLayoutParams();
            sb.append(layoutParams3 != null ? Integer.valueOf(layoutParams3.height) : null);
            sb.append("->");
            ViewGroup.LayoutParams layoutParams4 = this.$params;
            if (layoutParams4 != null) {
                num = Integer.valueOf(layoutParams4.height);
            }
            sb.append(num);
            sb.append("],show=");
            sb.append(this.this$0.getVisibility());
            return sb.toString();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GalleryCoordinatorLayout(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        super.onSizeChanged(i, i2, i3, i4);
        Integer valueOf = Integer.valueOf(i);
        Integer valueOf2 = Integer.valueOf(i2);
        if (!this.f13513a || valueOf == null || valueOf.intValue() != 0 || valueOf2 == null || valueOf2.intValue() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            post(new g31(this, 1));
            kg8.m("GalleryCoordinatorLayout", 3, new Throwable("size is 0 err"), new b(i3, i, i4, i2, this));
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Integer num;
        boolean z;
        Integer num2 = null;
        if (layoutParams != null) {
            num = Integer.valueOf(layoutParams.width);
        } else {
            num = null;
        }
        if (layoutParams != null) {
            num2 = Integer.valueOf(layoutParams.height);
        }
        if (!this.f13513a || num == null || num.intValue() != 0 || num2 == null || num2.intValue() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.m("GalleryCoordinatorLayout", 3, new Throwable("size is 0 err"), new c(this, layoutParams));
        }
        super.setLayoutParams(layoutParams);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GalleryCoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GalleryCoordinatorLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GalleryCoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int[] iArr = R$styleable.GalleryCoordinatorLayout;
        Intrinsics.checkNotNullExpressionValue(iArr, "GalleryCoordinatorLayout");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        this.f13513a = obtainStyledAttributes.getBoolean(R$styleable.GalleryCoordinatorLayout_coordinator_tryRequestLayoutEnabled, false);
        obtainStyledAttributes.recycle();
        kg8.c("GalleryCoordinatorLayout", 3, new a(this));
    }
}
