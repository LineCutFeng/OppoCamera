package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.db.CloudDataBaseType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import java.util.ArrayList;

/* compiled from: CloudIOFileDaoImpl.java */
/* loaded from: classes6.dex */
public final class bg3 {

    /* renamed from: a  reason: collision with root package name */
    public final CloudDataBaseType f2350a;

    public bg3(CloudDataBaseType cloudDataBaseType) {
        this.f2350a = cloudDataBaseType;
    }

    public final int a(CloudIOFile cloudIOFile) {
        if (cloudIOFile.getType() == CloudIOType.UPLOAD.getType()) {
            return b().g().p(cloudIOFile.getType(), cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getFileUri(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo());
        }
        return b().g().g(cloudIOFile.getType(), cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getFilePath(), cloudIOFile.getMd5(), cloudIOFile.getCloudId(), cloudIOFile.getCloudThumbInfo(), cloudIOFile.getShareInfo());
    }

    public final CloudDataBase b() {
        return CloudDataBase.j(this.f2350a);
    }

    public final CloudIOFile c(CloudIOFile cloudIOFile) {
        ArrayList arrayList;
        if (cloudIOFile.getType() == CloudIOType.UPLOAD.getType()) {
            arrayList = b().g().C(cloudIOFile.getType(), cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getFileUri(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo());
        } else {
            arrayList = b().g().y(cloudIOFile.getType(), cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getFilePath(), cloudIOFile.getMd5(), cloudIOFile.getCloudId(), cloudIOFile.getCloudThumbInfo(), cloudIOFile.getShareInfo());
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() > 1) {
            el3.b("CloudIOFileDaoImpl", "queryExistCloudIOFile size > 1 ");
        }
        return (CloudIOFile) arrayList.get(0);
    }

    public final int d(String str, String str2, CloudIOFile cloudIOFile) {
        return b().g().e(cloudIOFile.getType(), str, str2, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getFileUri(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo());
    }

    public final void e(String str, CloudIOFile cloudIOFile) {
        b().g().x(str, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getType(), cloudIOFile.getFilePath(), cloudIOFile.getMd5(), cloudIOFile.getCloudId(), cloudIOFile.getCloudThumbInfo(), cloudIOFile.getShareInfo());
    }

    public final int f(String str, CloudIOFile cloudIOFile) {
        if (cloudIOFile.getType() != CloudIOType.UPLOAD.getType()) {
            return b().g().j(str, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getType(), cloudIOFile.getFilePath(), cloudIOFile.getMd5(), cloudIOFile.getCloudId(), cloudIOFile.getCloudThumbInfo(), cloudIOFile.getShareInfo());
        }
        return b().g().d(cloudIOFile.getType(), str, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getFileUri(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo());
    }
}
