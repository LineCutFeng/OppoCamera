package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerBeanUiId;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PmStickerUiBean.kt */
/* loaded from: classes10.dex */
public final class peh {

    /* renamed from: a  reason: collision with root package name */
    public final PmStickerBeanUiId f8472a;
    public final List<heh> b;

    public peh() {
        this((PmStickerBeanUiId) null, 3);
    }

    public final boolean equals(Object obj) {
        peh peh;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof peh) && this.f8472a == (peh = (peh) obj).f8472a && Intrinsics.areEqual(this.b, peh.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f8472a.hashCode() * 31;
        List<heh> list = this.b;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PmStickerUiBean(id=");
        sb.append(this.f8472a);
        sb.append(", stickerItems=");
        return irl.a(sb, this.b, ')');
    }

    public peh(PmStickerBeanUiId pmStickerBeanUiId, List<heh> list) {
        Intrinsics.checkNotNullParameter(pmStickerBeanUiId, "id");
        this.f8472a = pmStickerBeanUiId;
        this.b = list;
    }

    public /* synthetic */ peh(PmStickerBeanUiId pmStickerBeanUiId, int i) {
        this((i & 1) != 0 ? PmStickerBeanUiId.NONE : pmStickerBeanUiId, (List<heh>) null);
    }
}
