package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.log.Logger;
import com.oplus.log.uploader.UploadManager;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;

/* compiled from: HLogManager.java */
/* loaded from: classes11.dex */
public final class sm9 implements UploadManager.UploadCheckerListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ tm9 f9991a;

    public sm9(tm9 tm9) {
        this.f9991a = tm9;
    }

    @Override // com.oplus.log.uploader.UploadManager.UploadCheckerListener
    public final void onDontNeedUpload(String str) {
        tmm.f10424a.a("HLog", lda.b("onDontNeedUpload. reason:", str), null, new Object[0]);
    }

    @Override // com.oplus.log.uploader.UploadManager.UploadCheckerListener
    public final void onNeedUpload(UserTraceConfigDto userTraceConfigDto) {
        boolean z;
        if (userTraceConfigDto != null) {
            tm9 tm9 = this.f9991a;
            if (TextUtils.equals(tm9.d, userTraceConfigDto.getTracePkg())) {
                tmm.f10424a.a("HLog", "onNeedUpload tracePkg:" + userTraceConfigDto.getTracePkg() + " traceId:" + userTraceConfigDto.getTraceId(), null, new Object[0]);
                Logger logger = tm9.f10417a;
                if (logger != null) {
                    String valueOf = String.valueOf(userTraceConfigDto.getTraceId());
                    long beginTime = userTraceConfigDto.getBeginTime();
                    long endTime = userTraceConfigDto.getEndTime();
                    if (userTraceConfigDto.getForce() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    logger.upload("log_record", valueOf, beginTime, endTime, z, "");
                    return;
                }
                return;
            }
        }
        tmm.f10424a.a("HLog", "onNeedUpload check packageName exception", null, new Object[0]);
    }
}
