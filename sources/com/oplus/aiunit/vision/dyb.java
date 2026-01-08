package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.annotation.VisibleForTesting;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: LocationAlbumSetModel.kt */
@SourceDebugExtension({"SMAP\nLocationAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/LocationAlbumSetModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,176:1\n1#2:177\n37#3,2:178\n*S KotlinDebug\n*F\n+ 1 LocationAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/LocationAlbumSetModel\n*L\n83#1:178,2\n*E\n"})
/* loaded from: classes9.dex */
public final class dyb extends vi0 {

    /* renamed from: a  reason: collision with root package name */
    public a f3475a;
    public final LinkedHashMap b;

    /* compiled from: LocationAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public interface a {
        List<wmc> sort(List<? extends wmc> list);
    }

    public dyb() {
        this(false, null);
    }

    @VisibleForTesting(otherwise = 2)
    public final void e(String str, Cursor cursor, LinkedHashSet linkedHashSet) {
        Intrinsics.checkNotNullParameter(str, "keyword");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(linkedHashSet, "citySet");
        int columnIndex = cursor.getColumnIndex("country");
        int columnIndex2 = cursor.getColumnIndex(NearFieldEvent.BUNDLE_KEY_PROVINCE);
        int columnIndex3 = cursor.getColumnIndex(NearFieldEvent.BUNDLE_KEY_CITY);
        while (cursor.moveToNext()) {
            String string = cursor.getString(columnIndex);
            String str2 = "";
            if (string == null) {
                string = str2;
            }
            String string2 = cursor.getString(columnIndex2);
            if (string2 != null) {
                str2 = string2;
            }
            if (Intrinsics.areEqual(g(string), str) || Intrinsics.areEqual(g(str2), str)) {
                String string3 = cursor.getString(columnIndex3);
                if (string3 != null) {
                    String str3 = null;
                    if (StringsKt.isBlank(string3)) {
                        string3 = null;
                    }
                    if (string3 != null) {
                        linkedHashSet.add(string3);
                        String g = g(string3);
                        if (!StringsKt.isBlank(g)) {
                            str3 = g;
                        }
                        if (str3 != null) {
                            linkedHashSet.add(str3);
                        }
                    }
                }
            }
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void f(Cursor cursor, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(linkedHashSet, "countries");
        Intrinsics.checkNotNullParameter(linkedHashSet2, "provinces");
        int columnIndex = cursor.getColumnIndex("country");
        int columnIndex2 = cursor.getColumnIndex(NearFieldEvent.BUNDLE_KEY_PROVINCE);
        while (cursor.moveToNext()) {
            String string = cursor.getString(columnIndex);
            String str = null;
            if (string != null) {
                if (!(!StringsKt.isBlank(string))) {
                    string = null;
                }
                if (string != null) {
                    linkedHashSet.add(g(string));
                }
            }
            String string2 = cursor.getString(columnIndex2);
            if (string2 != null) {
                if (!StringsKt.isBlank(string2)) {
                    str = string2;
                }
                if (str != null) {
                    linkedHashSet2.add(g(str));
                }
            }
        }
    }

    public final String g(String str) {
        Intrinsics.checkNotNullParameter(str, "locationName");
        String obj = StringsKt.trim((CharSequence) str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        LinkedHashMap linkedHashMap = this.b;
        if (linkedHashMap.containsKey(lowerCase)) {
            return (String) MapsKt.getValue(linkedHashMap, lowerCase);
        }
        String replaceAll = xij.f12138a.matcher(lowerCase).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(replaceAll, "replaceAll(...)");
        String lowerCase2 = StringsKt.trim((CharSequence) replaceAll).toString().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        linkedHashMap.put(lowerCase, lowerCase2);
        return lowerCase2;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<wmc> getItems(int i, int i2) {
        int i3;
        a aVar = this.f3475a;
        if (aVar == null) {
            return super.getItems(i, i2);
        }
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= getCount()) {
            return aVar.sort(super.getItems(0, getCount())).subList(i, i3);
        }
        StringBuilder a2 = bl2.a("getItems. error, start=", i, ", count=", i2, ", itemCount=");
        a2.append(getCount());
        kg8.K("LocationAlbumSetModel", a2.toString(), null);
        return CollectionsKt.emptyList();
    }

    public dyb(boolean z, a aVar) {
        super(t1l.j, "/Location/LocationAlbumSet", z);
        this.f3475a = aVar;
        this.b = new LinkedHashMap();
    }
}
