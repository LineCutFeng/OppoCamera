package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.search.entry.KeywordEntry;
import com.oplus.gallery.framework.abilities.search.entry.SearchResultEntry;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SearchResultGuideItemEntry.kt */
@SourceDebugExtension({"SMAP\nSearchResultGuideItemEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultGuideItemEntry.kt\ncom/oplus/gallery/searchpage/bean/SearchResultGuideItemEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1855#2,2:59\n*S KotlinDebug\n*F\n+ 1 SearchResultGuideItemEntry.kt\ncom/oplus/gallery/searchpage/bean/SearchResultGuideItemEntry\n*L\n45#1:59,2\n*E\n"})
/* loaded from: classes10.dex */
public final class slj {

    /* renamed from: a  reason: collision with root package name */
    public final int f9979a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public List<SearchResultEntry> k;
    public KeywordEntry l;

    public slj(int i, String str, String str2, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "idList");
        this.f9979a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
        this.j = i8;
    }

    public final boolean equals(Object obj) {
        slj slj;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof slj) && this.f9979a == (slj = (slj) obj).f9979a && Intrinsics.areEqual(this.b, slj.b) && Intrinsics.areEqual(this.c, slj.c) && this.d == slj.d && this.e == slj.e && this.f == slj.f && this.g == slj.g && this.h == slj.h && this.i == slj.i && this.j == slj.j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + l65.a(this.i, l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, nl.b(this.c, nl.b(this.b, Integer.hashCode(this.f9979a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResultGuideItemEntry(id=");
        sb.append(this.f9979a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", idList=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", count=");
        sb.append(this.e);
        sb.append(", coverPersonId=");
        sb.append(this.f);
        sb.append(", coverMemoriesId=");
        sb.append(this.g);
        sb.append(", coverGalleryId=");
        sb.append(this.h);
        sb.append(", albumType=");
        sb.append(this.i);
        sb.append(", mediaType=");
        return kj1.a(sb, this.j, ')');
    }
}
