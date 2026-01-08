package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class f3m implements ThumbLineLayoutManager.e, FunctionAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r1m f3955a;

    public f3m(r1m r1m) {
        this.f3955a = r1m;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ThumbLineLayoutManager.e) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f3955a, r1m.class, "onThumbLineSelectionChanged", "onThumbLineSelectionChanged(I)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006f  */
    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.e
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onSelectionChanged(int r20) {
        /*
        // Method dump skipped, instructions count: 339
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.f3m.onSelectionChanged(int):void");
    }
}
