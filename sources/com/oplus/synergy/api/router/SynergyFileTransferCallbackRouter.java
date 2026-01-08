package com.oplus.synergy.api.router;

import android.util.Log;
import com.oplus.synergy.api.FileInfo;
import com.oplus.synergy.api.FilePosition;
import com.oplus.synergy.api.ISynergyFileTransferCallback;
import com.oplus.synergy.sdk.bean.DisplayState;
import com.oplus.synergy.sdk.bean.SynergyFileInfo;
import com.oplus.synergy.sdk.listener.SynergyFileTransferCallback;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class SynergyFileTransferCallbackRouter extends ISynergyFileTransferCallback.Stub {
    public static final String TAG = "SynergyFileTransferCallbackRouter";
    private SynergyFileTransferCallback mCallback;

    @Override // com.oplus.synergy.api.ISynergyFileTransferCallback
    public void onDisplayStateChange(int i) {
        Log.d("SynergyFileTransferCallbackRouter", "onDisplayStateChange");
        SynergyFileTransferCallback synergyFileTransferCallback = this.mCallback;
        if (synergyFileTransferCallback != null) {
            synergyFileTransferCallback.onDisplayStateChange(DisplayState.fromInt(i));
        } else {
            Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        }
    }

    @Override // com.oplus.synergy.api.ISynergyFileTransferCallback
    public void onFileOpen(FileInfo fileInfo) {
        Log.d("SynergyFileTransferCallbackRouter", "onFileOpen");
        SynergyFileTransferCallback synergyFileTransferCallback = this.mCallback;
        if (synergyFileTransferCallback != null) {
            synergyFileTransferCallback.onFileOpen(fileInfo.toSynergyFileInfo());
        } else {
            Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        }
    }

    @Override // com.oplus.synergy.api.ISynergyFileTransferCallback
    public void onFileOpenFail(FileInfo fileInfo) {
        Log.d("SynergyFileTransferCallbackRouter", "onFileOpenFail");
        SynergyFileTransferCallback synergyFileTransferCallback = this.mCallback;
        if (synergyFileTransferCallback != null) {
            synergyFileTransferCallback.onFileOpenFail(fileInfo.toSynergyFileInfo());
        } else {
            Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        }
    }

    @Override // com.oplus.synergy.api.ISynergyFileTransferCallback
    public boolean onFileOpenSaved(String str, String str2) {
        Log.d("SynergyFileTransferCallbackRouter", "onSendFileComplete");
        SynergyFileTransferCallback synergyFileTransferCallback = this.mCallback;
        if (synergyFileTransferCallback != null) {
            return synergyFileTransferCallback.onFileOpenSaved(str, str2);
        }
        Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        return false;
    }

    @Override // com.oplus.synergy.api.ISynergyFileTransferCallback
    public void onFileOpenSuccess(FileInfo fileInfo) {
        Log.d("SynergyFileTransferCallbackRouter", "onFileOpenSuccess");
        SynergyFileTransferCallback synergyFileTransferCallback = this.mCallback;
        if (synergyFileTransferCallback != null) {
            synergyFileTransferCallback.onFileOpenSuccess(fileInfo.toSynergyFileInfo());
        } else {
            Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        }
    }

    @Override // com.oplus.synergy.api.ISynergyFileTransferCallback
    public List<FileInfo> onGetFileInfo(FilePosition filePosition) {
        Log.d("SynergyFileTransferCallbackRouter", "onGetFileInfo");
        if (this.mCallback != null) {
            ArrayList arrayList = new ArrayList();
            List<SynergyFileInfo> onGetFileInfo = this.mCallback.onGetFileInfo(filePosition.toSynergyFilePosition());
            Log.d("SynergyFileTransferCallbackRouter", "onGetFileInfo synergyFileInfoList:" + onGetFileInfo);
            if (onGetFileInfo == null || onGetFileInfo.size() <= 0) {
                return null;
            }
            Log.d("SynergyFileTransferCallbackRouter", "onGetFileInfo synergyFileInfoList:" + onGetFileInfo.size());
            for (SynergyFileInfo synergyFileInfo : onGetFileInfo) {
                arrayList.add(FileInfo.fromSynergyFileInfo(synergyFileInfo));
            }
            return arrayList;
        }
        Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        return null;
    }

    public void setAppCallback(SynergyFileTransferCallback synergyFileTransferCallback) {
        Log.d("SynergyFileTransferCallbackRouter", "setAppCallback " + synergyFileTransferCallback);
        this.mCallback = synergyFileTransferCallback;
    }
}
