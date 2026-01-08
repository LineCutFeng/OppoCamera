package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class mmf extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $focusHint;
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $focusHint;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$focusHint = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setUpFocusHint] update focusHint : " + this.$focusHint;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mmf(j jVar, String str) {
        super(0);
        this.this$0 = jVar;
        this.$focusHint = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.x("PhotoDataLoadingViewModel", 7, new a(this.$focusHint));
        j jVar = this.this$0;
        jVar.w = true;
        jVar.v = this.$focusHint;
    }
}
