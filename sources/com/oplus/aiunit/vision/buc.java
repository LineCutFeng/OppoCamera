package com.oplus.aiunit.vision;

import android.os.Handler;
import android.text.TextUtils;
import com.oplus.aiunit.vision.rc5;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class buc implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ muc f2527a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ buc(muc muc, boolean z) {
        this.f2527a = muc;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        muc muc = this.f2527a;
        muc.getClass();
        try {
            boolean isEmpty = TextUtils.isEmpty(muc.g);
            Handler handler = muc.c;
            if (!isEmpty) {
                tt7 tt7 = new tt7(muc.f, muc.g);
                kg8.d("MemoriesManager", "onCanceExportVideo, delete file.");
                rc5.a aVar = new rc5.a();
                aVar.f9367a = tt7;
                aVar.c = muc.h;
                aVar.b = Boolean.FALSE;
                if (!ut7.j().d(muc.b.getApplicationContext(), new rc5(aVar))) {
                    kg8.I("MemoriesManager", "onCanceExportVideo, delete file failed. mediaFile = " + tt7);
                }
                if (this.b) {
                    handler.post(new m31(1));
                }
            }
            handler.post(new tri(muc, 10));
            muc.f = null;
            muc.g = null;
        } catch (Exception e) {
            kg8.K("MemoriesManager", "onCanceExportVideo, Exception:", e);
        }
    }
}
