package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.database.Cursor;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.cardcase.data.CardCaseType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CreateAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class qx4 extends Lambda implements Function1<z3j, Unit> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ gx4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qx4(gx4 gx4, FragmentActivity fragmentActivity) {
        super(1);
        this.this$0 = gx4;
        this.$activity = fragmentActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(z3j z3j) {
        invoke(z3j);
        return Unit.INSTANCE;
    }

    public final void invoke(z3j z3j) {
        List<String> list;
        Object obj;
        int i;
        Unit unit;
        Object obj2;
        int i2;
        Unit unit2;
        Intrinsics.checkNotNullParameter(z3j, "resultEntry");
        gx4 gx4 = this.this$0;
        Integer num = gx4.t;
        int i3 = 3;
        int i4 = 0;
        if (num != null) {
            int intValue = num.intValue();
            ArrayList arrayList = new ArrayList();
            ArrayList<fue> arrayList2 = gx4.m;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator<fue> it = arrayList2.iterator();
            while (it.hasNext()) {
                String str = it.next().b;
                Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
                arrayList3.add(Integer.valueOf(Integer.parseInt(str)));
            }
            arrayList.addAll(arrayList3);
            b63.f2224a.getClass();
            Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
            ArrayList arrayList4 = new ArrayList();
            if (arrayList.isEmpty()) {
                kg8.c("CardCaseDataOperationApi", 3, c63.INSTANCE);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                String str2 = y63.f12424a;
                Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
                StringBuilder sb = new StringBuilder();
                sb.append(y63.e());
                sb.append(" AND _id IN (");
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    x63.a((Number) it2.next(), sb, ",");
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(")");
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                try {
                    Result.Companion companion = Result.Companion;
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 0;
                    aVar.f = new String[]{"_data", "media_type"};
                    aVar.g = sb2;
                    aVar.m = new e93();
                    Cursor cursor = (Cursor) new ebi(aVar).a();
                    if (cursor != null) {
                        Intrinsics.checkNotNull(cursor);
                        Cursor cursor2 = cursor;
                        Cursor cursor3 = cursor2;
                        while (cursor3.moveToNext()) {
                            String string = cursor3.getString(i4);
                            int i5 = cursor3.getInt(1);
                            Intrinsics.checkNotNull(string);
                            arrayList4.add(new gw9(string, i5));
                            i4 = 0;
                        }
                        Unit unit3 = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor2, null);
                        unit2 = Unit.INSTANCE;
                    } else {
                        unit2 = null;
                    }
                    obj2 = Result.m99constructorimpl(unit2);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                if (r0 != null) {
                    i2 = 3;
                    kg8.l("CardCaseDataOperationApi", 3, "getSucceedCreateAlbumItems", r0);
                } else {
                    i2 = 3;
                }
                kg8.c("CardCaseDataOperationApi", i2, new d63(arrayList4, currentTimeMillis));
            }
            if (!arrayList4.isEmpty()) {
                tv9.f10545a.getClass();
                Intrinsics.checkNotNullParameter(arrayList4, "dataList");
                if (arrayList4.isEmpty()) {
                    kg8.c("HealthDBTableHelper", 3, xv9.INSTANCE);
                    list = CollectionsKt.emptyList();
                } else {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    ArrayList arrayList5 = new ArrayList();
                    StringBuilder a2 = wdo.a(" SELECT _data FROM scan_health WHERE _data IN (");
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        a2.append("'");
                        a2.append(((gw9) it3.next()).f4817a);
                        a2.append("',");
                    }
                    a2.deleteCharAt(a2.length() - 1);
                    a2.append(")");
                    a2.append(" AND ");
                    a2.append(m65.m("scan_health"));
                    a2.append(" AND ");
                    a2.append("scan_health");
                    a2.append(".");
                    a2.append("is_recycled");
                    a2.append(" = 0 ");
                    String sb3 = a2.toString();
                    Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
                    try {
                        Result.Companion companion3 = Result.Companion;
                        gfi.a aVar2 = new gfi.a();
                        aVar2.f6623a = 0;
                        aVar2.b = 20;
                        aVar2.h = new e93();
                        aVar2.f = sb3;
                        Cursor cursor4 = (Cursor) new gfi(aVar2).a();
                        if (cursor4 != null) {
                            Intrinsics.checkNotNull(cursor4);
                            Cursor cursor5 = cursor4;
                            Cursor cursor6 = cursor5;
                            while (cursor6.moveToNext()) {
                                arrayList5.add(cursor6.getString(0));
                            }
                            Unit unit4 = Unit.INSTANCE;
                            CloseableKt.closeFinally(cursor5, null);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        obj = Result.m99constructorimpl(unit);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable r02 = Result.m102exceptionOrNullimpl(obj);
                    if (r02 != null) {
                        i = 3;
                        kg8.s("HealthDBTableHelper", 3, null, new yv9(r02), 4);
                    } else {
                        i = 3;
                    }
                    kg8.c("HealthDBTableHelper", i, new zv9(arrayList5, currentTimeMillis2));
                    list = arrayList5;
                }
                HashSet hashSet = new HashSet();
                for (String str3 : list) {
                    String lowerCase = str3.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    hashSet.add(lowerCase);
                }
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    gw9 gw9 = (gw9) it4.next();
                    String lowerCase2 = gw9.f4817a.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (hashSet.contains(lowerCase2)) {
                        arrayList6.add(gw9.f4817a);
                    } else {
                        arrayList7.add(gw9);
                    }
                }
                if (intValue == CardCaseType.HEALTHCARE.getPosition()) {
                    tv9.f10545a.getClass();
                    tv9.d(arrayList6, true);
                    tv9.b(arrayList7);
                } else if (intValue == CardCaseType.CERTIFICATES_AND_TICKETS.getPosition()) {
                    tv9.f10545a.getClass();
                    tv9.d(arrayList6, false);
                }
                i3 = 3;
                kg8.c("CreateAlbumOperation", 3, new ix4(arrayList, arrayList4, arrayList6, arrayList7, intValue));
            } else {
                i3 = 3;
            }
        }
        gx4 gx42 = this.this$0;
        FragmentActivity fragmentActivity = this.$activity;
        gx42.getClass();
        int i6 = z3j.f12833a;
        if (i6 != 0) {
            if (i6 == 1) {
                kim.g(R$string.base_move);
            } else if (i6 == 2) {
                Resources resources = fragmentActivity.getResources();
                int i7 = R$plurals.base_move_image_filter_failed_tip;
                int i8 = z3j.c;
                String quantityString = resources.getQuantityString(i7, i8, Integer.valueOf(i8));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                kim.h(quantityString);
            } else if (i6 == i3) {
                kim.g(R$string.base_move_to_fail);
            } else if (i6 == 4) {
                wcl.c(fragmentActivity, z3j.e, z3j.f, 0);
            } else if (i6 == 6) {
                kg8.b("CreateAlbumOperation", i3, "[handleMoveResult] user cancel move");
            }
        } else if (gx42.l) {
            kim.g(R$string.base_move_to_success);
        }
        gx4.n(this.this$0, z3j, "2");
    }
}
