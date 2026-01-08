package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class e6g extends Lambda implements Function1<PhotoInputArgumentsViewModel.DataSource, Unit> {
    public static final e6g INSTANCE = new e6g();

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInputArgumentsViewModel.DataSource $dataSource;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoInputArgumentsViewModel.DataSource dataSource) {
            super(0);
            this.$dataSource = dataSource;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return StringsKt.trimIndent("\n                [subscribeStatesFromViewModel] except focus: " + this.$dataSource.d + ", is data set: " + this.$dataSource.k + ",\n                                               model type: " + this.$dataSource.f14604a + ", item path: " + this.$dataSource.c + ", set path: " + this.$dataSource.b + ",\n                                               should reverse data order: " + this.$dataSource.g + ", data set: " + this.$dataSource.l + "\n            ");
        }
    }

    public e6g() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoInputArgumentsViewModel.DataSource dataSource) {
        invoke(dataSource);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoInputArgumentsViewModel.DataSource dataSource) {
        kg8.c("PhotoMenuControlViewModel", 3, new a(dataSource));
    }
}
