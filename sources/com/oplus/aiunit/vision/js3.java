package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: CloudSyncFileManager.java */
/* loaded from: classes9.dex */
public final class js3 {
    public static volatile js3 b;

    /* renamed from: a  reason: collision with root package name */
    public final Context f6018a;

    public js3(Context context) {
        this.f6018a = context.getApplicationContext();
        Log.d("LocalInsertStateUtils", "resetInsertStatus");
        awb.a(false);
    }

    public static void a() {
        h.z.getClass();
        h.c.a().l(0);
    }

    public static void b(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            if (bi8.n()) {
                kg8.C("CloudSyncFileManager", null, new is3(arrayList, 0));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (aVar != null && !TextUtils.isEmpty(aVar.k)) {
                    arrayList2.add(new us5(aVar, DownloadSpec.COMPRESSED));
                    if (arrayList2.size() > 100) {
                        h.z.getClass();
                        h.c.a().d(arrayList2);
                        arrayList2 = new ArrayList();
                    }
                }
            }
            if (arrayList2.size() > 0) {
                h.z.getClass();
                h.c.a().d(arrayList2);
            }
        }
    }

    public static js3 c(Context context) {
        if (b == null) {
            synchronized (js3.class) {
                if (b == null) {
                    b = new js3(context);
                }
            }
        }
        return b;
    }

    @WorkerThread
    public final void d(String str) {
        Context context;
        if (str == null || (context = this.f6018a) == null) {
            kg8.A("CloudSyncFileManager", "syncReplaceCloudFile, uri or context is empty.");
        } else if (!tr3.c(context)) {
            kg8.A("CloudSyncFileManager", "syncReplaceCloudFile, anchor is null.");
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_operation", (Integer) 2);
            int q = ixb.f5668a.q(contentValues, "_data=?", new String[]{str});
            kg8.A("CloudSyncFileManager", "syncReplaceCloudFile, updateImages count: " + q);
            c(zt4.f13129a).getClass();
            a();
        }
    }
}
