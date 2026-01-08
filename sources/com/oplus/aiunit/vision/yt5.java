package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.rn;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownloadTask.kt */
/* loaded from: classes9.dex */
public final class yt5 {

    /* renamed from: a  reason: collision with root package name */
    public final int f12707a;
    public IDownloadAbility.Priority b;
    public long c;
    public final rn d;

    public yt5(int i, IDownloadAbility.Priority priority, long j, rn rnVar) {
        Intrinsics.checkNotNullParameter(priority, IMediaFormat.KEY_PRIORITY);
        Intrinsics.checkNotNullParameter(rnVar, "template");
        this.f12707a = i;
        this.b = priority;
        this.c = j;
        this.d = rnVar;
    }

    public final void a(rn rnVar, IDownloadAbility.Priority priority, Long l) {
        Intrinsics.checkNotNullParameter(rnVar, "newLoadingTemplate");
        if (priority != null && priority.getLevel() > this.b.getLevel()) {
            this.b = priority;
        }
        if (l != null) {
            long longValue = l.longValue();
            if (this.b == IDownloadAbility.Priority.FOREGROUND_MAX) {
                this.c = longValue;
            }
        }
        rnVar.getClass();
        rn rnVar2 = this.d;
        Intrinsics.checkNotNullParameter(rnVar2, "template");
        Iterator<rn.a> it = rnVar.b.iterator();
        while (it.hasNext()) {
            rn.a next = it.next();
            Intrinsics.checkNotNull(next);
            rnVar2.getClass();
            Intrinsics.checkNotNullParameter(next, "loadingListener");
            rnVar2.b.add(next);
        }
    }

    public final String toString() {
        return "DownloadTask[id=" + this.f12707a + ", priority=" + this.b.getLevel() + ", createTime=" + this.c + ", template=" + this.d + ']';
    }
}
