package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsStreamingContext;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/* compiled from: MeicamContext.java */
/* loaded from: classes11.dex */
public final class qpc {
    public static final List<LinkedList<qpc>> c = Arrays.asList(new LinkedList(), new LinkedList());

    /* renamed from: a  reason: collision with root package name */
    public final NvsStreamingContext f9095a;
    public boolean b = false;

    public qpc(NvsStreamingContext nvsStreamingContext) {
        this.f9095a = nvsStreamingContext;
    }

    public static void a() {
        List<LinkedList<qpc>> list = c;
        LinkedList<qpc> linkedList = list.get(0);
        if (list.get(1).isEmpty()) {
            for (qpc qpc : linkedList) {
                NvsStreamingContext nvsStreamingContext = qpc.f9095a;
                if (qpc.b) {
                    nvsStreamingContext.clearCachedResources(true, 61);
                    rpc.f9565a.b("MeicamContext");
                    if (qpc == linkedList.get(linkedList.size() - 1)) {
                        linkedList.clear();
                    }
                    kg8.y("MeicamContext", "[destroyMasterContextIfNeed] no slave streaming context are still working, accept the destroy request for master streaming context");
                }
            }
        }
    }
}
