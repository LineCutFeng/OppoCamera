package com.oplus.andes.photos.kit.search.data;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.bbi;
import com.oplus.aiunit.vision.xt0;
import com.oplus.aiunit.vision.yzb;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: AndesMultiQueryResult.java */
/* loaded from: classes7.dex */
public final class a {
    public static final String[] e = {"_id", GalleryOpenProvider.COLUMN_COVER_ID, "name", GalleryOpenProvider.COLUMN_COUNT, GalleryOpenProvider.COLUMN_ID_LIST, "score_list", "type", "album_type", "datetaken", "media_type", "cover_person_id", "cover_memories_id", "cover_gallery_id", "gallery_id_list", "gallery_count"};

    /* renamed from: a  reason: collision with root package name */
    public bbi f13206a = null;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public int d = -1;

    public static void a(Bundle bundle, QueryResultEntry queryResultEntry) {
        if (queryResultEntry.mType == 256) {
            String str = "result_list" + queryResultEntry.hashCode();
            ArrayList<? extends Parcelable> parcelableArrayList = bundle.getParcelableArrayList(str);
            if (parcelableArrayList == null) {
                parcelableArrayList = new ArrayList<>();
            }
            parcelableArrayList.add(queryResultEntry);
            yzb.a("AndesMultiQueryResult", "[addHashCodeList] name = " + queryResultEntry.mName + ", hashCode = " + queryResultEntry.hashCode() + ", count = " + queryResultEntry.mCount + ", localCount = " + queryResultEntry.mLocalCount + ", idStr = " + queryResultEntry.mIdStr);
            bundle.putParcelableArrayList(str, parcelableArrayList);
        }
    }

    public static ArrayList d(List list) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xt0 xt0 = (xt0) it.next();
            if (hashSet.add(Integer.valueOf(xt0.f12256a))) {
                arrayList.add(xt0);
            }
        }
        return arrayList;
    }

    public final void b(b bVar) {
        this.c.add(new Pair(bVar.p, bVar));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:534:0x0753 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v27, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v28, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x0778, code lost:
        r5 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:416:0x0d18, code lost:
        if (r0.split("\\s+").length > 3) goto L_0x0e98;
     */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x04af  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x067a  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x0684  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x0701  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x07b7  */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x0808  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x085d  */
    /* JADX WARNING: Removed duplicated region for block: B:304:0x08fa  */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x091e  */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x09b8  */
    /* JADX WARNING: Removed duplicated region for block: B:328:0x09ba  */
    /* JADX WARNING: Removed duplicated region for block: B:330:0x09bd  */
    /* JADX WARNING: Removed duplicated region for block: B:335:0x09f4 A[LOOP:24: B:335:0x09f4->B:337:0x09fa, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:342:0x0a1d  */
    /* JADX WARNING: Removed duplicated region for block: B:352:0x0a63 A[LOOP:26: B:350:0x0a5d->B:352:0x0a63, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:498:0x04bb A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:544:0x07f3 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:546:0x07cb A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x015b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.MatrixCursor c(int r47) {
        /*
        // Method dump skipped, instructions count: 3809
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.andes.photos.kit.search.data.a.c(int):android.database.MatrixCursor");
    }

    @NonNull
    public final String toString() {
        return "AndesMultiQueryResult{mMultiKeywordResult=" + this.c + ", mOcrQueryResult=null}";
    }
}
