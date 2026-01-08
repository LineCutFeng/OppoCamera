package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseTransformChannel.kt */
/* loaded from: classes6.dex */
public abstract class wx1 implements uoa {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11892a;
    public final t5o b;
    public final TransformMode c;
    public final ArrayList d = new ArrayList();
    public final tt7 e;
    public final LinkedHashMap f;
    public opm g;
    public TransformState h;

    public wx1(Context context, t5o t5o, String str, TransformMode transformMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "workerSession");
        Intrinsics.checkNotNullParameter(transformMode, "transformMode");
        this.f11892a = context;
        this.b = t5o;
        this.c = transformMode;
        tt7 tt7 = null;
        if (str != null) {
            String g = OplusEnvironment.g();
            if (!TextUtils.isEmpty(g)) {
                tt7 tt72 = new tt7(eq.a(g, str));
                String o = tt72.o();
                StringBuilder sb = new StringBuilder("createCacheFolder new fileDir: ");
                que que = que.b;
                sb.append(que.a(o));
                kg8.F("TransformCacheTool", sb.toString());
                if (!tt72.e()) {
                    if (!tt72.w()) {
                        kg8.o("TransformCacheTool", "createCacheFolder Error tempDirPath = " + que.a(o), null);
                    } else {
                        kg8.F("TransformCacheTool", "createCacheFolder file success");
                    }
                }
                tt7 = tt72;
            }
        }
        this.e = tt7;
        this.f = new LinkedHashMap();
        this.h = TransformState.IDLE;
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void d(HashMap hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "config");
        this.f.putAll(hashMap);
    }
}
