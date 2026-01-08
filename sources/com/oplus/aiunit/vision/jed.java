package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.memories.resource.manager.a;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import java.util.concurrent.Callable;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class jed implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f5866a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dt5 c;
    public final /* synthetic */ String d;

    public /* synthetic */ jed(int i, dt5 dt5, a aVar, String str) {
        this.f5866a = aVar;
        this.b = i;
        this.c = dt5;
        this.d = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        nq1 nq1 = this.f5866a.c;
        MusicItem m = ((led) nq1).m(this.b);
        dt5 dt5 = this.c;
        if (m == null) {
            if (dt5 != null) {
                dt5.onError(TsExtractor.TS_STREAM_TYPE_E_AC3);
            }
            return Boolean.FALSE;
        }
        m.setSourcePath(this.d);
        m.updateDownloadState(2);
        if (nq1.l(m) < 0) {
            kg8.o("Memories.MusicSourceManager", "updateDownloadZipState: downloadNormal update data failed!", null);
            if (dt5 != null) {
                dt5.onError(258);
            }
            return Boolean.FALSE;
        }
        kg8.e("Memories.MusicSourceManager", "updateDownloadZipState success! entity = " + m, null);
        return Boolean.TRUE;
    }
}
