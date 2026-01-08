package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class nmf extends Lambda implements Function0<Unit> {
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
            return "[tryOutputFocusChanged] skip output focus , cause focusSlot is invalid";
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $id;
        final /* synthetic */ boolean $isOutputFocusSuppressed;
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, j jVar, String str) {
            super(0);
            this.$isOutputFocusSuppressed = z;
            this.this$0 = jVar;
            this.$id = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryOutputFocusChanged] isOutputFocusSuppressed : " + this.$isOutputFocusSuppressed + " , slot : " + e7j.g(this.this$0) + " , id : " + this.$id;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryOutputFocusChanged] skip output focus , cause id is null";
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryOutputFocusChanged] skip output focus , cause pageOperationState is null";
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryOutputFocusChanged] failed to notify input args , cause transition is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nmf(j jVar) {
        super(0);
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        String str;
        if (e7j.g(this.this$0) == -1) {
            kg8.c("PhotoDataLoadingViewModel", 3, a.INSTANCE);
            this.this$0.u = false;
            return;
        }
        PhotoItemViewData f = e7j.f(this.this$0);
        if (f == null || (str = f.c) == null) {
            j jVar = this.this$0;
            kg8.c("PhotoDataLoadingViewModel", 3, c.INSTANCE);
            jVar.u = false;
            return;
        }
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.a value = this.this$0.c.S().T.getValue();
        if (value == null) {
            j jVar2 = this.this$0;
            kg8.c("PhotoDataLoadingViewModel", 3, d.INSTANCE);
            jVar2.u = false;
            return;
        }
        boolean a2 = value.a(a.l.b);
        kg8.c("PhotoDataLoadingViewModel", 3, new b(a2, this.this$0, str));
        j jVar3 = this.this$0;
        jVar3.u = a2;
        tum value2 = jVar3.c.J().j.getValue();
        if (value2 == null) {
            kg8.x("PhotoDataLoadingViewModel", 3, e.INSTANCE);
        } else {
            value2.h.d(e7j.g(this.this$0), str, a2);
        }
    }
}
