package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.mx4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: FileOperation.kt */
/* loaded from: classes8.dex */
public interface ev7 {

    /* compiled from: FileOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static /* synthetic */ z3j a(ev7 ev7, ArrayList arrayList, String str, String str2, mx4.a aVar, int i) {
            String str3;
            mx4.a aVar2;
            if ((i & 2) != 0) {
                str3 = null;
            } else {
                str3 = str;
            }
            if ((i & 16) != 0) {
                aVar2 = null;
            } else {
                aVar2 = aVar;
            }
            return ev7.a(arrayList, str3, null, str2, aVar2);
        }
    }

    @WorkerThread
    z3j a(List<fue> list, String str, fue fue, String str2, Function1<? super Integer, Unit> function1);

    void b();
}
