package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class e1g extends Lambda implements Function0<Unit> {
    final /* synthetic */ b this$0;

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[focusSlotViewDataDiffObserver], isContentChanged=true, intercept lns view.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e1g(b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        boolean z;
        kg8.H("PhotoLnSViewModel", 3, a.INSTANCE);
        MutableLiveData<Boolean> mutableLiveData = this.this$0.r;
        Boolean bool = Boolean.TRUE;
        bd2.f(mutableLiveData, bool);
        this.this$0.u.setValue(null);
        b bVar = this.this$0;
        MutableLiveData<Boolean> mutableLiveData2 = bVar.s;
        qlc q = bVar.q();
        if (q == null) {
            kg8.l("PhotoLnSViewModel", 3, "[checkIsSupportLns] currentMediaItem is null, unable to execute L&S", null);
        } else if (!vlc.r(q) || ((Boolean) bVar.w.getValue()).booleanValue()) {
            if (t0d.n(q.H())) {
                PhotoViewModel photoViewModel = bVar.c;
                if (Intrinsics.areEqual(photoViewModel.P().h().e.getValue(), bool)) {
                    kg8.c("PhotoLnSViewModel", 3, w0g.INSTANCE);
                } else if (Intrinsics.areEqual(photoViewModel.U().k.getValue(), Boolean.FALSE)) {
                    kg8.c("PhotoLnSViewModel", 3, x0g.INSTANCE);
                }
            }
            if (q.X() || Intrinsics.areEqual(q.g(), nik.class.getName())) {
                kg8.c("PhotoLnSViewModel", 3, y0g.INSTANCE);
            } else if (!vlc.t(q)) {
                kg8.c("PhotoLnSViewModel", 3, z0g.INSTANCE);
            } else if (t0d.h(q.H())) {
                kg8.c("PhotoLnSViewModel", 3, a1g.INSTANCE);
            } else if (q instanceof i7n) {
                kg8.c("PhotoLnSViewModel", 3, b1g.INSTANCE);
            } else if (vlc.l(q)) {
                kg8.c("PhotoLnSViewModel", 3, c1g.INSTANCE);
            } else {
                z = true;
                bd2.g(mutableLiveData2, Boolean.valueOf(z));
            }
        } else {
            kg8.c("PhotoLnSViewModel", 3, v0g.INSTANCE);
        }
        z = false;
        bd2.g(mutableLiveData2, Boolean.valueOf(z));
    }
}
