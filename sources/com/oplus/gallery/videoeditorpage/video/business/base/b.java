package com.oplus.gallery.videoeditorpage.video.business.base;

import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.video.business.base.BaseResourceViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseResourceViewModel.kt */
@SourceDebugExtension({"SMAP\nBaseResourceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseResourceViewModel.kt\ncom/oplus/gallery/videoeditorpage/video/business/base/BaseResourceViewModel$download$1$onError$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
/* loaded from: classes11.dex */
public final class b extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ErrorCode $errCode;
    final /* synthetic */ Item $item;
    final /* synthetic */ BaseResourceViewModel<Item, Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Item item, BaseResourceViewModel<Item, Object> baseResourceViewModel, ErrorCode errorCode) {
        super(1);
        this.$item = item;
        this.this$0 = baseResourceViewModel;
        this.$errCode = errorCode;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (z) {
            Item item = this.$item;
            if (item != null) {
                BaseResourceViewModel<Item, Object> baseResourceViewModel = this.this$0;
                String itemUniqueId = item.getItemUniqueId();
                Intrinsics.checkNotNullExpressionValue(itemUniqueId, "getItemUniqueId(...)");
                baseResourceViewModel.z(itemUniqueId, null);
                return;
            }
            return;
        }
        this.this$0.f15707a.postValue(new a(BaseResourceViewModel.ApplyResourceState.LOAD_FILE_ERROR, this.$errCode));
    }
}
