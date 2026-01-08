package com.heytap.addon.direct;

import com.color.direct.ColorDirectFindCallback;
import com.color.direct.ColorDirectFindResult;
import com.heytap.addon.utils.VersionUtils;
import com.oplus.direct.OplusDirectFindResult;

/* loaded from: classes6.dex */
public abstract class OplusDirectFindCallback {
    private ColorDirectFindCallback sColorDirectFindCallback;
    private com.oplus.direct.OplusDirectFindCallback sOplusDirectFindCallback;

    public OplusDirectFindCallback() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.sOplusDirectFindCallback = new com.oplus.direct.OplusDirectFindCallback() { // from class: com.heytap.addon.direct.OplusDirectFindCallback.1
                public void onDirectInfoFound(OplusDirectFindResult oplusDirectFindResult) {
                    OplusDirectFindResult oplusDirectFindResult2 = new OplusDirectFindResult();
                    oplusDirectFindResult2.setOplusDirectFindResult(oplusDirectFindResult);
                    OplusDirectFindCallback.this.onDirectInfoFound(oplusDirectFindResult2);
                }
            };
        } else {
            this.sColorDirectFindCallback = new ColorDirectFindCallback() { // from class: com.heytap.addon.direct.OplusDirectFindCallback.2
                public void onDirectInfoFound(ColorDirectFindResult colorDirectFindResult) {
                    OplusDirectFindResult oplusDirectFindResult = new OplusDirectFindResult();
                    oplusDirectFindResult.setColorDirectFindResult(colorDirectFindResult);
                    OplusDirectFindCallback.this.onDirectInfoFound(oplusDirectFindResult);
                }
            };
        }
    }

    public ColorDirectFindCallback getColorDirectFindCallback() {
        return this.sColorDirectFindCallback;
    }

    public com.oplus.direct.OplusDirectFindCallback getOplusDirectFindCallback() {
        return this.sOplusDirectFindCallback;
    }

    public abstract void onDirectInfoFound(OplusDirectFindResult oplusDirectFindResult);
}
