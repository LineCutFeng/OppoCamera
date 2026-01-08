package com.oplus.gallery.searchpage;

import android.app.Activity;
import android.app.SearchableInfo;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.ikj;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pbb;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.stb;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.t1o;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.searchpage.SearchRecommendFragment;
import com.oplus.gallery.searchpage.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: SearchRecommendDataLoader.java */
/* loaded from: classes10.dex */
public final class h implements f.b {

    /* renamed from: a  reason: collision with root package name */
    public final g f15369a;
    public final iwh b;
    public final Activity c;
    public stb d;
    public SearchRecommendFragment.SearchRecommendRecyclerViewAdapter e;
    public f f;
    public f g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public SearchableInfo i;
    public final t1o j;

    /* compiled from: SearchRecommendDataLoader.java */
    /* loaded from: classes10.dex */
    public class a implements ecb<List<String>> {

        /* renamed from: a  reason: collision with root package name */
        public final int f15370a;

        public a(int i) {
            this.f15370a = 0;
            this.f15370a = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Can't wrap try/catch for region: R(35:81|(1:83)|84|282|85|(3:267|87|(38:89|90|312|91|92|304|93|94|298|95|106|110|316|111|(3:294|113|(29:115|116|292|117|118|290|119|127|131|310|132|133|308|134|(3:302|136|(3:138|(2:141|139)|324))|148|(3:150|(2:152|327)(2:153|326)|154)|325|155|(2:158|156)|328|159|(2:161|(9:163|(4:166|(3:330|168|(3:332|170|335)(3:331|171|336))(1:334)|333|164)|329|172|174|(1:176)|177|(1:179)(12:180|(1:182)|183|265|184|(3:286|186|(19:188|189|284|190|191|280|192|193|276|194|(11:199|200|300|201|202|296|203|204|271|205|195)|211|(2:214|212)|339|226|230|(1:232)(1:233)|234|(1:236)(2:237|(1:239)(2:240|(1:242)(3:243|(3:245|(1:247)|248)|249)))))|225|226|230|(0)(0)|234|(0)(0))|250))|173|174|(0)|177|(0)(0)|250))|126|127|131|310|132|133|308|134|(0)|148|(0)|325|155|(1:156)|328|159|(0)|173|174|(0)|177|(0)(0)|250))|105|106|110|316|111|(0)|126|127|131|310|132|133|308|134|(0)|148|(0)|325|155|(1:156)|328|159|(0)|173|174|(0)|177|(0)(0)|250) */
        /* JADX WARNING: Code restructure failed: missing block: B:128:0x0323, code lost:
            r0 = th;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:129:0x0324, code lost:
            r19 = r6;
            r20 = r7;
            r2 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:143:0x039e, code lost:
            r0 = th;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:144:0x03a0, code lost:
            r0 = th;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:145:0x03a1, code lost:
            r1 = r19;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:146:0x03a3, code lost:
            r2 = null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x00bb, code lost:
            if (com.oplus.aiunit.vision.r8j.b(r7, null, "cta_has_not_show_history_close_network_status", false) != false) goto L_0x00bd;
         */
        /* JADX WARNING: Removed duplicated region for block: B:150:0x03c9  */
        /* JADX WARNING: Removed duplicated region for block: B:158:0x03fd A[LOOP:3: B:156:0x03f7->B:158:0x03fd, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:161:0x0411  */
        /* JADX WARNING: Removed duplicated region for block: B:176:0x046b  */
        /* JADX WARNING: Removed duplicated region for block: B:179:0x04a8  */
        /* JADX WARNING: Removed duplicated region for block: B:180:0x04bb  */
        /* JADX WARNING: Removed duplicated region for block: B:232:0x0651  */
        /* JADX WARNING: Removed duplicated region for block: B:233:0x065d  */
        /* JADX WARNING: Removed duplicated region for block: B:236:0x0691  */
        /* JADX WARNING: Removed duplicated region for block: B:237:0x06a4  */
        /* JADX WARNING: Removed duplicated region for block: B:278:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:294:0x02b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:302:0x0361 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.ecb
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.List<java.lang.String> e(com.oplus.aiunit.vision.fcb r25) {
            /*
            // Method dump skipped, instructions count: 1845
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.h.a.e(com.oplus.aiunit.vision.fcb):java.lang.Object");
        }
    }

    /* compiled from: SearchRecommendDataLoader.java */
    /* loaded from: classes10.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f15371a;
        public String b;
        public String c;
        public List<pbb> d;
        public f e;
        public boolean f;
        public int g;

        public final String toString() {
            int i;
            StringBuilder sb = new StringBuilder("GroupInfo[type:");
            sb.append(this.f15371a);
            sb.append(", name:");
            sb.append(this.b);
            sb.append(", exName:");
            sb.append(this.c);
            sb.append(", itemSize:");
            List<pbb> list = this.d;
            if (list != null) {
                i = list.size();
            } else {
                i = -1;
            }
            sb.append(i);
            return sb.toString();
        }
    }

    public h(FragmentActivity fragmentActivity, iwh iwh) {
        this.c = fragmentActivity;
        this.j = new t1o(fragmentActivity, R$string.common_msg_loading);
        this.b = iwh;
        this.f15369a = new g(this, fragmentActivity.getMainLooper());
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01a9  */
    /* JADX WARNING: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(com.oplus.gallery.searchpage.h r20, android.app.Activity r21, android.app.SearchableInfo r22, int r23, boolean r24) {
        /*
        // Method dump skipped, instructions count: 434
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.h.a(com.oplus.gallery.searchpage.h, android.app.Activity, android.app.SearchableInfo, int, boolean):void");
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01b1  */
    /* JADX WARNING: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(com.oplus.gallery.searchpage.h r18, android.app.Activity r19, android.app.SearchableInfo r20, int r21, boolean r22) {
        /*
        // Method dump skipped, instructions count: 442
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.searchpage.h.b(com.oplus.gallery.searchpage.h, android.app.Activity, android.app.SearchableInfo, int, boolean):void");
    }

    public static List c(ArrayList arrayList) {
        ArrayList arrayList2;
        if (arrayList.isEmpty()) {
            kg8.K("SearchRecommendDataLoader", "getItemInfoList, ItemInfoList is null", null);
            return arrayList;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(((pbb) it.next()).e);
            sb.append(",");
        }
        int lastIndexOf = sb.lastIndexOf(",");
        if (lastIndexOf != -1) {
            sb.deleteCharAt(lastIndexOf);
        }
        ikj ikj = (ikj) j45.h(t1l.e1);
        if (ikj == null) {
            return null;
        }
        ikj.d0(new ikj.a(sb.toString()));
        synchronized (ikj) {
            arrayList2 = new ArrayList();
            if (ikj.M(0, arrayList.size()).isEmpty()) {
                kg8.A("SearchRecommendAlbum", "getMediaItemOrderByIds, itemList is empty!");
            } else {
                for (int i = 0; i < arrayList.size(); i++) {
                    pbb pbb = (pbb) arrayList.get(i);
                    if (ikj.F.containsKey(Long.valueOf(pbb.e))) {
                        pbb.f8417a = (qlc) ikj.F.get(Long.valueOf(pbb.e));
                        arrayList2.add(pbb);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final void d(b bVar) {
        this.f15369a.obtainMessage(3, bVar).sendToTarget();
    }
}
