package com.oplus.gallery.searchpage.locationsuggestion;

import com.oplus.aiunit.vision.dyb;
import com.oplus.aiunit.vision.wmc;
import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LocationSuggestionSorter.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0001\rB\u0017\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionSorter;", "Lcom/oplus/aiunit/vision/dyb$a;", "Ljava/io/Serializable;", "", "Lcom/oplus/aiunit/vision/wmc;", "list", "sort", "", "relativeCitySet", "Ljava/util/List;", "<init>", "(Ljava/util/List;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "searchpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLocationSuggestionSorter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationSuggestionSorter.kt\ncom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionSorter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1054#2:51\n*S KotlinDebug\n*F\n+ 1 LocationSuggestionSorter.kt\ncom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionSorter\n*L\n30#1:51\n*E\n"})
/* loaded from: classes10.dex */
public final class LocationSuggestionSorter implements dyb.a, Serializable {
    public static final a Companion = new a();
    private static final int LOCATION_RELATIVE_BONUS = 100000000;
    private static final long serialVersionUID = 8465729591347152479L;
    private final List<String> relativeCitySet;

    /* compiled from: LocationSuggestionSorter.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 LocationSuggestionSorter.kt\ncom/oplus/gallery/searchpage/locationsuggestion/LocationSuggestionSorter\n*L\n1#1,328:1\n32#2,4:329\n31#2,8:333\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b<T> implements Comparator {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ LocationSuggestionSorter f15376a;

        public b(LocationSuggestionSorter locationSuggestionSorter) {
            this.f15376a = locationSuggestionSorter;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int i;
            wmc wmc = (wmc) t2;
            LocationSuggestionSorter locationSuggestionSorter = this.f15376a;
            boolean contains = locationSuggestionSorter.relativeCitySet.contains(wmc.E());
            int i2 = LocationSuggestionSorter.LOCATION_RELATIVE_BONUS;
            if (contains) {
                i = LocationSuggestionSorter.LOCATION_RELATIVE_BONUS;
            } else {
                i = 0;
            }
            Integer valueOf = Integer.valueOf(wmc.q() + i);
            wmc wmc2 = (wmc) t;
            if (!locationSuggestionSorter.relativeCitySet.contains(wmc2.E())) {
                i2 = 0;
            }
            return ComparisonsKt.compareValues(valueOf, Integer.valueOf(wmc2.q() + i2));
        }
    }

    public LocationSuggestionSorter() {
        this(null, 1, null);
    }

    @Override // com.oplus.aiunit.vision.dyb.a
    public List<wmc> sort(List<? extends wmc> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return CollectionsKt.sortedWith(list, new b(this));
    }

    public LocationSuggestionSorter(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "relativeCitySet");
        this.relativeCitySet = list;
    }

    public /* synthetic */ LocationSuggestionSorter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
