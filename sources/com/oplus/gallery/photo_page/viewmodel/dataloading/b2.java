package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class b2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.pagemanagement.a $state;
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
            return "[updateDataLoadingMode] skip update loading mode , cause state is null";
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isBgDataLoadSuppressed;
        final /* synthetic */ boolean $isFgDataLoadSuppressed;
        final /* synthetic */ DataLoadingMode $mode;
        final /* synthetic */ com.oplus.gallery.photo_page.viewmodel.pagemanagement.a $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(DataLoadingMode dataLoadingMode, com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar, boolean z, boolean z2) {
            super(0);
            this.$mode = dataLoadingMode;
            this.$state = aVar;
            this.$isFgDataLoadSuppressed = z;
            this.$isBgDataLoadSuppressed = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateDataLoadingMode]update data loading mode : " + this.$mode + " , new state : " + this.$state + " , isFgDataLoadSuppressed : " + this.$isFgDataLoadSuppressed + " , isBgDataLoadSuppressed : " + this.$isBgDataLoadSuppressed;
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
            return "[updateDataLoadingMode] try output focus changed";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b2(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar, j jVar) {
        super(0);
        this.$state = aVar;
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        DataLoadingMode dataLoadingMode;
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar = this.$state;
        if (aVar == null) {
            kg8.x("PhotoDataLoadingViewModel", 3, a.INSTANCE);
            return;
        }
        boolean a2 = aVar.a(a.d.b);
        boolean a3 = this.$state.a(a.c.b);
        boolean z = !a2;
        boolean z2 = !a3;
        DataLoadingMode.Companion.getClass();
        if (z && z2) {
            dataLoadingMode = DataLoadingMode.ReloadForever;
        } else if (z && !z2) {
            dataLoadingMode = DataLoadingMode.ReloadInForeground;
        } else if (!z && z2) {
            dataLoadingMode = DataLoadingMode.ReloadInBackground;
        } else if (z || z2) {
            dataLoadingMode = DataLoadingMode.ForbiddenForever;
        } else {
            dataLoadingMode = DataLoadingMode.ForbiddenForever;
        }
        kg8.x("PhotoDataLoadingViewModel", 7, new b(dataLoadingMode, this.$state, a2, a3));
        this.this$0.r.a(new a.e.d(dataLoadingMode));
        if (this.this$0.u) {
            kg8.x("PhotoDataLoadingViewModel", 3, c.INSTANCE);
            j.p(this.this$0);
        }
    }
}
