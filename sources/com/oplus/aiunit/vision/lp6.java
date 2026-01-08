package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.gallery.videoeditorpage.video.business.replace.a;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class lp6 implements NvsIconGenerator.IconCallback {
    public static String a(String str, long j, String str2) {
        return str + j + str2;
    }

    public static String b(StringBuilder sb, String str, long j) {
        sb.append(str);
        sb.append(j);
        return sb.toString();
    }

    @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
    public void onIconReady(Bitmap bitmap, long j, long j2) {
        a.c = bitmap;
        kg8.b("EditorReplaceHelper", 3, "[getFirstThumbnail] end. bitmap = " + bitmap);
    }
}
