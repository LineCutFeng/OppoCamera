package com.oplus.aiunit.vision;

import com.heytap.synergy.sdk.bean.DisplayState;
import java.util.List;

/* loaded from: classes6.dex */
public interface dol {
    void onDisplayStateChange(DisplayState displayState);

    void onFileOpen(aol aol);

    void onFileOpenFail(aol aol);

    boolean onFileOpenSaved(String str, String str2);

    void onFileOpenSuccess(aol aol);

    List<aol> onGetFileInfo(col col);
}
