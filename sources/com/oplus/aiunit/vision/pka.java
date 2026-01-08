package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.m8d;
import com.oplus.aiunit.vision.v9d;
import java.util.List;

/* compiled from: ISafeBox.kt */
/* loaded from: classes8.dex */
public interface pka {
    boolean a(Context context);

    boolean b(int i, String str, String str2);

    int c(List list, m8d.a aVar);

    void d();

    void e(Context context);

    int f(List list, int[] iArr, v9d.a aVar);

    qka g(String str, long j, String str2, String str3);

    boolean isConfigurationComplete();

    boolean restoreEditPhoto(String str);

    boolean saveEditVideo(String str, String str2);
}
