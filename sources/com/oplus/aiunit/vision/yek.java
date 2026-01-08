package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.sharealbum.bean.QuerySharedAlbumListResponse;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumListViewModel.kt */
/* loaded from: classes10.dex */
public final class yek extends Lambda implements Function1<QuerySharedAlbumListResponse, Unit> {
    final /* synthetic */ Function1<List<SharedAlbumResponse>, Unit> $successCallback;
    final /* synthetic */ afk this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yek(Function1<? super List<SharedAlbumResponse>, Unit> function1, afk afk) {
        super(1);
        this.$successCallback = function1;
        this.this$0 = afk;
    }

    public final void invoke(QuerySharedAlbumListResponse querySharedAlbumListResponse) {
        List<SharedAlbumResponse> list = null;
        kg8.e("SharedAlbumReloadTask", "reload success", null);
        Function1<List<SharedAlbumResponse>, Unit> function1 = this.$successCallback;
        if (querySharedAlbumListResponse != null) {
            list = querySharedAlbumListResponse.getAlbum();
        }
        function1.invoke(list);
        if (querySharedAlbumListResponse != null) {
            afk afk = this.this$0;
            afk.c = querySharedAlbumListResponse.getIndex();
            String pageSession = querySharedAlbumListResponse.getPageSession();
            if (pageSession == null) {
                pageSession = afk.d;
            }
            afk.d = pageSession;
            afk.e = querySharedAlbumListResponse.getComplete();
            List<SharedAlbumResponse> album = querySharedAlbumListResponse.getAlbum();
            boolean d = afk.d();
            mdk mdk = afk.b;
            if (d) {
                mdk.b();
            }
            List<SharedAlbumResponse> list2 = album;
            if (!(list2 == null || list2.isEmpty())) {
                mdk.a(album);
            }
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(QuerySharedAlbumListResponse querySharedAlbumListResponse) {
        invoke(querySharedAlbumListResponse);
        return Unit.INSTANCE;
    }
}
