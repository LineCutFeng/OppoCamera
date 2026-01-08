package com.oplus.gallery.videoeditorpage.video.business.base;

import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.video.business.base.BaseResourceViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseResourceViewModel.kt */
/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final BaseResourceViewModel.ApplyResourceState f15710a;
    public final ErrorCode b;

    public a(BaseResourceViewModel.ApplyResourceState applyResourceState, ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(applyResourceState, "state");
        this.f15710a = applyResourceState;
        this.b = errorCode;
    }

    public final boolean equals(Object obj) {
        a aVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && this.f15710a == (aVar = (a) obj).f15710a && this.b == aVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f15710a.hashCode() * 31;
        ErrorCode errorCode = this.b;
        if (errorCode == null) {
            i = 0;
        } else {
            i = errorCode.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "ApplyResourceData(state=" + this.f15710a + ", errorCode=" + this.b + ')';
    }
}
