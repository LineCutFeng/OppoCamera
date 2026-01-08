package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import com.heytap.cloud.sdk.AgentService;
import com.heytap.cloud.sdk.account.Account;
import com.heytap.cloud.sdk.stream.BaseStreamAgentService;
import com.heytap.cloud.sdk.stream.StreamSyncFileParams;
import java.util.ArrayList;

/* compiled from: StreamWorkHandler.java */
/* loaded from: classes6.dex */
public final class vdl extends AgentService.b {
    public vdl(BaseStreamAgentService baseStreamAgentService, Looper looper) {
        super(baseStreamAgentService, looper);
    }

    @Override // com.heytap.cloud.sdk.AgentService.b
    /* renamed from: b */
    public final void a(Message message, AgentService agentService) {
        super.a(message, agentService);
        bw4.f(2, "GalleryWorkHandler", "StreamWorkHandler MessengerHandler handleMessage " + message.what + ", msg.arg1:" + message.arg1);
        BaseStreamAgentService baseStreamAgentService = (BaseStreamAgentService) agentService;
        Bundle data = message.getData();
        data.setClassLoader(vdl.class.getClassLoader());
        Parcelable parcelable = data.getParcelable("ht_account");
        String string = data.getString("method_key");
        bw4.f(2, "GalleryWorkHandler", "KEY_METHOD_TIME_STAMP1 = " + string);
        if (parcelable != null) {
            Account account = (Account) parcelable;
        }
        Bundle bundle = new Bundle();
        switch (message.what) {
            case 51:
                bundle.clear();
                bw4.f(3, "GalleryWorkHandler", "getBatchUploadFiles start.");
                bundle = new Bundle();
                data.getLong("max_size");
                data.getInt("max_number");
                baseStreamAgentService.J();
                bundle.putBoolean("handle_msg_result", true);
                bw4.f(3, "GalleryWorkHandler", "getBatchUploadFiles end. resultBundle = " + bundle.toString());
                break;
            case 52:
                bundle.clear();
                bw4.f(3, "GalleryWorkHandler", "onUploadProgress start.");
                bundle = new Bundle();
                data.getDouble("sync_progress");
                baseStreamAgentService.S((StreamSyncFileParams) data.getParcelable("sync_file_params"));
                bundle.putBoolean("handle_msg_result", true);
                bw4.f(3, "GalleryWorkHandler", "onUploadProgress end. resultBundle = " + bundle.toString());
                break;
            case 53:
                bundle.clear();
                bw4.f(3, "GalleryWorkHandler", "onUploadResult start.");
                bundle = new Bundle();
                bundle.putBoolean("handle_msg_result", baseStreamAgentService.T((StreamSyncFileParams) data.getParcelable("sync_file_params")));
                bw4.f(3, "GalleryWorkHandler", "onUploadResult end. resultBundle = " + bundle.toString());
                break;
            case 54:
                bundle.clear();
                bw4.f(3, "GalleryWorkHandler", "onBatchUploadResults start.");
                bundle = new Bundle();
                bundle.putBoolean("handle_msg_result", baseStreamAgentService.N(data.getParcelableArrayList("sync_file_params")));
                bw4.f(3, "GalleryWorkHandler", "onBatchUploadResults end.");
                break;
            case 55:
                bundle.clear();
                bw4.f(3, "GalleryWorkHandler", "getBatchDownloadFiles start.");
                bundle = new Bundle();
                data.getLong("max_size");
                data.getInt("max_number");
                baseStreamAgentService.I();
                bundle.putBoolean("handle_msg_result", true);
                bw4.f(3, "GalleryWorkHandler", "getBatchDownloadFiles end. resultBundle = " + bundle.toString());
                break;
            case 56:
                bundle.clear();
                bw4.f(3, "GalleryWorkHandler", "onDownloadProgress start.");
                bundle = new Bundle();
                data.getDouble("sync_progress");
                baseStreamAgentService.O((StreamSyncFileParams) data.getParcelable("sync_file_params"));
                bundle.putBoolean("handle_msg_result", true);
                bw4.f(3, "GalleryWorkHandler", "onDownloadProgress end. resultBundle = " + bundle.toString());
                break;
            case 57:
                bundle.clear();
                bw4.f(3, "GalleryWorkHandler", "onDownloadResult start.");
                bundle = new Bundle();
                bundle.putBoolean("handle_msg_result", baseStreamAgentService.P((StreamSyncFileParams) data.getParcelable("sync_file_params")));
                bw4.f(3, "GalleryWorkHandler", "onDownloadResult end. resultBundle = " + bundle.toString());
                break;
            case 58:
                bundle.clear();
                bw4.f(3, "GalleryWorkHandler", "onBatchDownloadResults start.");
                bundle = new Bundle();
                bundle.putBoolean("handle_msg_result", baseStreamAgentService.M(data.getParcelableArrayList("sync_file_params")));
                bw4.f(3, "GalleryWorkHandler", "onBatchDownloadResults end.");
                break;
            case 59:
                bw4.f(3, "GalleryWorkHandler", "updateSyncState start.");
                data.getBoolean("upload_state");
                data.getBoolean("download_state");
                data.getInt("sync_result");
                baseStreamAgentService.U();
                bw4.f(3, "GalleryWorkHandler", "updateSyncState end. ");
                break;
            case 60:
                bw4.f(3, "GalleryWorkHandler", "onForegroundDownloadProgress start.");
                Bundle bundle2 = new Bundle();
                data.getDouble("sync_progress");
                baseStreamAgentService.Q((StreamSyncFileParams) data.getParcelable("sync_file_params"));
                bundle2.putBoolean("handle_msg_result", true);
                bw4.f(3, "GalleryWorkHandler", "onForegroundDownloadProgress end. resultBundle = " + bundle2.toString());
                break;
            case 61:
                bw4.f(3, "GalleryWorkHandler", "onForegroundDownloadResult start.");
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("handle_msg_result", baseStreamAgentService.R((StreamSyncFileParams) data.getParcelable("sync_file_params")));
                bw4.f(3, "GalleryWorkHandler", "onForegroundDownloadResult end. resultBundle = " + bundle3.toString());
                break;
            case 62:
                bundle.clear();
                bw4.f(3, "GalleryWorkHandler", "getShareImageFiles start.");
                new Bundle();
                baseStreamAgentService.K(data.getStringArrayList("select_image_ids"));
                bundle = new Bundle();
                bundle.putBoolean("handle_msg_result", true);
                bw4.f(3, "GalleryWorkHandler", "getShareImageFiles end. resultBundle = " + bundle.toString());
                break;
            case 63:
                bundle.clear();
                bw4.f(3, "GalleryWorkHandler", "notifyShareFiles start.");
                bundle = new Bundle();
                ArrayList<StreamSyncFileParams> L = baseStreamAgentService.L(data.getParcelableArrayList("sync_file_params"));
                bundle.putBoolean("handle_msg_result", true);
                if (L != null) {
                    bundle.putParcelableArrayList("sync_file_params", L);
                }
                bw4.f(3, "GalleryWorkHandler", "notifyShareFiles end.");
                break;
        }
        if (message.what >= 51 && message.arg1 >= 1) {
            bw4.f(2, "GalleryWorkHandler", "KEY_METHOD_TIME_STAMP2 = " + string);
            bundle.putString("method_key", string);
            agentService.H(message.replyTo, message.what, bundle, message.arg1);
        }
    }
}
