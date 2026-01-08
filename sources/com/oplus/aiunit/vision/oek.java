package com.oplus.aiunit.vision;

import com.oplus.sharealbum.bean.QuerySharedAlbumListResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumMetaDataSync.kt */
/* loaded from: classes11.dex */
public final class oek extends Lambda implements Function1<QuerySharedAlbumListResponse, Unit> {
    public static final oek INSTANCE = new oek();

    public oek() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(QuerySharedAlbumListResponse querySharedAlbumListResponse) {
        invoke(querySharedAlbumListResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(QuerySharedAlbumListResponse querySharedAlbumListResponse) {
        kg8.e("SharedAlbumMetaDataSync", "onMetaDataBackupAdd reqSharedAlbumList success", null);
    }
}
