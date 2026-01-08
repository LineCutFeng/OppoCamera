package com.oplus.tbl.exoplayer2.offline;

import android.os.Handler;
import android.os.Message;
import com.oplus.tbl.exoplayer2.offline.DownloadHelper;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class a implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadHelper.MediaPreparer f16146a;

    public /* synthetic */ a(DownloadHelper.MediaPreparer mediaPreparer) {
        this.f16146a = mediaPreparer;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return this.f16146a.handleDownloadHelperCallbackMessage(message);
    }
}
