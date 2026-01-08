package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.util.screen.ScreenType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutPageItemDecoration.kt */
/* loaded from: classes8.dex */
public final class n76 {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f7470a;
    public final Rect b;
    public final Rect c;
    public final float d;
    public final Function1<Integer, AlbumViewData> e;
    public final boolean f;
    public final ScreenType g;

    public n76(Rect rect, Rect rect2, Rect rect3, float f, EditShortcutAlbumSetFragment.c cVar, boolean z, ScreenType screenType) {
        Intrinsics.checkNotNullParameter(rect, "itemRect");
        Intrinsics.checkNotNullParameter(rect2, "titleRect");
        Intrinsics.checkNotNullParameter(rect3, "mediaRect");
        Intrinsics.checkNotNullParameter(cVar, "dataGetter");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        this.f7470a = rect;
        this.b = rect2;
        this.c = rect3;
        this.d = f;
        this.e = cVar;
        this.f = z;
        this.g = screenType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n76)) {
            return false;
        }
        n76 n76 = (n76) obj;
        if (Intrinsics.areEqual(this.f7470a, n76.f7470a) && Intrinsics.areEqual(this.b, n76.b) && Intrinsics.areEqual(this.c, n76.c) && Float.compare(this.d, n76.d) == 0 && Intrinsics.areEqual(this.e, n76.e) && this.f == n76.f && this.g == n76.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = ym4.a(this.d, vm2.a(this.c, vm2.a(this.b, this.f7470a.hashCode() * 31, 31), 31), 31);
        return this.g.hashCode() + rd5.a(this.f, (this.e.hashCode() + a2) * 31, 31);
    }

    public final String toString() {
        return "EditShortcutPageItemDecorationParam(itemRect=" + this.f7470a + ", titleRect=" + this.b + ", mediaRect=" + this.c + ", columnSpace=" + this.d + ", dataGetter=" + this.e + ", isRTL=" + this.f + ", screenType=" + this.g + ')';
    }
}
