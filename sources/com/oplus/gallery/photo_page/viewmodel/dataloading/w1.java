package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class w1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyDataDirty]data dirty";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w1(j jVar) {
        super(0);
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.x("PhotoDataLoadingViewModel", 7, a.INSTANCE);
        this.this$0.r.a(a.e.C0875e.f14576a);
    }
}
