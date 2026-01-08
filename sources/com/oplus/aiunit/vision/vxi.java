package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: ResourceLoader.kt */
/* loaded from: classes11.dex */
public final class vxi extends oqk<Item> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Continuation<Unit> f11457a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vxi(CancellableContinuationImpl cancellableContinuationImpl) {
        super(null, 1, null);
        this.f11457a = cancellableContinuationImpl;
    }

    @Override // com.oplus.aiunit.vision.oqk, com.oplus.aiunit.vision.oae
    public final void onCancel(Object obj) {
        Intrinsics.checkNotNullParameter((Item) obj, MapController.ITEM_LAYER_TAG);
        Result.Companion companion = Result.Companion;
        this.f11457a.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
    }

    @Override // com.oplus.aiunit.vision.oqk, com.oplus.aiunit.vision.oae
    public final void onError(ErrorCode errorCode, Object obj) {
        Item item = (Item) obj;
        Intrinsics.checkNotNullParameter(errorCode, "errCode");
        Result.Companion companion = Result.Companion;
        this.f11457a.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
    }

    @Override // com.oplus.aiunit.vision.oqk, com.oplus.aiunit.vision.oae
    public final void onFinish(Object obj) {
        Intrinsics.checkNotNullParameter((Item) obj, MapController.ITEM_LAYER_TAG);
        Result.Companion companion = Result.Companion;
        this.f11457a.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
    }
}
