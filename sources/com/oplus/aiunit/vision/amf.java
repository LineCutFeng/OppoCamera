package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class amf extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $slot;
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyFocusSlotChanged] new slot : " + this.$slot;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, j jVar) {
            super(0);
            this.$slot = i;
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyFocusSlotChanged] skip update focus view data , cause newItemViewData is null , slot : " + this.$slot + " , photoViewDataSet : " + e7j.i(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public amf(j jVar, int i) {
        super(0);
        this.this$0 = jVar;
        this.$slot = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoItemViewData a2;
        kg8.x("PhotoDataLoadingViewModel", 7, new a(this.$slot));
        v2h i = e7j.i(this.this$0);
        if (i == null || (a2 = i.a(this.$slot)) == null) {
            kg8.x("PhotoDataLoadingViewModel", 3, new b(this.$slot, this.this$0));
        } else {
            this.this$0.q(a2);
        }
    }
}
