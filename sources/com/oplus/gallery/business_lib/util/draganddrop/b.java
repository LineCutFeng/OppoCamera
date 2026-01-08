package com.oplus.gallery.business_lib.util.draganddrop;

import android.content.Context;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.wcl;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.util.draganddrop.DropPresenter;
import com.oplus.gallery.business_lib.util.draganddrop.listener.DropEventProxy;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DropAlbumSetManager.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function4<Context, DropPresenter.DropCode, DropEventProxy.DropSupportType, ArrayList<String>, Unit> {
    final /* synthetic */ DropAlbumSetManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(DropAlbumSetManager dropAlbumSetManager) {
        super(4);
        this.this$0 = dropAlbumSetManager;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Context context, DropPresenter.DropCode dropCode, DropEventProxy.DropSupportType dropSupportType, ArrayList<String> arrayList) {
        invoke(context, dropCode, dropSupportType, arrayList);
        return Unit.INSTANCE;
    }

    public final void invoke(Context context, DropPresenter.DropCode dropCode, DropEventProxy.DropSupportType dropSupportType, ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dropCode, "code");
        Intrinsics.checkNotNullParameter(dropSupportType, "supportType");
        Intrinsics.checkNotNullParameter(arrayList, "<anonymous parameter 3>");
        if (dropCode == DropPresenter.DropCode.CODE_NO_SAPCE) {
            this.this$0.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            wcl.c(context, OplusEnvironment.StorageType.PHONE_STORAGE, StorageLimitHelper.State.NO_SPACE, R$string.base_send_no_storage_space);
        } else if (dropSupportType == DropEventProxy.DropSupportType.CODE_ALL_NOT_SUPPORT) {
            DropAlbumSetManager dropAlbumSetManager = this.this$0;
            int i = R$string.drop_dialog_albumset_fail_all_desc;
            dropAlbumSetManager.getClass();
            BaseDropManager.d(i, context);
        } else if (dropSupportType == DropEventProxy.DropSupportType.CODE_PART_NOT_SUPPORT) {
            DropAlbumSetManager dropAlbumSetManager2 = this.this$0;
            int i2 = R$string.drop_dialog_albumset_fail_part_desc;
            dropAlbumSetManager2.getClass();
            BaseDropManager.d(i2, context);
        } else {
            kg8.o("DropAlbumSetManager", "dropResultListener-code=" + dropCode + ",supportType=" + dropSupportType, null);
        }
    }
}
