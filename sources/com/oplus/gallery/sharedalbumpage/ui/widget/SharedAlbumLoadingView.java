package com.oplus.gallery.sharedalbumpage.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.baidu.mapauto.auth.net.a;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumLoadingView.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\f\u0010\u0013R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/widget/SharedAlbumLoadingView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Lcom/oplus/anim/EffectiveAnimationView;", a.b, "Lcom/oplus/anim/EffectiveAnimationView;", "getAnimationView", "()Lcom/oplus/anim/EffectiveAnimationView;", "setAnimationView", "(Lcom/oplus/anim/EffectiveAnimationView;)V", "animationView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumLoadingView extends LinearLayoutCompat {

    /* renamed from: a  reason: collision with root package name */
    public EffectiveAnimationView f15442a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumLoadingView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.shared_album_layout_loading_view, (ViewGroup) this, true);
        setGravity(1);
        setOrientation(1);
        View findViewById = inflate.findViewById(R$id.animation_view);
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById;
        if (COUIDarkModeUtil.isNightMode(effectiveAnimationView.getContext())) {
            effectiveAnimationView.setAnimation("pull_down_loading_night.json");
        } else {
            effectiveAnimationView.setAnimation("pull_down_loading.json");
        }
        Intrinsics.checkNotNullExpressionValue(findViewById, "apply(...)");
        this.f15442a = effectiveAnimationView;
    }

    public final EffectiveAnimationView getAnimationView() {
        return this.f15442a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15442a.resumeAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f15442a.pauseAnimation();
    }

    public final void setAnimationView(EffectiveAnimationView effectiveAnimationView) {
        Intrinsics.checkNotNullParameter(effectiveAnimationView, "<set-?>");
        this.f15442a = effectiveAnimationView;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.shared_album_layout_loading_view, (ViewGroup) this, true);
        setGravity(1);
        setOrientation(1);
        View findViewById = inflate.findViewById(R$id.animation_view);
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById;
        if (COUIDarkModeUtil.isNightMode(effectiveAnimationView.getContext())) {
            effectiveAnimationView.setAnimation("pull_down_loading_night.json");
        } else {
            effectiveAnimationView.setAnimation("pull_down_loading.json");
        }
        Intrinsics.checkNotNullExpressionValue(findViewById, "apply(...)");
        this.f15442a = effectiveAnimationView;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.shared_album_layout_loading_view, (ViewGroup) this, true);
        setGravity(1);
        setOrientation(1);
        View findViewById = inflate.findViewById(R$id.animation_view);
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById;
        if (COUIDarkModeUtil.isNightMode(effectiveAnimationView.getContext())) {
            effectiveAnimationView.setAnimation("pull_down_loading_night.json");
        } else {
            effectiveAnimationView.setAnimation("pull_down_loading.json");
        }
        Intrinsics.checkNotNullExpressionValue(findViewById, "apply(...)");
        this.f15442a = effectiveAnimationView;
    }
}
