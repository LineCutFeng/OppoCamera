package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.search.entry.SearchResultEntry;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SearchResultRecommendItemEntry.kt */
@SourceDebugExtension({"SMAP\nSearchResultRecommendItemEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchResultRecommendItemEntry.kt\ncom/oplus/gallery/searchpage/bean/SearchResultRecommendItemEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1855#2,2:54\n*S KotlinDebug\n*F\n+ 1 SearchResultRecommendItemEntry.kt\ncom/oplus/gallery/searchpage/bean/SearchResultRecommendItemEntry\n*L\n38#1:54,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ylj {

    /* renamed from: a  reason: collision with root package name */
    public final int f12605a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public List<SearchResultEntry> l;

    public ylj(int i, String str, String str2, String str3, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        cx7.a(str, "name", str2, "idList", str3, "mediaIdList");
        this.f12605a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
        this.j = i7;
        this.k = i8;
    }

    public final boolean equals(Object obj) {
        ylj ylj;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ylj) && this.f12605a == (ylj = (ylj) obj).f12605a && Intrinsics.areEqual(this.b, ylj.b) && Intrinsics.areEqual(this.c, ylj.c) && Intrinsics.areEqual(this.d, ylj.d) && this.e == ylj.e && this.f == ylj.f && this.g == ylj.g && this.h == ylj.h && this.i == ylj.i && this.j == ylj.j && this.k == ylj.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResultRecommendItemEntry(id=");
        sb.append(this.f12605a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", idList=");
        sb.append(this.c);
        sb.append(", mediaIdList=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", count=");
        sb.append(this.f);
        sb.append(", coverPersonId=");
        sb.append(this.g);
        sb.append(", coverMemoriesId=");
        sb.append(this.h);
        sb.append(", coverGalleryId=");
        sb.append(this.i);
        sb.append(", albumType=");
        sb.append(this.j);
        sb.append(", mediaType=");
        return kj1.a(sb, this.k, ')');
    }
}
