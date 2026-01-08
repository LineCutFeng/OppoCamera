package com.oplus.gallery.foundation.ui.widget.pullrefresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.baidu.mapauto.auth.net.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseLoadingView.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/pullrefresh/BaseLoadingView;", "Landroid/widget/FrameLayout;", "Landroid/view/ViewGroup;", "parent", "", "setParent", "", a.b, "Z", "getCanTranslation", "()Z", "setCanTranslation", "(Z)V", "canTranslation", "", "b", "I", "getDragDistanceThreshold", "()I", "setDragDistanceThreshold", "(I)V", "dragDistanceThreshold", "getLoadingViewHeight", "loadingViewHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class BaseLoadingView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f14047a = true;
    public int b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract void c(float f);

    public abstract boolean d();

    public abstract void e();

    public abstract void f();

    public final boolean getCanTranslation() {
        return this.f14047a;
    }

    public final int getDragDistanceThreshold() {
        return this.b;
    }

    public abstract int getLoadingViewHeight();

    public final void setCanTranslation(boolean z) {
        this.f14047a = z;
    }

    public final void setDragDistanceThreshold(int i) {
        this.b = i;
    }

    public abstract void setParent(ViewGroup viewGroup);
}
