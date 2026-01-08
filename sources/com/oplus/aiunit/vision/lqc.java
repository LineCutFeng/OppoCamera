package com.oplus.aiunit.vision;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: MeicamFileHelper.java */
/* loaded from: classes11.dex */
public final class lqc {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f6876a = new ConcurrentHashMap();

    @WorkerThread
    public final NvsAVFileInfo a(String str) {
        String str2;
        NvsAVFileInfo nvsAVFileInfo;
        File file;
        kg8.b("MeicamFileHelper", 3, "getNvsAVFileInfo, path: " + str);
        if (TextUtils.isEmpty(str)) {
            kg8.l("MeicamFileHelper", 3, "getNvsAVFileInfo, path is empty", null);
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (str.startsWith(StoryBoardUtils.ASSETS_PATH_HEAD) || xpc.c(str)) {
            str2 = str;
        } else {
            if (w7n.b(str)) {
                qlc g = fwb.g(Uri.parse(str));
                if (g != null) {
                    file = new File(g.w());
                } else {
                    file = null;
                }
            } else {
                file = new File(str);
            }
            if (file == null || !file.exists()) {
                str2 = mhc.d(str);
            } else {
                str2 = mhc.d(file.getAbsolutePath() + file.lastModified());
            }
        }
        StringBuilder a2 = yxh.a("getNvsAVFileInfo, generate md5: ", str2, ", time cost: ");
        a2.append(System.currentTimeMillis() - currentTimeMillis);
        a2.append("ms");
        kg8.b("MeicamFileHelper", 3, a2.toString());
        boolean isEmpty = TextUtils.isEmpty(str2);
        ConcurrentHashMap concurrentHashMap = this.f6876a;
        if (isEmpty || (nvsAVFileInfo = (NvsAVFileInfo) concurrentHashMap.get(str2)) == null) {
            long currentTimeMillis2 = System.currentTimeMillis();
            NvsStreamingContext nvsStreamingContext = dh6.b().f3268a;
            if (nvsStreamingContext == null) {
                kg8.l("MeicamFileHelper", 3, "getNvsAVFileInfo, nvsContext is null", null);
                return null;
            }
            NvsAVFileInfo aVFileInfo = nvsStreamingContext.getAVFileInfo(str);
            kg8.b("MeicamFileHelper", 3, "getNvsAVFileInfo, getAvFileInfo time cost: " + (System.currentTimeMillis() - currentTimeMillis2) + "ms");
            if (aVFileInfo == null) {
                kg8.l("MeicamFileHelper", 3, "getNvsAVFileInfo, avFileInfo is null", null);
                return null;
            }
            if (!TextUtils.isEmpty(str2)) {
                concurrentHashMap.put(str2, aVFileInfo);
            }
            kg8.b("MeicamFileHelper", 3, "getNvsAVFileInfo, total time cost: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
            return aVFileInfo;
        }
        kg8.b("MeicamFileHelper", 3, "getNvsAVFileInfo, cache hit, cachedNvsAVFileInfo = " + nvsAVFileInfo);
        return nvsAVFileInfo;
    }
}
