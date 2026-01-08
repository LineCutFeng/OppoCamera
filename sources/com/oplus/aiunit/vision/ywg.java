package com.oplus.aiunit.vision;

import android.os.Handler;
import android.text.TextUtils;
import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ywg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12750a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ywg(int i, Object obj, Object obj2, Object obj3) {
        this.f12750a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12750a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                zwg.a((vvg) obj3, (t7l) obj2, (vvg.c) obj);
                return;
            default:
                muc muc = (muc) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                Handler handler = muc.c;
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    muc.o = lvc.f(muc.q, muc.b);
                    if (!TextUtils.isEmpty(str)) {
                        muc.o.h = str;
                    }
                    xtc xtc = muc.o;
                    xtc.i = str2;
                    muc.p = xtc.f();
                    muc.d();
                    ArrayList<MediaInfo> arrayList = muc.l;
                    if (!arrayList.isEmpty()) {
                        handler.sendEmptyMessage(3);
                        kg8.e("MemoriesManager", "initMemoriesSetData getMemoriesInfo cost time = " + (System.currentTimeMillis() - currentTimeMillis), null);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        muc.d();
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        Collections.sort(arrayList2, muc.n);
                        Iterator it = arrayList2.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            MediaInfo mediaInfo = (MediaInfo) it.next();
                            if (i2 < 5) {
                                muc.i(mediaInfo);
                                i2++;
                            } else {
                                muc.j(mediaInfo, null);
                            }
                        }
                        kg8.e("MemoriesManager", "initMemoriesSetData.loadThumbnail cost time = " + (System.currentTimeMillis() - currentTimeMillis2), null);
                        return;
                    }
                } catch (Exception e) {
                    kg8.o("MemoriesManager", "initMemoriesSetData error = ", e);
                }
                kg8.K("MemoriesManager", "initMemoriesSetData failed MSG_EXIT", null);
                handler.sendEmptyMessage(100);
                return;
        }
    }
}
