package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.download.core.DownloadInfo;
import com.oplus.aiunit.download.core.DownloadListener;
import com.oplus.aiunit.vision.fm6;
import com.oplus.gallery.photoeditor.base.download.CancelStage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseModelUpdater.kt */
/* loaded from: classes10.dex */
public abstract class ds1 implements DownloadListener {

    /* renamed from: a  reason: collision with root package name */
    public Context f3394a;
    public boolean b;
    public Function1<? super CancelStage, Unit> c;
    public Function1<? super Integer, Unit> d;
    public o3d e;
    public boolean f;

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onCancel() {
        kg8.e("AutoMosaicModelUpdater", "[onCancel],download is calling cancel", null);
        this.f = false;
        o3d o3d = this.e;
        if (o3d != null) {
            fm6.this.M0(-1);
        }
        Function1<? super CancelStage, Unit> function1 = this.c;
        if (function1 != null) {
            function1.invoke(CancelStage.DOWNLOADING);
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onFail(int i) {
        Function1<? super CancelStage, Unit> function1;
        sum.a("[onFail],code is ", i, "AutoMosaicModelUpdater", null);
        Context context = this.f3394a;
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new cg1(context, null), 2, null);
        }
        this.f = false;
        if (i == 110) {
            o3d o3d = this.e;
            if (o3d != null) {
                ((fm6.a) o3d).e(0);
            }
        } else if (i == 116) {
            Function1<? super Integer, Unit> function12 = this.d;
            if (function12 != null) {
                function12.invoke(1);
            }
        } else if (i == 123) {
            o3d o3d2 = this.e;
            if (o3d2 != null) {
                ((fm6.a) o3d2).c(0);
            }
        } else if (i == 119 || i == 120) {
            o3d o3d3 = this.e;
            if (o3d3 != null) {
                fm6.this.M0(-1);
            }
            Function1<? super CancelStage, Unit> function13 = this.c;
            if (function13 != null) {
                function13.invoke(CancelStage.NOT_DOWNLOAD);
            }
        } else {
            o3d o3d4 = this.e;
            if (o3d4 != null) {
                ((fm6.a) o3d4).e(i);
            }
        }
        if (!this.b) {
            return;
        }
        if ((i == 119 || i == 120) && (function1 = this.c) != null) {
            function1.invoke(CancelStage.UPDATING);
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onInstall() {
        kg8.e("AutoMosaicModelUpdater", "[onInstall]", null);
        o3d o3d = this.e;
        if (o3d != null) {
            ((fm6.a) o3d).b(0);
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onPrepare(long j, long j2) {
        db1.a("[onPrepare],download is calling, fullSize", j, "AutoMosaicModelUpdater", null);
        this.f = true;
        o3d o3d = this.e;
        if (o3d != null) {
            ((fm6.a) o3d).d(0, 1);
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onProgress(long j, long j2, long j3) {
        o3d o3d = this.e;
        if (o3d != null) {
            ((fm6.a) o3d).d(j2, j);
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onQuery(DownloadInfo downloadInfo) {
        DownloadListener.DefaultImpls.onQuery(this, downloadInfo);
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onStart(long j, long j2) {
        kg8.e("AutoMosaicModelUpdater", "[onStart],download is calling start", null);
        this.f = true;
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onSuccess(long j, long j2, boolean z) {
        StringBuilder a2 = gq.a("[onSuccess] fullSize:", j, ", downloadSize:");
        a2.append(j2);
        a2.append(", fromBreakpoint:");
        a2.append(z);
        kg8.e("AutoMosaicModelUpdater", a2.toString(), null);
        this.f = false;
        Context context = this.f3394a;
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new cg1(context, null), 2, null);
        }
        o3d o3d = this.e;
        if (o3d != null) {
            ((fm6.a) o3d).a();
        }
        Function1<? super Integer, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(0);
        }
    }
}
