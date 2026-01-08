package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataLoadingDecider.kt */
/* loaded from: classes7.dex */
public final class e extends Lambda implements Function0<Unit> {
    final /* synthetic */ a.C0871a $state;

    /* compiled from: DataLoadingDecider.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[operate]mark pending create focusHint";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(a.C0871a aVar) {
        super(0);
        this.$state = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.z("DataLoadingDecider", null, a.INSTANCE);
        this.$state.f.f14568a = true;
    }
}
