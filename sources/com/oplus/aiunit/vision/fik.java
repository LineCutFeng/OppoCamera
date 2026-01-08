package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.android.providers.downloads.Downloads;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.g5a;
import com.oplus.channel.client.utils.Constants;
import com.oplus.cloudkitlib.base.CloudTypeIOFile;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import com.oplus.gallery.framework.abilities.ocloudsync.file.CloudThumbInfo$FormatType;
import com.oplus.gallery.framework.abilities.ocloudsync.file.CloudThumbInfo$QualityType;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.sharealbum.bean.SharedInfo;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;

/* compiled from: SharedFileIOManager.kt */
@SourceDebugExtension({"SMAP\nSharedFileIOManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFileIOManager.kt\ncom/oplus/sharealbum/sharedsync/file/SharedFileIOManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,329:1\n1603#2,9:330\n1855#2:339\n1856#2:341\n1612#2:342\n1603#2,9:343\n1855#2:352\n1856#2:354\n1612#2:355\n766#2:358\n857#2,2:359\n1603#2,9:361\n1855#2:370\n1856#2:372\n1612#2:373\n1603#2,9:374\n1855#2:383\n1856#2:385\n1612#2:386\n1603#2,9:387\n1855#2:396\n1856#2:398\n1612#2:399\n1603#2,9:400\n1855#2:409\n1856#2:411\n1612#2:412\n1#3:340\n1#3:353\n1#3:371\n1#3:384\n1#3:397\n1#3:410\n29#4:356\n81#5:357\n*S KotlinDebug\n*F\n+ 1 SharedFileIOManager.kt\ncom/oplus/sharealbum/sharedsync/file/SharedFileIOManager\n*L\n109#1:330,9\n109#1:339\n109#1:341\n109#1:342\n121#1:343,9\n121#1:352\n121#1:354\n121#1:355\n172#1:358\n172#1:359,2\n178#1:361,9\n178#1:370\n178#1:372\n178#1:373\n213#1:374,9\n213#1:383\n213#1:385\n213#1:386\n221#1:387,9\n221#1:396\n221#1:398\n221#1:399\n229#1:400,9\n229#1:409\n229#1:411\n229#1:412\n109#1:340\n121#1:353\n178#1:371\n213#1:384\n221#1:397\n229#1:410\n171#1:356\n171#1:357\n*E\n"})
/* loaded from: classes11.dex */
public final class fik {
    public static final Lazy<fik> b = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final FileTransferTaskManager f4155a;

    /* compiled from: SharedFileIOManager.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<fik> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final fik invoke() {
            return new fik();
        }
    }

    /* compiled from: SharedFileIOManager.kt */
    /* loaded from: classes11.dex */
    public static final class b {
        public static fik a() {
            return fik.b.getValue();
        }
    }

    /* compiled from: SharedFileIOManager.kt */
    /* loaded from: classes11.dex */
    public static final class c implements sna {
        @Override // com.oplus.aiunit.vision.sna
        public final lnl a(int i) {
            return aik.a();
        }
    }

    public fik() {
        EnvConfig envConfig;
        h.z.getClass();
        if (h.B) {
            envConfig = EnvConfig.PROCESS_TEST;
        } else {
            envConfig = EnvConfig.RELEASE;
        }
        this.f4155a = new FileTransferTaskManager(envConfig, 2, new c());
    }

    public static CloudTypeIOFile a(tck tck) {
        boolean z;
        Intrinsics.checkNotNullParameter(tck, Downloads.Impl.COLUMN_APP_DATA);
        String g = g(tck);
        if (g == null || g.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.o("SharedFileIOManager", "createDownloadSharedOriginFile sharedInfo is null sharedAlbumEntity " + tck, null);
            return null;
        }
        Base64.Encoder urlEncoder = Base64.getUrlEncoder();
        byte[] bytes = g.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String encodeToString = urlEncoder.encodeToString(bytes);
        CloudTypeIOFile.a aVar = CloudTypeIOFile.Companion;
        CloudIOFile createDownloadShareFile = CloudIOFile.createDownloadShareFile(tck.f10291a, "shareMetaData", "shareMetaData", tck.e, tck.f, tck.g, encodeToString);
        Intrinsics.checkNotNullExpressionValue(createDownloadShareFile, "createDownloadShareFile(...)");
        CloudDataType cloudDataType = CloudDataType.SHARE;
        Intrinsics.checkNotNullExpressionValue(cloudDataType, "SHARE");
        aVar.getClass();
        CloudTypeIOFile a2 = CloudTypeIOFile.a.a(createDownloadShareFile, cloudDataType);
        a2.setExtra(ydb.h(new uck(tck.f10291a)));
        return a2;
    }

    public static CloudTypeIOFile b(tck tck) {
        String str;
        boolean z;
        String str2;
        Intrinsics.checkNotNullParameter(tck, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(tck, "sharedAlbumEntity");
        if (tck.h == 103) {
            CloudThumbInfo$QualityType cloudThumbInfo$QualityType = CloudThumbInfo$QualityType.Q_90;
            CloudThumbInfo$FormatType cloudThumbInfo$FormatType = CloudThumbInfo$FormatType.JPG;
            Intrinsics.checkNotNullParameter(cloudThumbInfo$QualityType, "qualityType");
            Intrinsics.checkNotNullParameter(cloudThumbInfo$FormatType, "formatType");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = gg8.b(new Object[]{300, 400, cloudThumbInfo$QualityType.getQualityType(), cloudThumbInfo$FormatType.getFormatType()}, 4, "video/resize,w_%s,h_%s/quality,%s/format,%s", "format(...)");
        } else {
            t4m a2 = u4m.a((int) tck.k, (int) tck.j, DownloadSpec.COMPRESSED);
            CloudThumbInfo$QualityType cloudThumbInfo$QualityType2 = CloudThumbInfo$QualityType.Q_90;
            CloudThumbInfo$FormatType cloudThumbInfo$FormatType2 = CloudThumbInfo$FormatType.JPG;
            Intrinsics.checkNotNullParameter(cloudThumbInfo$QualityType2, "qualityType");
            Intrinsics.checkNotNullParameter(cloudThumbInfo$FormatType2, "formatType");
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = gg8.b(new Object[]{Integer.valueOf(a2.f10213a), Integer.valueOf(a2.b), cloudThumbInfo$QualityType2.getQualityType(), cloudThumbInfo$FormatType2.getFormatType()}, 4, "image/resize,w_%s,h_%s/quality,%s/format,%s", "format(...)");
        }
        String g = g(tck);
        if (g == null || g.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.o("SharedFileIOManager", "createDownloadSharedThumbFile sharedInfo is null sharedAlbumEntity " + tck, null);
            return null;
        }
        Base64.Encoder urlEncoder = Base64.getUrlEncoder();
        byte[] bytes = g.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String encodeToString = urlEncoder.encodeToString(bytes);
        kg8.e("SharedFileIOManager", k03.b("createDownloadSharedThumbFile shareInfo : ", g, " encodeShareInfo : ", encodeToString), null);
        CloudTypeIOFile.a aVar = CloudTypeIOFile.Companion;
        String str3 = tck.f10291a;
        String str4 = tck.e;
        String str5 = tck.f;
        String str6 = "";
        if (str5 == null) {
            str2 = str6;
        } else {
            str2 = str5;
        }
        String str7 = jik.f5913a;
        String str8 = tck.g;
        Intrinsics.checkNotNullParameter(str8, "filePath");
        Intrinsics.checkNotNullParameter(str2, "fileId");
        String str9 = jik.b;
        if (!pv7.s(str9)) {
            kg8.o("SharedFilePathUtil", "getShareThumbFilePath ensureMakeDirectory failed", null);
        } else {
            StringBuilder a3 = wdo.a(str9);
            a3.append(tt7.c);
            a3.append(str2);
            a3.append('_');
            a3.append(com.oplus.gallery.standard_lib.file.utils.a.z(str8));
            a3.append(".jpg");
            str6 = a3.toString();
        }
        CloudIOFile createDownloadShareThumbFile = CloudIOFile.createDownloadShareThumbFile(str3, "shareMetaData", "shareMetaData", str4, str5, str6, encodeToString, str);
        Intrinsics.checkNotNullExpressionValue(createDownloadShareThumbFile, "createDownloadShareThumbFile(...)");
        CloudDataType cloudDataType = CloudDataType.SHARE;
        Intrinsics.checkNotNullExpressionValue(cloudDataType, "SHARE");
        aVar.getClass();
        CloudTypeIOFile a4 = CloudTypeIOFile.a.a(createDownloadShareThumbFile, cloudDataType);
        a4.setExtra(ydb.h(new uck(tck.f10291a)));
        return a4;
    }

    public static CloudTypeIOFile c(tck tck) {
        boolean z;
        Intrinsics.checkNotNullParameter(tck, Downloads.Impl.COLUMN_APP_DATA);
        String g = g(tck);
        if (g == null || g.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.o("SharedFileIOManager", "createUploadSharedFile shareInfo is null sharedAlbumEntity " + tck, null);
            return null;
        }
        if3.b("createUploadSharedFile shareInfo is ", g, "SharedFileIOManager", null);
        CloudTypeIOFile.a aVar = CloudTypeIOFile.Companion;
        CloudIOFile createUploadShareFile = CloudIOFile.createUploadShareFile("shareMetaData", "shareMetaData", new tt7(tck.g).z().toString(), tck.e, g);
        Intrinsics.checkNotNullExpressionValue(createUploadShareFile, "createUploadShareFile(...)");
        CloudDataType cloudDataType = CloudDataType.SHARE;
        Intrinsics.checkNotNullExpressionValue(cloudDataType, "SHARE");
        aVar.getClass();
        CloudTypeIOFile a2 = CloudTypeIOFile.a.a(createUploadShareFile, cloudDataType);
        a2.setExtra(ydb.h(new uck(tck.f10291a)));
        return a2;
    }

    public static String g(tck tck) {
        String h = ydb.h(new SharedInfo.IOData(tck.c, tck.b, tck.d));
        if (TextUtils.isEmpty(h)) {
            kg8.o("SharedFileIOManager", "getSharedInfo ioData isEmpty", null);
            return null;
        }
        String str = tck.q;
        if (TextUtils.isEmpty(str)) {
            kg8.o("SharedFileIOManager", "getSharedInfo albumOwnerUserId isEmpty", null);
            return null;
        }
        if (str == null) {
            str = "";
        }
        String h2 = ydb.h(new SharedInfo.SpaceData(str, tck.c));
        if (TextUtils.isEmpty(h2)) {
            kg8.o("SharedFileIOManager", "getSharedInfo spaceData isEmpty", null);
            return null;
        }
        Intrinsics.checkNotNull(h);
        Intrinsics.checkNotNull(h2);
        return ydb.h(new SharedInfo(h, h2));
    }

    public final void d(zs5 zs5, ArrayList arrayList, soa soa) {
        Intrinsics.checkNotNullParameter(zs5, "downloadInfo");
        Intrinsics.checkNotNullParameter(arrayList, "ioFiles");
        Intrinsics.checkNotNullParameter(soa, "iTransferFilesCallBack");
        kg8.e("SharedFileIOManager", "downloadSharedOriginFiles", null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CloudTypeIOFile a2 = a((tck) it.next());
            if (a2 != null) {
                arrayList2.add(a2);
            }
        }
        if (!arrayList2.isEmpty()) {
            f(true, arrayList2, new gik(soa, zs5));
        }
    }

    public final void e(List list, soa soa) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        g5a.e n8;
        Intrinsics.checkNotNullParameter(list, "ioFiles");
        Intrinsics.checkNotNullParameter(soa, "iTransferFilesCallBack");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(g5a.class);
        } else {
            autoCloseable = null;
        }
        g5a g5a = (g5a) autoCloseable;
        if (g5a != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                tck tck = (tck) next;
                String str = tck.f;
                boolean z2 = false;
                if (!(str == null || str.length() == 0)) {
                    z = false;
                }
                if (!z && (n8 = g5a.n8()) != null) {
                    String str2 = tck.f;
                    Intrinsics.checkNotNull(str2);
                    z2 = Intrinsics.areEqual(n8.d(mu2.d(str2), new zu2(1, null, null, 0, 0.0f, 30)), Boolean.FALSE);
                }
                if (z2) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CloudTypeIOFile b2 = b((tck) it2.next());
                if (b2 != null) {
                    arrayList2.add(b2);
                }
            }
            kg8.e("SharedFileIOManager", "downloadSharedThumbFiles size:" + arrayList2.size(), null);
            if (!arrayList2.isEmpty()) {
                f(true, arrayList2, new hik(g5a, soa));
            }
        }
    }

    public final void f(boolean z, ArrayList arrayList, soa soa) {
        iik iik = new iik(soa);
        FileTransferTaskManager fileTransferTaskManager = this.f4155a;
        fileTransferTaskManager.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "files");
        Intrinsics.checkNotNullParameter(iik, Constants.METHOD_CALLBACK);
        TransferPriority transferPriority = TransferPriority.DEFAULT;
        if (z) {
            transferPriority = TransferPriority.MAX;
        }
        fileTransferTaskManager.d(0, transferPriority, arrayList, iik);
    }

    public final void h(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "ioFiles");
        kg8.e("SharedFileIOManager", "stopDownloadSharedOriginFiles", null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CloudTypeIOFile a2 = a((tck) it.next());
            if (a2 != null) {
                arrayList2.add(a2);
            }
        }
        this.f4155a.i(arrayList2);
    }

    public final void i(List<tck> list) {
        Intrinsics.checkNotNullParameter(list, "ioFiles");
        kg8.e("SharedFileIOManager", "stopDownloadSharedThumbFiles", null);
        ArrayList arrayList = new ArrayList();
        for (tck tck : list) {
            CloudTypeIOFile b2 = b(tck);
            if (b2 != null) {
                arrayList.add(b2);
            }
        }
        this.f4155a.i(arrayList);
    }
}
