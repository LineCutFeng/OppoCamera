package com.coui.component.responsiveui.status;

import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import com.baidu.mapauto.auth.net.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowFeature.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003J)\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/coui/component/responsiveui/status/WindowFeature;", "", "", "toString", "", "Landroidx/window/layout/DisplayFeature;", "component1", "Landroidx/window/layout/FoldingFeature;", "component2", "displayFeatureList", "foldingFeatureList", "copy", "", "hashCode", "other", "", "equals", a.b, "Ljava/util/List;", "getDisplayFeatureList", "()Ljava/util/List;", "b", "getFoldingFeatureList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class WindowFeature {

    /* renamed from: a  reason: collision with root package name */
    public final List<DisplayFeature> f1345a;
    public final List<FoldingFeature> b;

    public WindowFeature() {
        this(null, null, 3, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.coui.component.responsiveui.status.WindowFeature */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WindowFeature copy$default(WindowFeature windowFeature, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = windowFeature.f1345a;
        }
        if ((i & 2) != 0) {
            list2 = windowFeature.b;
        }
        return windowFeature.copy(list, list2);
    }

    public final List<DisplayFeature> component1() {
        return this.f1345a;
    }

    public final List<FoldingFeature> component2() {
        return this.b;
    }

    public final WindowFeature copy(List<? extends DisplayFeature> list, List<? extends FoldingFeature> list2) {
        Intrinsics.checkNotNullParameter(list, "displayFeatureList");
        Intrinsics.checkNotNullParameter(list2, "foldingFeatureList");
        return new WindowFeature(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowFeature)) {
            return false;
        }
        WindowFeature windowFeature = (WindowFeature) obj;
        if (Intrinsics.areEqual(this.f1345a, windowFeature.f1345a) && Intrinsics.areEqual(this.b, windowFeature.b)) {
            return true;
        }
        return false;
    }

    public final List<DisplayFeature> getDisplayFeatureList() {
        return this.f1345a;
    }

    public final List<FoldingFeature> getFoldingFeatureList() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode() + (this.f1345a.hashCode() * 31);
    }

    public String toString() {
        return "WindowFeature { displayFeature = " + this.f1345a + ", foldingFeature = " + this.b + " }";
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends androidx.window.layout.DisplayFeature> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends androidx.window.layout.FoldingFeature> */
    /* JADX WARN: Multi-variable type inference failed */
    public WindowFeature(List<? extends DisplayFeature> list, List<? extends FoldingFeature> list2) {
        Intrinsics.checkNotNullParameter(list, "displayFeatureList");
        Intrinsics.checkNotNullParameter(list2, "foldingFeatureList");
        this.f1345a = list;
        this.b = list2;
    }

    public /* synthetic */ WindowFeature(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
