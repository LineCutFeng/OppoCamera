package com.ai.slp.data;

import com.ai.slp.data.FileVectorDatabase;
import com.oplus.aiunit.vision.wan;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f454a = new a();

    public final synchronized wan a(String str, int i, String str2, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "cachePath");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "version");
        return FileVectorDatabase.h.k(str, i, str2, str3, z);
    }

    public final synchronized ArrayList b(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "cachePath");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "exceptVersion");
        FileVectorDatabase.h.getClass();
        return FileVectorDatabase.Companion.m(str, str2, str3);
    }

    public final synchronized void c(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "pathList");
        FileVectorDatabase.Companion companion = FileVectorDatabase.h;
        synchronized (companion) {
            Intrinsics.checkNotNullParameter(arrayList, "pathList");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (new File(str).exists()) {
                    companion.n(str);
                }
            }
        }
    }
}
