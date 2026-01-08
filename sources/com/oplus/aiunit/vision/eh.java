package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.download.core.DownloadInfo;
import com.oplus.aiunit.download.core.DownloadListener;
import com.oplus.gallery.framework.abilities.download.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIUnitDownloadAbility.kt */
/* loaded from: classes9.dex */
public final class eh implements DownloadListener {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3680a;
    public final /* synthetic */ jh b;
    public final /* synthetic */ dh c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ boolean e;

    /* compiled from: AIUnitDownloadAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kim.c(R$string.verify_captcha_text_load_fail);
        }
    }

    public eh(jh jhVar, dh dhVar, Context context, boolean z) {
        this.b = jhVar;
        this.c = dhVar;
        this.d = context;
        this.e = z;
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onCancel() {
        this.b.onCancel();
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onFail(int i) {
        dh dhVar = this.c;
        yla yla = dhVar.d;
        if (yla != null) {
            yla.U6(this.d, "is_aiunit_config_available");
        }
        boolean q1 = dhVar.q1();
        kg8.o("AIUnitDownloadAbility", "[onFail] errorCode:" + i + ", isConfigAvailable:" + q1, null);
        if (!this.f3680a && !q1 && i != 119) {
            fw4.b(y41.f12395a, a.INSTANCE);
        }
        jh jhVar = this.b;
        if (!q1) {
            jhVar.onFail(i);
        } else if (i == 116) {
            jhVar.a();
        } else if (i != 119 && i != 120) {
            jhVar.onFail(i);
        } else if (this.e) {
            jhVar.a();
        } else {
            jhVar.onFail(i);
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onInstall() {
        this.b.onInstall();
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onPrepare(long j, long j2) {
        this.b.onPrepare(j, j2);
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onProgress(long j, long j2, long j3) {
        this.b.onProgress(j, j2, j3);
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onQuery(DownloadInfo downloadInfo) {
        DownloadListener.DefaultImpls.onQuery(this, downloadInfo);
        kg8.b("AIUnitDownloadAbility", 3, "[onQuery] " + downloadInfo);
        boolean z = false;
        if (downloadInfo != null && downloadInfo.getState() == 4) {
            z = true;
        }
        if (z) {
            onProgress(downloadInfo.getFullSize(), downloadInfo.getOffsetSize(), 0);
        }
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onStart(long j, long j2) {
        this.f3680a = true;
        this.b.onStart(j, j2);
    }

    @Override // com.oplus.aiunit.download.core.DownloadListener
    public final void onSuccess(long j, long j2, boolean z) {
        this.b.onSuccess(j, j2, z);
    }
}
