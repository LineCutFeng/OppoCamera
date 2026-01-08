package com.oplus.aiunit.vision;

import com.oplus.sharealbum.bean.ShareToWxResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumInviteMsgRepository.kt */
/* loaded from: classes10.dex */
public final class fdk extends Lambda implements Function1<ShareToWxResponse, Unit> {
    final /* synthetic */ Function1<ShareToWxResponse, Unit> $successCallback;
    final /* synthetic */ hdk this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.sharealbum.bean.ShareToWxResponse, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fdk(hdk hdk, Function1<? super ShareToWxResponse, Unit> function1) {
        super(1);
        this.this$0 = hdk;
        this.$successCallback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ShareToWxResponse shareToWxResponse) {
        invoke(shareToWxResponse);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.sharealbum.bean.ShareToWxResponse r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L_0x0059
            java.lang.String r0 = r6.getCover()
            if (r0 == 0) goto L_0x0011
            int r1 = r0.length()
            if (r1 != 0) goto L_0x000f
            goto L_0x0011
        L_0x000f:
            r1 = 0
            goto L_0x0012
        L_0x0011:
            r1 = 1
        L_0x0012:
            if (r1 != 0) goto L_0x0059
            com.oplus.aiunit.vision.hdk r1 = r5.this$0
            r1.getClass()
            okhttp3.OkHttpClient r1 = new okhttp3.OkHttpClient
            r1.<init>()
            okhttp3.Request$Builder r2 = new okhttp3.Request$Builder
            r2.<init>()
            okhttp3.Request$Builder r0 = r2.url(r0)
            okhttp3.Request r0 = r0.build()
            r2 = 0
            okhttp3.Call r0 = r1.newCall(r0)     // Catch: IOException -> 0x0047
            okhttp3.Response r0 = r0.execute()     // Catch: IOException -> 0x0047
            boolean r1 = r0.isSuccessful()     // Catch: IOException -> 0x0045
            if (r1 == 0) goto L_0x0051
            okhttp3.ResponseBody r1 = r0.body()     // Catch: IOException -> 0x0045
            if (r1 == 0) goto L_0x0056
            byte[] r2 = r1.bytes()     // Catch: IOException -> 0x0045
            goto L_0x0056
        L_0x0045:
            r1 = move-exception
            goto L_0x004a
        L_0x0047:
            r0 = move-exception
            r1 = r0
            r0 = r2
        L_0x004a:
            java.lang.String r3 = "SharedAlbumInviteMsgRepository"
            java.lang.String r4 = "loadCoverByte fail"
            com.oplus.aiunit.vision.kg8.o(r3, r4, r1)
        L_0x0051:
            if (r0 == 0) goto L_0x0056
            r0.close()
        L_0x0056:
            r6.setCoverByte(r2)
        L_0x0059:
            kotlin.jvm.functions.Function1<com.oplus.sharealbum.bean.ShareToWxResponse, kotlin.Unit> r5 = r5.$successCallback
            r5.invoke(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fdk.invoke(com.oplus.sharealbum.bean.ShareToWxResponse):void");
    }
}
