package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.sharedalbumpage.view.a;
import com.oplus.sharealbum.bean.ShareToWxResponse;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumMemberInviteDialogHelper.kt */
/* loaded from: classes10.dex */
public final class gek extends Lambda implements Function1<ShareToWxResponse, Unit> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gek(a aVar) {
        super(1);
        this.this$0 = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ShareToWxResponse shareToWxResponse) {
        invoke(shareToWxResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(ShareToWxResponse shareToWxResponse) {
        if (shareToWxResponse != null) {
            Context requireContext = this.this$0.f15448a.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            Intrinsics.checkNotNullParameter(requireContext, "context");
            String str = ((Boolean) voe.f11360a.getValue()).booleanValue() ? "wx1e899cf7545708aa" : "wxfa9d49f0565405eb";
            IWXAPI createWXAPI = WXAPIFactory.createWXAPI(requireContext, str, true);
            j1o.f5720a = createWXAPI;
            if (createWXAPI != null) {
                createWXAPI.registerApp(str);
            }
            v0d v0d = new v0d();
            v0d.f11057a = shareToWxResponse.getId();
            v0d.b = shareToWxResponse.getPath();
            v0d.c = shareToWxResponse.getTitle();
            v0d.d = shareToWxResponse.getDesc();
            v0d.e = shareToWxResponse.getCoverByte();
            v0d.f = shareToWxResponse.getSparePath();
            v0d.g = shareToWxResponse.getMiniType();
            Intrinsics.checkNotNullParameter(v0d, "miniProgramData");
            IWXAPI iwxapi = j1o.f5720a;
            boolean z = false;
            if (iwxapi == null) {
                kg8.o("WeChatHelper", "sendMiniProgram fail: api == null", null);
            } else {
                WXMiniProgramObject wXMiniProgramObject = new WXMiniProgramObject();
                wXMiniProgramObject.webpageUrl = v0d.f;
                wXMiniProgramObject.miniprogramType = v0d.g;
                wXMiniProgramObject.userName = v0d.f11057a;
                wXMiniProgramObject.path = v0d.b;
                WXMediaMessage wXMediaMessage = new WXMediaMessage(wXMiniProgramObject);
                wXMediaMessage.title = v0d.c;
                wXMediaMessage.description = v0d.d;
                wXMediaMessage.thumbData = v0d.e;
                SendMessageToWX.Req req = new SendMessageToWX.Req();
                req.transaction = "miniProgram" + System.currentTimeMillis();
                req.message = wXMediaMessage;
                req.scene = 0;
                z = iwxapi.sendReq(req);
            }
            kg8.e("SharedAlbumMemberInviteDialogHelper", "startWechatInvite, sendMiniProgram: " + z, null);
            Intrinsics.checkNotNullParameter("success", "operResult");
            ynm.c(kom.b, "2006021006", "2006021", null, false, new vhk("success"), 12);
        }
    }
}
