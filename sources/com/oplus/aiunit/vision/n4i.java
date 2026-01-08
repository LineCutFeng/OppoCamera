package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* compiled from: PrivateToPublicProcessor.java */
/* loaded from: classes9.dex */
public final class n4i extends kp1 {
    @Override // com.oplus.aiunit.vision.kp1
    public final void c(Context context, @Nullable Uri uri, tt7 tt7) {
        tt7.d();
    }

    @Override // com.oplus.aiunit.vision.kp1
    public final String d() {
        return "PrivateToPublicProcessor";
    }

    @Override // com.oplus.aiunit.vision.kp1
    @Nullable
    public final FileInputStream e(Context context, @Nullable Uri uri, tt7 tt7) {
        try {
            return new FileInputStream(tt7.b);
        } catch (FileNotFoundException e) {
            kg8.d("PrivateToPublicProcessor", "openSrcFile openSrcFile: " + e);
            return null;
        }
    }
}
