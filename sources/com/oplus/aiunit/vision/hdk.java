package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.xck;
import com.oplus.sharealbum.bean.AddInviteeRequest;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumInviteMsgRepository.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumInviteMsgRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumInviteMsgRepository.kt\ncom/oplus/gallery/sharedalbumpage/model/SharedAlbumInviteMsgRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1855#2,2:160\n*S KotlinDebug\n*F\n+ 1 SharedAlbumInviteMsgRepository.kt\ncom/oplus/gallery/sharedalbumpage/model/SharedAlbumInviteMsgRepository\n*L\n65#1:160,2\n*E\n"})
/* loaded from: classes10.dex */
public final class hdk {
    public static void a(String str, Set set, Function1 function1, Function2 function2) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(set, "phones");
        Intrinsics.checkNotNullParameter(function1, "successCallback");
        Intrinsics.checkNotNullParameter(function2, "errorCallback");
        kg8.e("SharedAlbumInviteMsgRepository", "addInvitee call", null);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Map<String, String> map = lxh.f6957a;
            Intrinsics.checkNotNullParameter(str2, "phoneNumber");
            nxh.f("tel_number", str2, jxh.INSTANCE);
        }
        AddInviteeRequest addInviteeRequest = new AddInviteeRequest(str, set);
        String str3 = xck.b;
        k2c.b(((cma) xck.b.a().a()).h(addInviteeRequest), function1, function2);
    }
}
