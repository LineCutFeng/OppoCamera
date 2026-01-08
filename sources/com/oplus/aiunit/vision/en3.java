package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.heytap.cloudkit.libcommon.config.CloudLogLevel;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.cloudkit.libsync.push.CloudPushMessage;
import com.oplus.aiunit.vision.gn3;
import com.oplus.log.Logger;
import com.oplus.log.uploader.UploadManager;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;

/* compiled from: CloudNearLog.java */
/* loaded from: classes6.dex */
public final class en3 implements UploadManager.UploadCheckerListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ gn3 f3764a = gn3.a.f4663a;

    @Override // com.oplus.log.uploader.UploadManager.UploadCheckerListener
    public final void onDontNeedUpload(String str) {
        Log.w("CloudNearLog", "checkUpload onDontNeedUpload msg:" + str);
    }

    @Override // com.oplus.log.uploader.UploadManager.UploadCheckerListener
    public final void onNeedUpload(UserTraceConfigDto userTraceConfigDto) {
        Log.i("CloudNearLog", "checkUpload onNeedUpload");
        gn3 gn3 = this.f3764a;
        gn3.getClass();
        Log.d("CloudNearLog", "upload");
        if (gn3.f4662a == null) {
            Log.e("CloudNearLog", "upload logService or LogMessageBean is null please init");
        } else if (userTraceConfigDto == null) {
            Log.e("CloudNearLog", "upload userTraceConfigDto is null");
        } else {
            rnk rnk = gn3.c;
            if (rnk != null) {
                Context context = (Context) rnk.b;
                CloudLogLevel cloudLogLevel = el3.f3734a;
                long currentTimeMillis = System.currentTimeMillis();
                StringBuilder sb = new StringBuilder(" cloudKitVersionName:");
                sb.append(CloudDeviceInfoUtil.getCloudKitVersionName());
                String integrationAppVersionCode = CloudDeviceInfoUtil.getIntegrationAppVersionCode(context);
                sb.append(" appVersionCode:");
                sb.append(integrationAppVersionCode);
                String osRomVersion = CloudDeviceInfoUtil.getOsRomVersion();
                sb.append(" osRomVersion:");
                sb.append(osRomVersion);
                String osOtaVersion = CloudDeviceInfoUtil.getOsOtaVersion();
                sb.append(" osOtaVersion:");
                sb.append(osOtaVersion);
                String deviceName = CloudDeviceInfoUtil.getDeviceName();
                sb.append(" deviceName:");
                sb.append(deviceName);
                String deviceModel = CloudDeviceInfoUtil.getDeviceModel();
                sb.append(" deviceModel:");
                sb.append(deviceModel);
                String deviceRegionMark = CloudDeviceInfoUtil.getDeviceRegionMark(context);
                sb.append(" regionMark:");
                sb.append(deviceRegionMark);
                String deviceBrand = CloudDeviceInfoUtil.getDeviceBrand();
                sb.append(" deviceBrand:");
                sb.append(deviceBrand);
                el3.d("CloudKitLogUtil", sb.toString());
                el3.d("CloudKitLogUtil", "printVersionInfo end cost:" + (System.currentTimeMillis() - currentTimeMillis));
            }
            Logger logger = gn3.f4662a;
            boolean z = true;
            if (logger != null) {
                logger.flush(true);
            }
            gn3.f4662a.setUploaderListener(new dn3());
            if (userTraceConfigDto.getForce() != 1) {
                z = false;
            }
            long beginTime = userTraceConfigDto.getBeginTime();
            gn3.f4662a.upload(CloudPushMessage.VALUE_MESSAGE_CHANNEL, String.valueOf(userTraceConfigDto.getTraceId()), beginTime, userTraceConfigDto.getEndTime(), z, "");
            Log.i("CloudNearLog", "upload log businessType:cloudkit  userTraceConfigDto.getTraceId()=" + userTraceConfigDto.getTraceId() + " beginTime=" + beginTime + " useWifi=" + z);
        }
    }
}
