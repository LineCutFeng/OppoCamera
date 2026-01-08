package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.z55;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class m0 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ int $index;
    final /* synthetic */ String $itemPath;
    final /* synthetic */ z55<PhotoItemViewData> $snapshot;
    final /* synthetic */ j.e this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function1<PhotoItemViewData, Boolean> {
        final /* synthetic */ String $itemPath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.$itemPath = str;
        }

        public final Boolean invoke(PhotoItemViewData photoItemViewData) {
            Intrinsics.checkNotNullParameter(photoItemViewData, "photoItemViewData");
            return Boolean.valueOf(Intrinsics.areEqual(photoItemViewData.c, this.$itemPath));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m0(j.e eVar, String str, int i, z55<PhotoItemViewData> z55) {
        super(0);
        this.this$0 = eVar;
        this.$itemPath = str;
        this.$index = i;
        this.$snapshot = z55;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        j.e eVar = this.this$0;
        String str = this.$itemPath;
        return Boolean.valueOf(eVar.d(str, this.$index, this.$snapshot.d, new a(str)));
    }
}
