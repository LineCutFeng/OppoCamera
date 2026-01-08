package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.data.DownloadType;
import com.oplus.aiunit.core.data.SceneData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIUnitSceneDataHandler.kt */
/* loaded from: classes9.dex */
public final class au5 extends gfj {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public au5(String str, String str2) {
        super(str, str2);
        Intrinsics.checkNotNullParameter(str, "configName");
        Intrinsics.checkNotNullParameter(str2, "sceneName");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.m7a, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.yp4
    public final void a(m7a m7a, SceneData sceneData) {
        boolean z;
        SceneData sceneData2 = sceneData;
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        Intrinsics.checkNotNullParameter(sceneData2, "data");
        if (sceneData2.getDownloadType() == DownloadType.DOWNLOAD_LOST) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = new StringBuilder("[write] config:");
        String str = this.f4565a;
        sb.append(str);
        sb.append(", needDownload:");
        sb.append(z);
        kg8.e("DownloadableConfig", sb.toString(), null);
        m7a.w2(str, z);
    }
}
