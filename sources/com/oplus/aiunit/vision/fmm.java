package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r0m;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TrackDeleteExceptionHelper.java */
/* loaded from: classes10.dex */
public final class fmm {
    public static void a(ArrayList arrayList) {
        if (arrayList.size() > 0) {
            ew4.c(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new r0m.b(arrayList) { // from class: com.oplus.aiunit.vision.dmm

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ List f3336a;
                public final /* synthetic */ boolean b = false;
                public final /* synthetic */ String c = "2006010002";
                public final /* synthetic */ boolean d = false;

                {
                    this.f3336a = r2;
                }

                @Override // com.oplus.aiunit.vision.r0m.b
                public final Object a(r0m.c cVar) {
                    String str = this.c;
                    List list = this.f3336a;
                    int size = list.size();
                    String valueOf = String.valueOf(size);
                    String valueOf2 = String.valueOf(this.b);
                    for (int i = 0; i < size; i++) {
                        SingleTrack b = kom.b.b(str, "2006010", new DcsSingleTrackTemplate(), false, null);
                        b.putProperty("total_count", valueOf);
                        b.putProperty("current", String.valueOf(i));
                        b.putProperty(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, list.get(i));
                        if (this.d) {
                            b.putProperty("is_sdcard", valueOf2);
                        }
                        b.save();
                    }
                    return null;
                }
            }, null);
        }
    }
}
