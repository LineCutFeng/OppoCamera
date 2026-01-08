package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutAlbumSetReloadTask.kt */
/* loaded from: classes8.dex */
public final class g46 extends wi0 {
    public final yca q;
    public final Function0<Unit> r;
    public Function0<x56> s = f46.INSTANCE;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g46(a aVar, o76 o76, boolean z, jpi jpi, yca yca, EditShortcutAlbumSetViewModel.e eVar) {
        super(aVar, o76, z, jpi);
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(o76, "reloadInfo");
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        Intrinsics.checkNotNullParameter(eVar, "onLoadingAfter");
        this.q = yca;
        this.r = eVar;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final yca e() {
        return this.q;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.cu1, com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final /* bridge */ /* synthetic */ Unit h() {
        t();
        return null;
    }

    @Override // com.oplus.aiunit.vision.cu1
    public final po1 p() {
        return this.s.invoke();
    }

    @Override // com.oplus.aiunit.vision.cu1
    public final Unit t() {
        super.h();
        this.r.invoke();
        return null;
    }
}
