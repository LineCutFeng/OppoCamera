package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.heytap.cloudkit.libsync.push.CloudPushMessage;
import com.oplus.aiunit.vision.fik;
import com.oplus.aiunit.vision.tck;
import com.oplus.aiunit.vision.xck;
import com.oplus.cloudkitlib.base.CloudTypeIOFile;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.sharealbum.bean.QueryItemResponse;
import com.oplus.sharealbum.bean.SharedAlbumAddItemRequest;
import com.oplus.sharealbum.state.CloudKitSharedState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumSyncManager.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumSyncManager.kt\ncom/oplus/sharealbum/sharedsync/SharedAlbumSyncManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,237:1\n1855#2,2:238\n215#3,2:240\n*S KotlinDebug\n*F\n+ 1 SharedAlbumSyncManager.kt\ncom/oplus/sharealbum/sharedsync/SharedAlbumSyncManager\n*L\n90#1:238,2\n216#1:240,2\n*E\n"})
/* loaded from: classes11.dex */
public final class mfk extends rek {
    public static volatile boolean c = true;
    public static final Lazy<mfk> d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final b f7166a;
    public List<tck> b = CollectionsKt.emptyList();

    /* compiled from: SharedAlbumSyncManager.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<mfk> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final mfk invoke() {
            return new mfk();
        }
    }

    /* compiled from: SharedAlbumSyncManager.kt */
    /* loaded from: classes11.dex */
    public final class b extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ mfk f7167a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mfk mfk, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.f7167a = mfk;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            Object obj = LongBgTaskQuotaManager.f13303a;
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            LongBgTaskQuotaManager.a(context, "SharedAlbumSyncManager->SharedMetaDataHandler.handleMessage");
            mfk mfk = this.f7167a;
            mfk.getClass();
            if (tck.a.a(ut1.e(0, 29, null, "is_delete = 1  AND file_id IS NOT NULL AND file_check != 4", null, null)).isEmpty()) {
                z = !tck.a.a(ut1.e(0, 29, null, "album_id IS NULL OR global_id IS NULL AND file_check != 4", null, null)).isEmpty();
            } else {
                z = true;
            }
            if (!z) {
                kg8.e("SharedAlbumSyncManager", "backup hasNoDataUnUpload", null);
            } else {
                try {
                    mfk.c = false;
                    kg8.e("SharedAlbumMetaDataSync", "onGetAllAlbumGroup", null);
                    List<String> h = bik.h(ut1.e(0, 28, new String[]{"_id"}, null, null, "save_time ASC "));
                    if (!mfk.c) {
                        Iterator<T> it = h.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            String str = (String) it.next();
                            if (mfk.c) {
                                kg8.e("SharedAlbumSyncManager", "backup allSharedAlbums forEach isStop", null);
                                break;
                            }
                            rek.c(str, true, CloudKitSharedState.METADATA_START);
                            Intrinsics.checkNotNullParameter(str, "albumId");
                            kg8.e("SharedAlbumMetaDataSync", "onGetBackupDeleteList", null);
                            Intrinsics.checkNotNullParameter(str, "albumId");
                            List<tck> a2 = tck.a.a(ut1.e(0, 29, null, "album_id = ?  AND global_id IS NOT NULL AND is_delete = 1 ", new String[]{str}, null));
                            if (!a2.isEmpty()) {
                                mfk.b(str, a2);
                            }
                            if (mfk.c) {
                                rek.c(str, false, CloudKitSharedState.METADATA_END);
                                kg8.e("SharedAlbumSyncManager", "backup after onGetBackupDeleteList isStop", null);
                                break;
                            }
                            mfk.d(str, rek.a(str));
                            rek.c(str, false, CloudKitSharedState.METADATA_END);
                        }
                    } else {
                        kg8.e("SharedAlbumSyncManager", "backup after onGetAllAlbumGroup isStop", null);
                    }
                } finally {
                    mfk.e(!mfk.c);
                }
            }
            Object obj2 = LongBgTaskQuotaManager.f13303a;
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context2 = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            LongBgTaskQuotaManager.d(context2, "SharedAlbumSyncManager->SharedMetaDataHandler.handleMessage");
        }
    }

    public mfk() {
        Looper looper = de3.a("SharedAlbumSyncManager").getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        this.f7166a = new b(this, looper);
    }

    public final void d(String str, LinkedHashMap linkedHashMap) {
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            long longValue = ((Number) entry.getKey()).longValue();
            List list = (List) entry.getValue();
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(list, "data");
            kg8.e("SharedAlbumMetaDataSync", "onMetaDataBackupAdd albumId:" + str + ", createTime:" + longValue + ", data.size:" + list.size(), null);
            Intrinsics.checkNotNullParameter(list, "sharedAlbumList");
            ArrayList arrayList = new ArrayList();
            if (!list.isEmpty()) {
                long currentTimeMillis = System.currentTimeMillis();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    tck tck = (tck) it2.next();
                    String str2 = tck.f10291a;
                    String str3 = tck.b;
                    String str4 = tck.c;
                    String str5 = tck.d;
                    String str6 = tck.e;
                    String str7 = tck.f;
                    if (str7 == null) {
                        str7 = "";
                    }
                    arrayList.add(new QueryItemResponse.Item(str2, str3, str4, str5, str6, str7, tck.g, tck.h, tck.i, tck.j, tck.k, tck.l, tck.m, tck.n, currentTimeMillis, tck.p, tck.r));
                    it = it;
                    it2 = it2;
                    longValue = longValue;
                }
            }
            qek qek = new qek(new mdk(), str, list, this);
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(arrayList, "addItems");
            Intrinsics.checkNotNullParameter(qek, "sharedAlbumReqCallback");
            synchronized (f9i.class) {
                String a2 = e01.g().a();
                if (a2 != null) {
                    String str8 = f6k.f4012a;
                    Intrinsics.checkNotNullParameter(a2, "registerId");
                    if (au3.d().o(false)) {
                        hn3.f5143a.getClass();
                        hn3.a(a2);
                    }
                }
            }
            SharedAlbumAddItemRequest sharedAlbumAddItemRequest = new SharedAlbumAddItemRequest(str, "", arrayList);
            sharedAlbumAddItemRequest.setUniqueId(str + longValue);
            String str9 = xck.b;
            ((cma) xck.b.a().a()).q(sharedAlbumAddItemRequest).a(new nde(qek));
            it = it;
        }
    }

    public final void e(boolean z) {
        List<tck> emptyList;
        if (!z) {
            kg8.e("SharedAlbumSyncManager", "onBackUpEnd isStop", null);
            return;
        }
        Iterator<T> it = bik.h(ut1.e(0, 28, new String[]{"_id"}, null, null, "priority,save_time ASC ")).iterator();
        while (true) {
            if (!it.hasNext()) {
                emptyList = CollectionsKt.emptyList();
                break;
            }
            String str = (String) it.next();
            emptyList = tck.a.a(ut1.e(0, 29, null, "album_id = ?  AND create_time = ( SELECT create_time FROM shared_media WHERE album_id = ?  AND file_id IS NULL AND file_check != 4 AND file_check != 3 ORDER BY create_time ASC LIMIT 1) AND file_id IS NULL AND file_check != 4 AND file_check != 3", new String[]{str, str}, null));
            if (!emptyList.isEmpty()) {
                break;
            }
        }
        this.b = emptyList;
        if (emptyList.isEmpty()) {
            kg8.e("SharedAlbumSyncManager", "uploadFiles getNeedUploadIOData is empty", null);
        } else if (c) {
            kg8.e("SharedAlbumSyncManager", "uploadFiles after getNeedUploadIOData isStop", null);
        } else {
            rek.c(this.b.get(0).c, true, CloudKitSharedState.IO_UPLOAD);
            Lazy<fik> lazy = fik.b;
            fik a2 = fik.b.a();
            List<tck> list = this.b;
            nfk nfk = new nfk(this);
            a2.getClass();
            Intrinsics.checkNotNullParameter(list, "ioFiles");
            Intrinsics.checkNotNullParameter(nfk, "iTransferFilesCallBack");
            kg8.e("SharedFileIOManager", "uploadSharedFiles", null);
            ArrayList arrayList = new ArrayList();
            for (tck tck : list) {
                CloudTypeIOFile c2 = fik.c(tck);
                if (c2 != null) {
                    arrayList.add(c2);
                }
            }
            a2.f(false, arrayList, nfk);
        }
    }

    public final void f() {
        if (!c) {
            c = true;
            Lazy<fik> lazy = fik.b;
            fik a2 = fik.b.a();
            List<tck> list = this.b;
            a2.getClass();
            Intrinsics.checkNotNullParameter(list, "ioFiles");
            kg8.e("SharedFileIOManager", "stopUploadSharedFiles", null);
            ArrayList arrayList = new ArrayList();
            for (tck tck : list) {
                CloudTypeIOFile c2 = fik.c(tck);
                if (c2 != null) {
                    arrayList.add(c2);
                }
            }
            a2.f4155a.i(arrayList);
            this.f7166a.removeCallbacksAndMessages(null);
        }
    }

    public final void g() {
        kg8.e("SharedAlbumSyncManager", CloudPushMessage.OP_SYNC, null);
        if (!aik.a().b) {
            kg8.K("SharedAlbumSyncManager", "sync checkCondition failed", null);
        } else {
            this.f7166a.sendEmptyMessage(0);
        }
    }
}
