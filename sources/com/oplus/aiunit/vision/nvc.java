package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;

/* compiled from: MemoriesScannerHelper.java */
/* loaded from: classes8.dex */
public final class nvc implements Comparator<Map.Entry<ArrayList<Long>, ArrayList<String>>> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public final int compare(Map.Entry<ArrayList<Long>, ArrayList<String>> entry, Map.Entry<ArrayList<Long>, ArrayList<String>> entry2) {
        return entry2.getValue().size() - entry.getValue().size();
    }
}
