package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataLoadingDecider.kt */
/* loaded from: classes7.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ a.C0871a $state;
    final /* synthetic */ a this$0;

    /* compiled from: DataLoadingDecider.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[operate]load create focusHint";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(a.C0871a aVar, a aVar2) {
        super(0);
        this.$state = aVar;
        this.this$0 = aVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.z("DataLoadingDecider", null, a.INSTANCE);
        a.b bVar = this.$state.f;
        bVar.f14568a = false;
        bVar.b = false;
        bVar.c = false;
        a aVar = this.this$0;
        a.d.C0873a aVar2 = a.d.C0873a.f14569a;
        aVar.getClass();
        aVar.c.a(new a.e.h(aVar2));
    }
}
