package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class fkg extends Lambda implements Function1<PhotoInputArgumentsViewModel.c, Unit> {
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fkg(PhotoPageManagementViewModel photoPageManagementViewModel) {
        super(1);
        this.this$0 = photoPageManagementViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoInputArgumentsViewModel.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0029, code lost:
        if (r0.k == true) goto L_0x002d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.c r5) {
        /*
            r4 = this;
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r5 = r4.this$0
            boolean r0 = r5.r()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r5.Q
            r2 = 3
            if (r0 != 0) goto L_0x0016
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r5.E
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel.I(r5, r0)
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel.I(r1, r0)
            goto L_0x0050
        L_0x0016:
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r5.c
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r0 = r0.J()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c> r0 = r0.n
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c r0 = (com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.c) r0
            if (r0 == 0) goto L_0x002c
            boolean r0 = r0.k
            r3 = 1
            if (r0 != r3) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r3 = 0
        L_0x002d:
            java.lang.String r0 = "PhotoPageManagementViewModel"
            if (r3 == 0) goto L_0x0041
            com.oplus.aiunit.vision.okg r1 = com.oplus.aiunit.vision.okg.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r0, r2, r1)
            com.oplus.aiunit.vision.pkg r0 = new com.oplus.aiunit.vision.pkg
            r0.<init>(r5)
            java.lang.String r5 = "PhotoPageManagementViewModel.waitSeamlessTransitionFinish"
            com.oplus.aiunit.vision.qi8.b(r5, r0)
            goto L_0x0050
        L_0x0041:
            com.oplus.aiunit.vision.qkg r3 = com.oplus.aiunit.vision.qkg.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r0, r2, r3)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r5.u
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.oplus.aiunit.vision.bd2.f(r5, r0)
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel.I(r1, r0)
        L_0x0050:
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r4 = r4.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r5 = r4.c
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r5 = r5.J()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c> r5 = r5.n
            java.lang.Object r5 = r5.getValue()
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c r5 = (com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.c) r5
            if (r5 == 0) goto L_0x0083
            com.oplus.aiunit.vision.llg r4 = r4.f
            boolean r5 = r5.p
            r4.c = r5
            if (r5 == 0) goto L_0x0083
            com.oplus.aiunit.vision.klg r5 = com.oplus.aiunit.vision.klg.j
            if (r5 != 0) goto L_0x0073
            com.oplus.aiunit.vision.klg r0 = r4.a()
            goto L_0x0074
        L_0x0073:
            r0 = r5
        L_0x0074:
            com.oplus.aiunit.vision.mlg r1 = new com.oplus.aiunit.vision.mlg
            r1.<init>(r0, r5, r4)
            java.lang.String r5 = "PhotoPageThemeManager"
            com.oplus.aiunit.vision.kg8.c(r5, r2, r1)
            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.klg> r4 = r4.b
            r4.tryEmit(r0)
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fkg.invoke(com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c):void");
    }
}
