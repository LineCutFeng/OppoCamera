package com.oplus.sharealbum;

import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.oplus.aiunit.vision.a2l;
import com.oplus.aiunit.vision.ack;
import com.oplus.aiunit.vision.au3;
import com.oplus.aiunit.vision.bel;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.e9k;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.f6k;
import com.oplus.aiunit.vision.fik;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.g6k;
import com.oplus.aiunit.vision.gm5;
import com.oplus.aiunit.vision.h6k;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jik;
import com.oplus.aiunit.vision.kbk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.mdk;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qhk;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.ra3;
import com.oplus.aiunit.vision.rml;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.utg;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xik;
import com.oplus.aiunit.vision.xkl;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yik;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zik;
import com.oplus.aiunit.vision.zs5;
import com.oplus.gallery.business_lib.api.ISharedSyncDM;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumFileResponse;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumUserResponse;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.ShareToCloudAlbumActivity;
import com.oplus.sharealbum.bean.SharedAlbumConfigResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedSyncDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/sharealbum/SharedSyncDM;", "Lcom/oplus/gallery/business_lib/api/ISharedSyncDM;", "<init>", "()V", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class SharedSyncDM implements ISharedSyncDM {
    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final boolean a(long j) {
        return StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, j + rml.b);
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final boolean b() {
        if (!bq4.e("is_region_cn", false, 6) || !au3.d().o(true)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final void c(boolean z) {
        au3.d().C(z);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0053, code lost:
        if (r0 > 0) goto L_0x0055;
     */
    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Integer d() {
        /*
            r3 = this;
            r3 = 0
            java.lang.String r0 = com.oplus.aiunit.vision.xck.b     // Catch: IOException -> 0x005a
            com.oplus.aiunit.vision.xck r0 = com.oplus.aiunit.vision.xck.b.a()     // Catch: IOException -> 0x005a
            java.lang.Object r0 = r0.a()     // Catch: IOException -> 0x005a
            com.oplus.aiunit.vision.cma r0 = (com.oplus.aiunit.vision.cma) r0     // Catch: IOException -> 0x005a
            com.oplus.sharealbum.bean.SharedAlbumRequest r1 = new com.oplus.sharealbum.bean.SharedAlbumRequest     // Catch: IOException -> 0x005a
            r1.<init>()     // Catch: IOException -> 0x005a
            com.oplus.aiunit.vision.xv2 r0 = r0.k(r1)     // Catch: IOException -> 0x005a
            com.oplus.aiunit.vision.nyi r0 = r0.execute()     // Catch: IOException -> 0x005a
            boolean r1 = r0.b()     // Catch: IOException -> 0x005a
            if (r1 == 0) goto L_0x006f
            T r0 = r0.b     // Catch: IOException -> 0x005a
            com.oplus.sharealbum.net.ApiResponse r0 = (com.oplus.sharealbum.net.ApiResponse) r0     // Catch: IOException -> 0x005a
            r1 = 1
            if (r0 == 0) goto L_0x002f
            boolean r2 = r0.isSuccess()     // Catch: IOException -> 0x005a
            if (r2 != r1) goto L_0x002f
            r2 = r1
            goto L_0x0030
        L_0x002f:
            r2 = r3
        L_0x0030:
            if (r2 == 0) goto L_0x006f
            java.lang.Object r2 = r0.getData()     // Catch: IOException -> 0x005a
            com.oplus.sharealbum.bean.NewMsgResponse r2 = (com.oplus.sharealbum.bean.NewMsgResponse) r2     // Catch: IOException -> 0x005a
            if (r2 == 0) goto L_0x0042
            boolean r2 = r2.getHasNew()     // Catch: IOException -> 0x005a
            if (r2 != r1) goto L_0x0042
            r2 = r1
            goto L_0x0043
        L_0x0042:
            r2 = r3
        L_0x0043:
            if (r2 != 0) goto L_0x0055
            java.lang.Object r0 = r0.getData()     // Catch: IOException -> 0x005a
            com.oplus.sharealbum.bean.NewMsgResponse r0 = (com.oplus.sharealbum.bean.NewMsgResponse) r0     // Catch: IOException -> 0x005a
            if (r0 == 0) goto L_0x0052
            int r0 = r0.getInviteMsgCount()     // Catch: IOException -> 0x005a
            goto L_0x0053
        L_0x0052:
            r0 = r3
        L_0x0053:
            if (r0 <= 0) goto L_0x006f
        L_0x0055:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch: IOException -> 0x005a
            return r3
        L_0x005a:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "execute, Exception:"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.String r2 = "SharedSyncDM"
            com.oplus.aiunit.vision.kg8.o(r2, r0, r1)
        L_0x006f:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.sharealbum.SharedSyncDM.d():java.lang.Integer");
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final ArrayList e() {
        String str;
        String str2;
        boolean z;
        String str3;
        mdk mdk = new mdk();
        List e = mdk.e();
        boolean isEmpty = e.isEmpty();
        y41 y41 = y41.f12395a;
        if (isEmpty) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new yik(mdk, 8, null), 2, null);
        } else {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new zik(mdk, e, null), 2, null);
        }
        List<SharedAlbumResponse> list = e;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (SharedAlbumResponse sharedAlbumResponse : list) {
            StringBuilder sb = new StringBuilder("getSharedAlbums name:");
            sb.append(gm5.f4648a.a(sharedAlbumResponse.getAlbumName()));
            sb.append(", path:");
            que que = que.b;
            SharedAlbumFileResponse coverFile = sharedAlbumResponse.getCoverFile();
            if (coverFile != null) {
                str = coverFile.getFilePath();
            } else {
                str = null;
            }
            sb.append(que.a(str));
            kg8.e("SharedSyncDMHelper", sb.toString(), null);
            fue e2 = a2l.b.e(sharedAlbumResponse.getAlbumId());
            Intrinsics.checkNotNullExpressionValue(e2, "getChild(...)");
            wmc h = j45.h(e2);
            Intrinsics.checkNotNull(h, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.share.SharedAlbum");
            kbk kbk = (kbk) h;
            kbk.B = sharedAlbumResponse;
            kbk.m = sharedAlbumResponse.getAlbumName();
            SharedAlbumUserResponse owner = sharedAlbumResponse.getOwner();
            if (owner != null) {
                str2 = owner.getUserName();
            } else {
                str2 = null;
            }
            if (str2 == null || str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str3 = kbk.z + kbk.A;
            } else {
                SharedAlbumUserResponse owner2 = sharedAlbumResponse.getOwner();
                if (owner2 != null) {
                    str3 = owner2.getUserName();
                } else {
                    str3 = null;
                }
            }
            kbk.j = str3;
            arrayList.add(kbk);
        }
        ra3.b(arrayList, new StringBuilder("getSharedAlbums count = "), "SharedSyncDM", null);
        return arrayList;
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final Uri f() {
        Uri uri = xkl.f12166a;
        Intrinsics.checkNotNullExpressionValue(uri, "URI_SHARE_ATLAS");
        return uri;
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final boolean g() {
        boolean z;
        if (!bq4.e("is_region_cn", false, 6)) {
            return false;
        }
        if (!au3.d().q() || !ps7.h() || ((Boolean) ps7.l0.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final String h(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "md5");
        String str2 = jik.f5913a;
        Intrinsics.checkNotNullParameter(str, "md5");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String str3 = jik.f5913a + tt7.c + "Shared_" + str + '_';
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"_data"};
        aVar.g = "_data LIKE ?";
        aVar.h = new String[]{str3 + '%'};
        aVar.k = "_data DESC";
        aVar.l = "1";
        aVar.m = new bel("_data");
        return (String) aVar.b().a();
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final void i(zs5 zs5, ArrayList arrayList, utg utg) {
        Intrinsics.checkNotNullParameter(zs5, "downloadInfo");
        Intrinsics.checkNotNullParameter(arrayList, "ioFiles");
        Intrinsics.checkNotNullParameter(utg, "iPhotoPageTransferFilesCallBack");
        Lazy<fik> lazy = fik.b;
        fik.b.a().d(zs5, arrayList, new xik(utg));
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final void j(String str, int i, String str2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(str2, "button");
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(str2, "button");
        ynm.c(kom.b, "2006021013", "2006021", null, false, new qhk(str, i, str2, i2, i3), 12);
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final void k(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "ioFiles");
        Lazy<fik> lazy = fik.b;
        fik.b.a().h(arrayList);
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedSyncDM
    public final boolean l(ResolveInfo resolveInfo, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        Intrinsics.checkNotNullParameter(arrayList, "filePaths");
        String str = f6k.f4012a;
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        Intrinsics.checkNotNullParameter(arrayList, "filePaths");
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        if (activityInfo == null || !activityInfo.name.equals(ShareToCloudAlbumActivity.class.getName())) {
            return false;
        }
        SharedAlbumConfigResponse sharedAlbumConfigResponse = ack.f1866a;
        if (sharedAlbumConfigResponse == null) {
            sharedAlbumConfigResponse = new SharedAlbumConfigResponse(0, 0, 0, 0, 0, 0, 0, 127, null);
            ack.f1866a = sharedAlbumConfigResponse;
        }
        int maxUploadCount = sharedAlbumConfigResponse.getMaxUploadCount();
        long maxUploadSizeMB = sharedAlbumConfigResponse.getMaxUploadSizeMB() * 1048576;
        kg8.e("ShareAlbumHelper", "onInterceptShare: config=" + sharedAlbumConfigResponse + " countLimit=" + maxUploadCount + " sizeLimit=" + maxUploadSizeMB, null);
        if (arrayList.size() > maxUploadCount) {
            fw4.b(y41.f12395a, new g6k(maxUploadCount));
            e9k.a(resolveInfo, true, false, 4);
        } else {
            Iterator it = arrayList.iterator();
            long j = 0;
            while (it.hasNext()) {
                j += new tt7((String) it.next()).t();
            }
            if (j <= maxUploadSizeMB) {
                return false;
            }
            fw4.b(y41.f12395a, new h6k(maxUploadSizeMB));
            e9k.a(resolveInfo, false, true, 2);
        }
        return true;
    }
}
