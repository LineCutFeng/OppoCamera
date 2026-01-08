package com.oplus.aiunit.vision;

import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.kbd;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MultiGetDownloadTask.java */
/* loaded from: classes9.dex */
public final class jbd implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ct5 f5825a;
    public final /* synthetic */ kbd.a b;
    public final /* synthetic */ y6i c;
    public final /* synthetic */ AtomicBoolean d;
    public final /* synthetic */ kbd e;

    public jbd(kbd kbd, ct5 ct5, ut5 ut5, y6i y6i, AtomicBoolean atomicBoolean) {
        this.e = kbd;
        this.f5825a = ct5;
        this.b = ut5;
        this.c = y6i;
        this.d = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kbd kbd = this.e;
        ct5 ct5 = this.f5825a;
        try {
            HashMap hashMap = new HashMap();
            Map<String, String> map = kbd.d;
            if (map != null) {
                hashMap.putAll(map);
            }
            hashMap.put(HttpHeaders.RANGE, String.format(Locale.US, "bytes=%d-%d", Long.valueOf(ct5.d + ct5.f), Long.valueOf(ct5.e)));
            ((ut5) this.b).a(hashMap, ct5, this.c);
        } catch (Exception e) {
            kg8.o("MultiGetDownloadTask", "run fail", null);
            e.printStackTrace();
            this.d.set(true);
            kbd.a(false);
        }
    }
}
