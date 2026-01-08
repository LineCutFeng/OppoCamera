package com.heytap.cloudkit.libsync.io.slicerule;

import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.vq3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudSliceHelper {
    private static final String TAG = "CloudSliceHelper";

    private CloudSliceHelper() {
    }

    public static List<vq3> getAllCloudSliceFileList(long j, long j2, int i, CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        boolean z;
        CloudDataBase k = CloudDataBase.k(cloudDataType);
        ArrayList g = k.i().g(cloudIOFile.getId());
        if (!g.isEmpty() && g.size() != i) {
            g.clear();
            CloudIOLogger.e(TAG, "getAllCloudSliceFileList resume not same file resumeCloudSliceFileListSize:" + g.size() + " != sliceCount:" + i + ", deleteResult:" + k.i().d(cloudIOFile.getId()));
        }
        if (g.isEmpty()) {
            int i2 = 0;
            while (i2 < i) {
                if (i2 == i - 1) {
                    z = true;
                } else {
                    z = false;
                }
                i2++;
                g.add(new vq3(i2, cloudIOFile.getId(), j2, CloudSliceRuleController.getChunkSize(z, j2, i, j)));
            }
            k.i().k(g);
        }
        return g;
    }

    public static void updateCloudSliceFileList(List<Integer> list, CloudIOFile cloudIOFile, long j, long j2, int i, CloudDataType cloudDataType) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            if (num.intValue() == i) {
                z = true;
            } else {
                z = false;
            }
            long chunkSize = CloudSliceRuleController.getChunkSize(z, j2, i, j);
            arrayList.add(new vq3(num.intValue(), cloudIOFile.getId(), j2, chunkSize));
        }
        CloudDataBase.k(cloudDataType).i().k(arrayList);
    }
}
