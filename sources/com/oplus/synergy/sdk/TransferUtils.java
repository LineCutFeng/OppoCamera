package com.oplus.synergy.sdk;

import com.heytap.synergy.api.FileInfo;
import com.oplus.aiunit.vision.aol;
import com.oplus.aiunit.vision.col;
import com.oplus.synergy.api.Response;
import com.oplus.synergy.sdk.bean.DisplayState;
import com.oplus.synergy.sdk.bean.SynergyFileInfo;
import com.oplus.synergy.sdk.bean.SynergyFilePosition;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class TransferUtils {
    public static List<FileInfo> filesListTransfer(List<com.oplus.synergy.api.FileInfo> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            com.oplus.synergy.api.FileInfo fileInfo = list.get(i);
            FileInfo fileInfo2 = new FileInfo();
            fileInfo2.setFileMd5(fileInfo.getFileMd5());
            fileInfo2.setFileName(fileInfo.getFileName());
            fileInfo2.setFileSize(fileInfo.getFileSize());
            fileInfo2.setFileType(fileInfo.getFileType());
            fileInfo2.setFileUri(fileInfo.getFileUri());
            fileInfo2.setFilePreViewBase64(fileInfo.getFilePreViewBase64());
            arrayList.add(fileInfo2);
        }
        return arrayList;
    }

    public static aol transfer(SynergyFileInfo synergyFileInfo) {
        if (synergyFileInfo == null) {
            return null;
        }
        return new aol(synergyFileInfo.getFileName(), synergyFileInfo.getFileSize(), synergyFileInfo.getFileMd5(), synergyFileInfo.getFileUri(), synergyFileInfo.getFilePreViewBase64(), synergyFileInfo.getFileType());
    }

    public static Response transfer(com.heytap.synergy.api.Response response) {
        if (response == null) {
            return null;
        }
        return new Response(response.cmdBody);
    }

    public static DisplayState transfer(com.heytap.synergy.sdk.bean.DisplayState displayState) {
        if (displayState == null) {
            return null;
        }
        if (displayState == com.heytap.synergy.sdk.bean.DisplayState.ENUM_DISPLAY_CONNECTED) {
            return DisplayState.ENUM_DISPLAY_CONNECTED;
        }
        return displayState == com.heytap.synergy.sdk.bean.DisplayState.ENUM_DISPLAY_DISCONNECTED ? DisplayState.ENUM_DISPLAY_DISCONNECTED : DisplayState.ENUM_UNKNOWN;
    }

    public static SynergyFileInfo transfer(aol aol) {
        if (aol == null) {
            return null;
        }
        return new SynergyFileInfo(aol.f2016a, aol.b, aol.c, aol.d, aol.e, aol.f);
    }

    public static SynergyFilePosition transfer(col col) {
        if (col == null) {
            return null;
        }
        return new SynergyFilePosition(col.f2929a, col.b);
    }

    public static List<aol> transfer(List<SynergyFileInfo> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(transfer(list.get(i)));
        }
        return arrayList;
    }
}
