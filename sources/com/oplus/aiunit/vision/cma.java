package com.oplus.aiunit.vision;

import com.baidu.mapauto.auth.net.a;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.sharealbum.bean.AcceptInviteRequest;
import com.oplus.sharealbum.bean.AcceptInviteResponse;
import com.oplus.sharealbum.bean.AddInviteeRequest;
import com.oplus.sharealbum.bean.AddInviteeResponse;
import com.oplus.sharealbum.bean.CancelInviteeRequest;
import com.oplus.sharealbum.bean.CancelInviteeResponse;
import com.oplus.sharealbum.bean.ChangeSharedAlbumAttributeRequest;
import com.oplus.sharealbum.bean.ChangeSharedAlbumAttributeResponse;
import com.oplus.sharealbum.bean.CreateSharedAlbumRequest;
import com.oplus.sharealbum.bean.CreateSharedAlbumResponse;
import com.oplus.sharealbum.bean.DeleteInviteeRequest;
import com.oplus.sharealbum.bean.DeleteInviteeResponse;
import com.oplus.sharealbum.bean.DeleteSharedAlbumRequest;
import com.oplus.sharealbum.bean.NewMsgResponse;
import com.oplus.sharealbum.bean.QueryActivityResponse;
import com.oplus.sharealbum.bean.QueryInviteMsgRequest;
import com.oplus.sharealbum.bean.QueryInviteMsgResponse;
import com.oplus.sharealbum.bean.QueryItemRequest;
import com.oplus.sharealbum.bean.QueryItemResponse;
import com.oplus.sharealbum.bean.QueryMemberRequest;
import com.oplus.sharealbum.bean.QueryMemberResponse;
import com.oplus.sharealbum.bean.QuerySharedAlbumListRequest;
import com.oplus.sharealbum.bean.QuerySharedAlbumListResponse;
import com.oplus.sharealbum.bean.QuitSharedAlbumRequest;
import com.oplus.sharealbum.bean.RefuseInviteRequest;
import com.oplus.sharealbum.bean.RefuseInviteResponse;
import com.oplus.sharealbum.bean.ReportActivityReadLastRequest;
import com.oplus.sharealbum.bean.ReportActivityReadLastResponse;
import com.oplus.sharealbum.bean.ShareToWxResponse;
import com.oplus.sharealbum.bean.SharedAlbumAddItemRequest;
import com.oplus.sharealbum.bean.SharedAlbumAddItemResponse;
import com.oplus.sharealbum.bean.SharedAlbumConfigResponse;
import com.oplus.sharealbum.bean.SharedAlbumDeleteItemRequest;
import com.oplus.sharealbum.bean.SharedAlbumDeleteItemResponse;
import com.oplus.sharealbum.bean.SharedAlbumOnlineResponse;
import com.oplus.sharealbum.bean.SharedAlbumRequest;
import com.oplus.sharealbum.bean.SharedToWxRequest;
import com.oplus.sharealbum.net.ApiResponse;
import kotlin.Metadata;

/* compiled from: ISharedAlbumService.kt */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'J \u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\bH'J \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00050\r2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000bH'J\u001e\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00050\r2\b\b\u0001\u0010\f\u001a\u00020\u0010H'J\u001e\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00050\r2\b\b\u0001\u0010\f\u001a\u00020\u0010H'J\u001e\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00050\r2\b\b\u0001\u0010\f\u001a\u00020\u0015H'J\u001e\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00050\r2\b\b\u0001\u0010\f\u001a\u00020\u0018H'J\u001e\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00050\r2\b\b\u0001\u0010\f\u001a\u00020\u001bH'J\u001e\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00050\r2\b\b\u0001\u0010\u001f\u001a\u00020\u001eH'J\u001e\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00050\r2\b\b\u0001\u0010\f\u001a\u00020\u0010H'J\u001e\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00050\r2\b\b\u0001\u0010\f\u001a\u00020#H'J\u001e\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00050\r2\b\b\u0001\u0010\f\u001a\u00020\u0010H'J\u001e\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00050\r2\b\b\u0001\u0010\f\u001a\u00020\u0010H'J\u001e\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00050\r2\b\b\u0001\u0010\f\u001a\u00020)H'J\u001e\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00050\r2\b\b\u0001\u0010\f\u001a\u00020,H'J\u001e\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00050\r2\b\b\u0001\u0010\f\u001a\u00020/H'J\u001e\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00050\r2\b\b\u0001\u0010\f\u001a\u000202H'J\u001e\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00050\r2\b\b\u0001\u0010\f\u001a\u000205H'J\u001e\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u00050\r2\b\b\u0001\u0010\f\u001a\u000208H'J\u001e\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00050\r2\b\b\u0001\u0010\f\u001a\u00020;H'J\u001e\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00050\r2\b\b\u0001\u0010\f\u001a\u00020>H'J\u001e\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u00050\r2\b\b\u0001\u0010\f\u001a\u00020AH'¨\u0006D"}, d2 = {"Lcom/oplus/aiunit/vision/cma;", "", "Lcom/oplus/sharealbum/bean/SharedAlbumAddItemRequest;", "reqSharedAlbum", "Lcom/oplus/aiunit/vision/jsd;", "Lcom/oplus/sharealbum/net/ApiResponse;", "Lcom/oplus/sharealbum/bean/SharedAlbumAddItemResponse;", "q", "Lcom/oplus/sharealbum/bean/SharedAlbumDeleteItemRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumDeleteItemResponse;", "t", "Lcom/oplus/sharealbum/bean/QuerySharedAlbumListRequest;", "req", "Lcom/oplus/aiunit/vision/xv2;", "Lcom/oplus/sharealbum/bean/QuerySharedAlbumListResponse;", "s", "Lcom/oplus/sharealbum/bean/SharedAlbumRequest;", "Lcom/oplus/sharealbum/bean/SharedAlbumConfigResponse;", "d", "Lcom/oplus/sharealbum/bean/SharedAlbumOnlineResponse;", "g", "Lcom/oplus/sharealbum/bean/CreateSharedAlbumRequest;", "Lcom/oplus/sharealbum/bean/CreateSharedAlbumResponse;", "l", "Lcom/oplus/sharealbum/bean/ChangeSharedAlbumAttributeRequest;", "Lcom/oplus/sharealbum/bean/ChangeSharedAlbumAttributeResponse;", "i", "Lcom/oplus/sharealbum/bean/DeleteSharedAlbumRequest;", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "o", "Lcom/oplus/sharealbum/bean/QuitSharedAlbumRequest;", "sharedAlbumReq", "j", "Lcom/oplus/sharealbum/bean/NewMsgResponse;", "k", "Lcom/oplus/sharealbum/bean/ReportActivityReadLastRequest;", "Lcom/oplus/sharealbum/bean/ReportActivityReadLastResponse;", "n", "Lcom/oplus/sharealbum/bean/QueryActivityResponse;", a.b, "p", "Lcom/oplus/sharealbum/bean/QueryMemberRequest;", "Lcom/oplus/sharealbum/bean/QueryMemberResponse;", "v", "Lcom/oplus/sharealbum/bean/QueryInviteMsgRequest;", "Lcom/oplus/sharealbum/bean/QueryInviteMsgResponse;", "e", "Lcom/oplus/sharealbum/bean/AddInviteeRequest;", "Lcom/oplus/sharealbum/bean/AddInviteeResponse;", "h", "Lcom/oplus/sharealbum/bean/DeleteInviteeRequest;", "Lcom/oplus/sharealbum/bean/DeleteInviteeResponse;", "u", "Lcom/oplus/sharealbum/bean/CancelInviteeRequest;", "Lcom/oplus/sharealbum/bean/CancelInviteeResponse;", "f", "Lcom/oplus/sharealbum/bean/AcceptInviteRequest;", "Lcom/oplus/sharealbum/bean/AcceptInviteResponse;", "m", "Lcom/oplus/sharealbum/bean/RefuseInviteRequest;", "Lcom/oplus/sharealbum/bean/RefuseInviteResponse;", "c", "Lcom/oplus/sharealbum/bean/SharedToWxRequest;", "Lcom/oplus/sharealbum/bean/ShareToWxResponse;", "b", "Lcom/oplus/sharealbum/bean/QueryItemRequest;", "Lcom/oplus/sharealbum/bean/QueryItemResponse;", "r", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public interface cma {
    @toe("shared-atlas/v1/activity/queryActivity")
    xv2<ApiResponse<QueryActivityResponse>> a(@b92 SharedAlbumRequest sharedAlbumRequest);

    @toe("shared-atlas/v1/shareToWx")
    xv2<ApiResponse<ShareToWxResponse>> b(@b92 SharedToWxRequest sharedToWxRequest);

    @toe("shared-atlas/v1/refuseInvite")
    xv2<ApiResponse<RefuseInviteResponse>> c(@b92 RefuseInviteRequest refuseInviteRequest);

    @toe("shared-atlas/v1/getConfig")
    xv2<ApiResponse<SharedAlbumConfigResponse>> d(@b92 SharedAlbumRequest sharedAlbumRequest);

    @toe("shared-atlas/v1/queryInviteMsg")
    xv2<ApiResponse<QueryInviteMsgResponse>> e(@b92 QueryInviteMsgRequest queryInviteMsgRequest);

    @toe("shared-atlas/v1/cancelInvitee")
    xv2<ApiResponse<CancelInviteeResponse>> f(@b92 CancelInviteeRequest cancelInviteeRequest);

    @toe("shared-atlas/v1/isOnLine")
    xv2<ApiResponse<SharedAlbumOnlineResponse>> g(@b92 SharedAlbumRequest sharedAlbumRequest);

    @toe("shared-atlas/v1/addInvitee")
    xv2<ApiResponse<AddInviteeResponse>> h(@b92 AddInviteeRequest addInviteeRequest);

    @toe("shared-atlas/v1/changeAttribute")
    xv2<ApiResponse<ChangeSharedAlbumAttributeResponse>> i(@b92 ChangeSharedAlbumAttributeRequest changeSharedAlbumAttributeRequest);

    @toe("shared-atlas/v1/quit")
    xv2<ApiResponse<ChangeSharedAlbumAttributeResponse>> j(@b92 QuitSharedAlbumRequest quitSharedAlbumRequest);

    @toe("shared-atlas/v1/hasNewMsg")
    xv2<ApiResponse<NewMsgResponse>> k(@b92 SharedAlbumRequest sharedAlbumRequest);

    @toe("shared-atlas/v1/createAtlas")
    xv2<ApiResponse<CreateSharedAlbumResponse>> l(@b92 CreateSharedAlbumRequest createSharedAlbumRequest);

    @toe("shared-atlas/v1/acceptInvite")
    xv2<ApiResponse<AcceptInviteResponse>> m(@b92 AcceptInviteRequest acceptInviteRequest);

    @toe("shared-atlas/v1/activity/reportActivityReadLast")
    xv2<ApiResponse<ReportActivityReadLastResponse>> n(@b92 ReportActivityReadLastRequest reportActivityReadLastRequest);

    @toe("shared-atlas/v1/deleteAtlas")
    xv2<ApiResponse<SharedAlbumResponse>> o(@b92 DeleteSharedAlbumRequest deleteSharedAlbumRequest);

    @toe("shared-atlas/v1/queryUnprocessInviteMsg")
    xv2<ApiResponse<QueryActivityResponse>> p(@b92 SharedAlbumRequest sharedAlbumRequest);

    @toe("shared-atlas/v1/addItem")
    jsd<ApiResponse<SharedAlbumAddItemResponse>> q(@b92 SharedAlbumAddItemRequest sharedAlbumAddItemRequest);

    @toe("shared-atlas/v1/queryItem")
    xv2<ApiResponse<QueryItemResponse>> r(@b92 QueryItemRequest queryItemRequest);

    @toe("shared-atlas/v1/queryAtlas")
    xv2<ApiResponse<QuerySharedAlbumListResponse>> s(@b92 QuerySharedAlbumListRequest querySharedAlbumListRequest);

    @toe("shared-atlas/v1/deleteItem")
    jsd<ApiResponse<SharedAlbumDeleteItemResponse>> t(@b92 SharedAlbumDeleteItemRequest sharedAlbumDeleteItemRequest);

    @toe("shared-atlas/v1/deleteInvitee")
    xv2<ApiResponse<DeleteInviteeResponse>> u(@b92 DeleteInviteeRequest deleteInviteeRequest);

    @toe("shared-atlas/v1/queryMember")
    xv2<ApiResponse<QueryMemberResponse>> v(@b92 QueryMemberRequest queryMemberRequest);
}
