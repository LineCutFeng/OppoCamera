package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.aiunit.vision.te6;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import com.oplus.gallery.videoeditorpage.memories.business.time.a;
import java.util.ArrayList;

/* compiled from: EditorTimeSetState.java */
/* loaded from: classes11.dex */
public final class au6 extends ae6 implements te6.c {
    public final long n;
    public long o;
    public final xtc p;
    public boolean q = false;

    public au6(Context context, ControlBarView controlBarView) {
        super("TimeSet", context, controlBarView, 1);
        this.n = 0;
        this.o = 0;
        this.p = null;
        long Y0 = (((mu8) this.c).Y0() / 1000) * 1000;
        this.n = Y0;
        this.o = Y0;
        this.p = muc.p.f();
        StringBuilder sb = new StringBuilder("EditorTimeSetState videoCount = ");
        sb.append(((mu8) this.c).G0());
        sb.append(", mMaxTotalTime = ");
        sb.append((((mu8) this.c).t0() / 1000) * 1000);
        kg8.e("EditorTimeSetState", lp6.b(sb, ", mBaseTotalTime = ", Y0), null);
    }

    @Override // com.oplus.aiunit.vision.te6.c
    public final void a(View view, int i, Object obj) {
        kg8.e("EditorTimeSetState", "onIconClick pos = " + i + ", item = " + obj, null);
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void b() {
        super.b();
        StringBuilder sb = new StringBuilder("cancel mCurrentTotalTime = ");
        sb.append(this.o);
        sb.append(", mBaseTotalTime = ");
        sb.append(this.n);
        sb.append(", mDurationChanged = ");
        mz4.c(sb, this.q, "EditorTimeSetState");
        if (this.q) {
            Context context = this.f1891a;
            if (context instanceof MemoriesActivity) {
                ((MemoriesActivity) context).s0(false);
                this.q = false;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void e(View view) {
        MediaInfo e;
        if (!(view == null || view.getTag() == null)) {
            long longValue = ((Long) view.getTag()).longValue();
            StringBuilder a2 = gq.a("click nextTime = ", longValue, ", mCurrentTotalTime = ");
            a2.append(this.o);
            a2.append(", mBaseTotalTime = ");
            long j = this.n;
            x63.b(a2, j, "EditorTimeSetState", null);
            if (!(longValue == j && longValue == this.o)) {
                this.q = true;
                mu8 mu8 = (mu8) this.c;
                mu8.k(longValue);
                ArrayList<String> U0 = mu8.U0();
                if (U0 == null || U0.isEmpty()) {
                    db1.a("click curVideoList is null or empty. nextTime = ", longValue, "EditorTimeSetState", null);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                xtc xtc = this.p;
                if (xtc != null) {
                    ArrayList<MediaInfo> arrayList2 = xtc.m;
                    if (!arrayList2.isEmpty()) {
                        kg8.e("EditorTimeSetState", "click curList.size = " + U0.size() + ", allList.size = " + arrayList2.size(), null);
                        for (MediaInfo mediaInfo : arrayList2) {
                            if (U0.contains(mediaInfo.mUri)) {
                                mediaInfo.mInVideo = true;
                                arrayList.add(mediaInfo);
                            } else {
                                mediaInfo.mInVideo = false;
                                mediaInfo.mIsCover = false;
                            }
                        }
                    }
                }
                MediaInfo mediaInfo2 = mu8.f7335a.c.i;
                kg8.e("EditorTimeSetState", "click oldCover = " + mediaInfo2 + ", curVideoList = " + U0, null);
                if (mediaInfo2 != null && !U0.contains(mediaInfo2.mUri) && !arrayList.isEmpty() && (e = xtc.e(arrayList)) != null) {
                    kg8.e("EditorTimeSetState", "click newCover = " + e, null);
                    mu8.c(e);
                    if (xtc != null) {
                        xtc.l = e;
                    }
                }
                mu8.reset();
            }
            this.o = longValue;
        }
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final te6 g() {
        a aVar = new a(this.f1891a, this.b, this);
        aVar.h = this;
        return aVar;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void h() {
        StringBuilder sb = new StringBuilder("done mCurrentTotalTime = ");
        sb.append(this.o);
        sb.append(", mBaseTotalTime = ");
        x63.b(sb, this.n, "EditorTimeSetState", null);
        CpuFrequencyManager.Action action = muc.k;
        xtc xtc = this.p;
        muc.p = xtc.f();
        ArrayList d = muc.d();
        kg8.e("EditorTimeSetState", "done mCurMemInfo = " + xtc + ", curList.size = " + d.size() + ", curList = " + d, null);
        this.q = false;
    }

    @Override // com.oplus.aiunit.vision.ae6
    public final void q() {
        kg8.e("EditorTimeSetState", "onBackPressed mCurrentTotalTime = " + this.o + ", mBaseTotalTime = " + this.n, null);
        b();
        super.q();
    }
}
