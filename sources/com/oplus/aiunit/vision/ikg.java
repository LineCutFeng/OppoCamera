package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tjf;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class ikg extends Lambda implements Function1<tjf.c, Unit> {
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "PhotoPageManagementViewModel.focusPagerThumbnail";
        }
    }

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoPageManagementViewModel photoPageManagementViewModel) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoPageManagementViewModel.i(this.this$0, "focusPagerThumbnail");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ikg(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(1);
        this.this$0 = photoPageManagementViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tjf.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(tjf.c cVar) {
        qi8.c(a.INSTANCE, new b(this.this$0));
    }
}
