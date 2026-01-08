package com.heytap.synergy.api.router;

import android.util.Log;
import com.heytap.synergy.api.FileInfo;
import com.heytap.synergy.api.FilePosition;
import com.heytap.synergy.api.ISynergyFileTransferCallback;
import com.heytap.synergy.sdk.bean.DisplayState;
import com.oplus.aiunit.vision.aol;
import com.oplus.aiunit.vision.dol;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class SynergyFileTransferCallbackRouter extends ISynergyFileTransferCallback.Stub {
    public static final String TAG = "SynergyFileTransferCallbackRouter";
    private dol mCallback;

    @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
    public void onDisplayStateChange(int i) {
        Log.d("SynergyFileTransferCallbackRouter", "onDisplayStateChange");
        dol dol = this.mCallback;
        if (dol != null) {
            dol.onDisplayStateChange(DisplayState.fromInt(i));
        } else {
            Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        }
    }

    @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
    public void onFileOpen(FileInfo fileInfo) {
        Log.d("SynergyFileTransferCallbackRouter", "onFileOpen");
        dol dol = this.mCallback;
        if (dol != null) {
            dol.onFileOpen(fileInfo.toSynergyFileInfo());
        } else {
            Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        }
    }

    @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
    public void onFileOpenFail(FileInfo fileInfo) {
        Log.d("SynergyFileTransferCallbackRouter", "onFileOpenFail");
        dol dol = this.mCallback;
        if (dol != null) {
            dol.onFileOpenFail(fileInfo.toSynergyFileInfo());
        } else {
            Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        }
    }

    @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
    public boolean onFileOpenSaved(String str, String str2) {
        Log.d("SynergyFileTransferCallbackRouter", "onSendFileComplete");
        dol dol = this.mCallback;
        if (dol != null) {
            return dol.onFileOpenSaved(str, str2);
        }
        Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        return false;
    }

    @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
    public void onFileOpenSuccess(FileInfo fileInfo) {
        Log.d("SynergyFileTransferCallbackRouter", "onFileOpenSuccess");
        dol dol = this.mCallback;
        if (dol != null) {
            dol.onFileOpenSuccess(fileInfo.toSynergyFileInfo());
        } else {
            Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        }
    }

    @Override // com.heytap.synergy.api.ISynergyFileTransferCallback
    public List<FileInfo> onGetFileInfo(FilePosition filePosition) {
        Log.d("SynergyFileTransferCallbackRouter", "onGetFileInfo");
        if (this.mCallback != null) {
            ArrayList arrayList = new ArrayList();
            List<aol> onGetFileInfo = this.mCallback.onGetFileInfo(filePosition.toSynergyFilePosition());
            Log.d("SynergyFileTransferCallbackRouter", "onGetFileInfo synergyFileInfoList:" + onGetFileInfo);
            if (onGetFileInfo == null || onGetFileInfo.size() <= 0) {
                return null;
            }
            Log.d("SynergyFileTransferCallbackRouter", "onGetFileInfo synergyFileInfoList:" + onGetFileInfo.size());
            for (aol aol : onGetFileInfo) {
                arrayList.add(FileInfo.fromSynergyFileInfo(aol));
            }
            return arrayList;
        }
        Log.e("SynergyFileTransferCallbackRouter", "mCallback is null");
        return null;
    }

    public void setAppCallback(dol dol) {
        Log.d("SynergyFileTransferCallbackRouter", "setAppCallback " + dol);
        this.mCallback = dol;
    }
}
