package com.oplus.aiunit.vision;

import java.util.HashMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SelectionManager.kt */
/* loaded from: classes8.dex */
public abstract class ctj<Data> implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h3d f2985a = new h3d();
    public final HashMap<Integer, lsj<Data>> b = new HashMap<>();

    @JvmOverloads
    public final synchronized lsj<Data> a(int i) {
        lsj<Data> lsj;
        if (i == -1) {
            lsj = new lsj<>((Object) null);
        } else {
            lsj<Data> lsj2 = this.b.get(Integer.valueOf(i));
            if (lsj2 == null) {
                lsj2 = new lsj<>(i);
            }
            lsj = lsj2;
        }
        this.b.put(Integer.valueOf(lsj.f6904a), lsj);
        return lsj;
    }

    public final synchronized lsj<Data> b(int i) {
        lsj<Data> lsj;
        lsj = this.b.get(Integer.valueOf(i));
        if (lsj == null) {
            kg8.e("SelectionDataManager", "getSelectionData, dataMap is not contains dataId:" + i, null);
        }
        return lsj;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f2985a.getCoroutineContext();
    }
}
