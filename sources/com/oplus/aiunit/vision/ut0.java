package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: AndesKeywordCache.java */
/* loaded from: classes7.dex */
public final class ut0 {

    /* renamed from: a  reason: collision with root package name */
    public CopyOnWriteArrayList<Integer> f10965a;
    public CopyOnWriteArrayList<Integer> b;
    public CopyOnWriteArrayList<String[]> c;
    public CopyOnWriteArraySet<String> d;
    public ConcurrentHashMap<Integer, String> e;
    public ConcurrentHashMap<Integer, List<String>> f;
    public ConcurrentHashMap<Integer, HashSet<Integer>> g;
    public ConcurrentHashMap<String, nt0> h;
    public CopyOnWriteArrayList<kt0> i;
    public CopyOnWriteArrayList<yt0> j;
    public boolean k = false;

    @NonNull
    public final String toString() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        StringBuilder sb = new StringBuilder("AndesKeywordCache{mIsKeywordCacheLoaded=");
        sb.append(this.k);
        sb.append(", mYearList.size=");
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList = this.f10965a;
        int i10 = 0;
        if (copyOnWriteArrayList == null) {
            i = 0;
        } else {
            i = copyOnWriteArrayList.size();
        }
        sb.append(i);
        sb.append(", mMonthList.size=");
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList2 = this.b;
        if (copyOnWriteArrayList2 == null) {
            i2 = 0;
        } else {
            i2 = copyOnWriteArrayList2.size();
        }
        sb.append(i2);
        sb.append(", mAddressSet.size=");
        CopyOnWriteArrayList<String[]> copyOnWriteArrayList3 = this.c;
        if (copyOnWriteArrayList3 == null) {
            i3 = 0;
        } else {
            i3 = copyOnWriteArrayList3.size();
        }
        sb.append(i3);
        sb.append(", mAddressKeywordSet.size=");
        CopyOnWriteArraySet<String> copyOnWriteArraySet = this.d;
        if (copyOnWriteArraySet == null) {
            i4 = 0;
        } else {
            i4 = copyOnWriteArraySet.size();
        }
        sb.append(i4);
        sb.append(", mPersonKeywordMap.size=");
        ConcurrentHashMap<Integer, String> concurrentHashMap = this.e;
        if (concurrentHashMap == null) {
            i5 = 0;
        } else {
            i5 = concurrentHashMap.size();
        }
        sb.append(i5);
        sb.append(", mLabelIdToNameMap.size=");
        ConcurrentHashMap<Integer, List<String>> concurrentHashMap2 = this.f;
        if (concurrentHashMap2 == null) {
            i6 = 0;
        } else {
            i6 = concurrentHashMap2.size();
        }
        sb.append(i6);
        sb.append(", mMediaIdToLabelIdsMap.size=");
        ConcurrentHashMap<Integer, HashSet<Integer>> concurrentHashMap3 = this.g;
        if (concurrentHashMap3 == null) {
            i7 = 0;
        } else {
            i7 = concurrentHashMap3.size();
        }
        sb.append(i7);
        sb.append(", mFestivalMap.size=");
        ConcurrentHashMap<String, nt0> concurrentHashMap4 = this.h;
        if (concurrentHashMap4 == null) {
            i8 = 0;
        } else {
            i8 = concurrentHashMap4.size();
        }
        sb.append(i8);
        sb.append(", mAlbumEntrySet.size=");
        CopyOnWriteArrayList<kt0> copyOnWriteArrayList4 = this.i;
        if (copyOnWriteArrayList4 == null) {
            i9 = 0;
        } else {
            i9 = copyOnWriteArrayList4.size();
        }
        sb.append(i9);
        sb.append(", mMemoriesAlbumSet.size=");
        CopyOnWriteArrayList<yt0> copyOnWriteArrayList5 = this.j;
        if (copyOnWriteArrayList5 != null) {
            i10 = copyOnWriteArrayList5.size();
        }
        return kj1.a(sb, i10, '}');
    }
}
