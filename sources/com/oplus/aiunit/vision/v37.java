package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IEliminateEngine.kt */
/* loaded from: classes10.dex */
public final class v37 {

    /* renamed from: a  reason: collision with root package name */
    public final EliminateState f11082a;
    public final n9a b;
    public final Bitmap c;
    public final List<vkb> d;
    public final int e;
    public final boolean f;
    public final Bitmap g;
    public final List<Integer> h;
    public final int i;

    public v37(EliminateState eliminateState, n9a n9a, Bitmap bitmap, List<vkb> list, int i, boolean z, Bitmap bitmap2, List<Integer> list2, int i2) {
        Intrinsics.checkNotNullParameter(eliminateState, "eliminateState");
        Intrinsics.checkNotNullParameter(list, "layerInfoList");
        Intrinsics.checkNotNullParameter(list2, "eliminatedLayerIds");
        this.f11082a = eliminateState;
        this.b = n9a;
        this.c = bitmap;
        this.d = list;
        this.e = i;
        this.f = z;
        this.g = bitmap2;
        this.h = list2;
        this.i = i2;
    }

    public final boolean equals(Object obj) {
        v37 v37;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v37) && this.f11082a == (v37 = (v37) obj).f11082a && Intrinsics.areEqual(this.b, v37.b) && Intrinsics.areEqual(this.c, v37.c) && Intrinsics.areEqual(this.d, v37.d) && this.e == v37.e && this.f == v37.f && Intrinsics.areEqual(this.g, v37.g) && Intrinsics.areEqual(this.h, v37.h) && this.i == v37.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = this.f11082a.hashCode() * 31;
        int i3 = 0;
        n9a n9a = this.b;
        if (n9a == null) {
            i = 0;
        } else {
            i = n9a.hashCode();
        }
        int i4 = (hashCode + i) * 31;
        Bitmap bitmap = this.c;
        if (bitmap == null) {
            i2 = 0;
        } else {
            i2 = bitmap.hashCode();
        }
        int a2 = rd5.a(this.f, l65.a(this.e, ra3.a(this.d, (i4 + i2) * 31, 31), 31), 31);
        Bitmap bitmap2 = this.g;
        if (bitmap2 != null) {
            i3 = bitmap2.hashCode();
        }
        return Integer.hashCode(this.i) + ra3.a(this.h, (a2 + i3) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EliminateStatus(eliminateState=");
        sb.append(this.f11082a);
        sb.append(", requester=");
        sb.append(this.b);
        sb.append(", result=");
        sb.append(this.c);
        sb.append(", layerInfoList=");
        sb.append(this.d);
        sb.append(", completeProgress=");
        sb.append(this.e);
        sb.append(", isOnlyPreComplete=");
        sb.append(this.f);
        sb.append(", textMask=");
        sb.append(this.g);
        sb.append(", eliminatedLayerIds=");
        sb.append(this.h);
        sb.append(", preCompleteEffectDuration=");
        return kj1.a(sb, this.i, ')');
    }

    public /* synthetic */ v37(EliminateState eliminateState, n9a n9a, Bitmap bitmap, int i) {
        this(eliminateState, (i & 2) != 0 ? null : n9a, (i & 4) != 0 ? null : bitmap, (i & 8) != 0 ? CollectionsKt.emptyList() : null, 0, false, null, (i & 128) != 0 ? CollectionsKt.emptyList() : null, 0);
    }
}
