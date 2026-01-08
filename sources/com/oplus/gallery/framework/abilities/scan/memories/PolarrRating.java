package com.oplus.gallery.framework.abilities.scan.memories;

import android.content.Context;
import android.graphics.Bitmap;
import co.polarr.processing.Processing;
import co.polarr.processing.entities.ResultItem;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.j2l;
import com.oplus.aiunit.vision.j93;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pxa;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.svc;
import com.oplus.aiunit.vision.sxi;
import com.oplus.aiunit.vision.txi;
import com.oplus.aiunit.vision.yu2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;

/* loaded from: classes9.dex */
public class PolarrRating {
    private static final boolean DEBUG = false;
    private static final int MAX_RESULT = 40;
    private static final int MIN_RESULT = 15;
    private static final String TAG = "PolarrRating";
    private static final int TAG_PHOTO_HEIGHT = 224;
    private static final int TAG_PHOTO_WIDTH = 224;
    private static volatile PolarrRating sPolarrRating;

    public static PolarrRating getInstance() {
        if (sPolarrRating == null) {
            synchronized (PolarrRating.class) {
                if (sPolarrRating == null) {
                    sPolarrRating = new PolarrRating();
                }
            }
        }
        return sPolarrRating;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:107:0x0103 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f0 A[Catch: all -> 0x0252, TRY_LEAVE, TryCatch #1 {all -> 0x0252, blocks: (B:9:0x0035, B:10:0x0040, B:13:0x0048, B:15:0x0056, B:16:0x005c, B:18:0x0064, B:21:0x0070, B:23:0x007f, B:25:0x0087, B:27:0x008d, B:28:0x0097, B:30:0x009d, B:38:0x00d9, B:40:0x00f0), top: B:97:0x0035 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.oplus.gallery.framework.abilities.scan.memories.GroupingResult grouping(android.content.Context r24, java.util.List<com.oplus.aiunit.vision.qlc> r25, boolean r26, boolean r27, int r28, int r29) {
        /*
        // Method dump skipped, instructions count: 607
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.memories.PolarrRating.grouping(android.content.Context, java.util.List, boolean, boolean, int, int):com.oplus.gallery.framework.abilities.scan.memories.GroupingResult");
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0106  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Map<java.lang.String, java.lang.Object> ratingPhoto(android.content.Context r16, java.lang.String r17, com.oplus.aiunit.vision.qlc r18, boolean r19, boolean r20, com.oplus.aiunit.vision.daa r21, boolean r22) {
        /*
        // Method dump skipped, instructions count: 295
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.memories.PolarrRating.ratingPhoto(android.content.Context, java.lang.String, com.oplus.aiunit.vision.qlc, boolean, boolean, com.oplus.aiunit.vision.daa, boolean):java.util.Map");
    }

    private Bitmap requestBitmap(qlc qlc) {
        dka dka = (dka) ((GalleryApplication) zt4.f13129a.getApplicationContext()).a(dka.class);
        sxi b = txi.b(qlc);
        rxi rxi = new rxi(1, -1, -1, j93.f5809a, yu2.f.b, j2l.c.b);
        if (!(dka == null || b == null)) {
            try {
                pxa<Bitmap> I = dka.I(b, rxi, null, null);
                if (I != null) {
                    return I.f8733a;
                }
            } finally {
                dka.close();
            }
        }
        return null;
    }

    public GroupingResult ratingGroup(Context context, List<qlc> list, int i, int i2) {
        List<List<ResultItem>> list2;
        List<ResultItem> list3;
        kg8.d(TAG, "ratingGroup, size=" + list.size());
        GroupingResult grouping = grouping(context, list, false, false, i, i2);
        if (grouping == null || (list2 = grouping.mOptFiles) == null || list2.isEmpty() || (list3 = list2.get(0)) == null || list3.isEmpty()) {
            return null;
        }
        grouping.mBestItem = Processing.getBest(list2);
        Processing.sortGroupsByScore(list2);
        if (svc.f10098a) {
            grouping.debug(TAG, "ratingGroup");
        }
        return grouping;
    }
}
