package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libsync.ext.CloudSyncManager;
import com.heytap.cloudkit.libsync.push.CloudPushMessage;
import com.oplus.aiunit.vision.do1;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.hs3;
import com.oplus.aiunit.vision.hu8;
import com.oplus.aiunit.vision.iu8;
import com.oplus.aiunit.vision.ixb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.mu3;
import com.oplus.aiunit.vision.ol3;
import com.oplus.aiunit.vision.pl3;
import com.oplus.aiunit.vision.ql3;
import com.oplus.aiunit.vision.qt3;
import com.oplus.aiunit.vision.rl3;
import com.oplus.aiunit.vision.tr3;
import com.oplus.gallery.business_lib.api.IPushDM;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudMediaFileSyncProcessor.kt */
/* loaded from: classes9.dex */
public final class a implements IPushDM.a {

    /* compiled from: CloudMediaFileSyncProcessor.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.ocloudsync.sync.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public /* synthetic */ class C0804a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14204a;

        static {
            int[] iArr = new int[CloudPushMessage.HandleType.values().length];
            try {
                iArr[CloudPushMessage.HandleType.SYNC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CloudPushMessage.HandleType.FULL_SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CloudPushMessage.HandleType.FULL_CLEAR_SYNC_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CloudPushMessage.HandleType.INC_CLEAR_SYNC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14204a = iArr;
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IPushDM.a
    public final boolean a(Context context, IPushDM.b bVar) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "pushMessage");
        Lazy lazy = com.oplus.gallery.framework.abilities.ocloudsync.a.f14171a;
        String str = bVar.b;
        if (!CloudSyncManager.isCloudPushMessage(str)) {
            return false;
        }
        CloudPushMessage parsePushMessage = CloudSyncManager.parsePushMessage(str);
        if (parsePushMessage == null) {
            kg8.K("CloudMediaFileSyncProcessor", "processCloudPushMessage failed to parse message", null);
        } else {
            CloudPushMessage.HandleType handleType = parsePushMessage.getHandleType();
            if (handleType == null) {
                i = -1;
            } else {
                i = C0804a.f14204a[handleType.ordinal()];
            }
            if (i == 1) {
                kg8.e("CloudMediaFileSyncProcessor", "processCloudPushMessage do sync", null);
                h.z.getClass();
                h.c.a().l(0);
                tr3.d(context, "need_fetch", true);
            } else if (i == 2) {
                kg8.e("CloudMediaFileSyncProcessor", "processCloudPushMessage do full sync", null);
                h.z.getClass();
                h.c.a().l(1);
                tr3.d(context, "need_fetch", true);
            } else if (i == 3) {
                kg8.c("CloudMediaFileSyncProcessor", 3, pl3.INSTANCE);
                h.z.getClass();
                h a2 = h.c.a();
                a2.getClass();
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                Intrinsics.checkNotNullParameter("sync_push_attach", "processType");
                Intrinsics.checkNotNullParameter("", "extendJsonParam");
                do1.b("2006014039", new mu3("sync_push_attach", ""));
                if (a2.h()) {
                    a2.j();
                }
                hs3.b().a(false, true);
                kg8.c("GallerySyncManager", 3, hu8.INSTANCE);
                int l = ixb.l();
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("cloud_sync_push_cleared_inconsistent_num", Integer.valueOf(l));
                String jsonElement = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(jsonElement, "toString(...)");
                Intrinsics.checkNotNullParameter("clear_finish", "processType");
                Intrinsics.checkNotNullParameter(jsonElement, "extendJsonParam");
                do1.b("2006014039", new mu3("clear_finish", jsonElement));
                a2.l(1);
                tr3.d(context, "need_fetch", true);
            } else if (i != 4) {
                kg8.K("CloudMediaFileSyncProcessor", "processMessage " + parsePushMessage.getHandleType() + " not supported", null);
            } else {
                kg8.c("CloudMediaFileSyncProcessor", 3, ql3.INSTANCE);
                if (Intrinsics.areEqual("reupload", parsePushMessage.getAction())) {
                    Object arrayList = new ArrayList();
                    String content = parsePushMessage.getContent();
                    if (content != null) {
                        try {
                            Object fromJson = new Gson().fromJson(content, new TypeToken<List<? extends String>>() { // from class: com.oplus.gallery.framework.abilities.ocloudsync.sync.CloudMediaFileSyncProcessor$getInvalidGlobalIdList$1$listType$1
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
                            arrayList = fromJson;
                        } catch (JsonSyntaxException e) {
                            kg8.s("CloudMediaFileSyncProcessor", 3, null, new ol3(e), 4);
                        }
                    }
                    ArrayList arrayList2 = (List) arrayList;
                    h.z.getClass();
                    h a3 = h.c.a();
                    a3.getClass();
                    Intrinsics.checkNotNullParameter(arrayList2, "sysRecordIdList");
                    if (!arrayList2.isEmpty()) {
                        if (a3.h()) {
                            a3.j();
                        }
                        qt3.h(m65.G(arrayList2.size(), "_global_id"), (String[]) arrayList2.toArray(new String[0]));
                        kg8.c("GallerySyncManager", 3, iu8.INSTANCE);
                        a3.l(0);
                    }
                    tr3.d(context, "need_fetch", true);
                } else if (Intrinsics.areEqual("recycleExpire", parsePushMessage.getAction())) {
                    kg8.c("CloudMediaFileSyncProcessor", 3, rl3.INSTANCE);
                    e01.h().d();
                }
            }
        }
        return true;
    }
}
