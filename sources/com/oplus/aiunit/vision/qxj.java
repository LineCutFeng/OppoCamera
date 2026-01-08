package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.gfi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: SeniorSelectDBOperation.kt */
@SourceDebugExtension({"SMAP\nSeniorSelectDBOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeniorSelectDBOperation.kt\ncom/oplus/gallery/framework/abilities/scan/seniorselect/SeniorSelectDBOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,878:1\n1549#2:879\n1620#2,3:880\n1855#2,2:883\n766#2:885\n857#2,2:886\n766#2:888\n857#2,2:889\n*S KotlinDebug\n*F\n+ 1 SeniorSelectDBOperation.kt\ncom/oplus/gallery/framework/abilities/scan/seniorselect/SeniorSelectDBOperation\n*L\n427#1:879\n427#1:880,3\n464#1:883,2\n505#1:885\n505#1:886,2\n697#1:888\n697#1:889,2\n*E\n"})
/* loaded from: classes9.dex */
public final class qxj {

    /* renamed from: a  reason: collision with root package name */
    public static final qxj f9206a = new qxj();

    public static String a() {
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        int i = r8j.f(context, "pref_component").getInt("label_component_version", -1);
        int i2 = eua.j.g;
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        Intrinsics.checkNotNullParameter(context3, "context");
        Intrinsics.checkNotNullParameter("iqa_quality_component_default_version", "versionKey");
        k71.f().getClass();
        int e = k71.e(context3, "iqa_quality_component_default_version");
        Context context4 = zt4.f13129a;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        Intrinsics.checkNotNullParameter(context4, "context");
        Intrinsics.checkNotNullParameter("ssa_quality_component_default_version", "versionKey");
        k71.f().getClass();
        int e2 = k71.e(context4, "ssa_quality_component_default_version");
        Context context5 = zt4.f13129a;
        if (context5 != null) {
            context2 = context5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter("similar_feature_component_default_version", "versionKey");
        k71.f().getClass();
        return new dyj(e, e2, k71.e(context2, "similar_feature_component_default_version"), i, i2).toString();
    }

    public static String b(List list) {
        Intrinsics.checkNotNullParameter(list, "mediaItems");
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT scan_label._data,scan_label.media_type,scan_label.invalid,scan_label.is_recycled,scan_label.scene_id,scan_label.score,scan_label.is_sync,scan_label.is_manual FROM scan_label INNER JOIN local_media ON local_media._data = scan_label._data WHERE local_media.media_type = 1 AND local_media.media_id IN (");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append(((qlc) it.next()).F());
            sb.append(",");
        }
        if (!list.isEmpty()) {
            k35.b(sb, -1);
        }
        return uyj.a(sb, ")", "toString(...)");
    }

    public static String c() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        int i = r8j.f(context, "pref_component").getInt("label_component_version", -1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("iqa_quality_component_default_version", "versionKey");
        k71.f().getClass();
        return new dyj(k71.e(context, "iqa_quality_component_default_version"), -1, -1, i, hgn.j.g).toString();
    }

    public static ArrayList d(String str) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = str;
            Boolean bool = null;
            aVar.g = null;
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                Intrinsics.checkNotNullParameter(cursor3, "cursor");
                ArrayList arrayList2 = new ArrayList();
                if (cursor3.getCount() <= 0) {
                    arrayList2 = new ArrayList();
                } else {
                    int i = 0;
                    while (cursor3.moveToNext()) {
                        String string = cursor3.getString(0);
                        int i2 = cursor3.getInt(1);
                        Intrinsics.checkNotNull(string);
                        int i3 = i + i2;
                        arrayList2.add(new cyj(string, new IntRange(i, i3 - 1), i2));
                        i = i3;
                    }
                }
                Boolean valueOf = Boolean.valueOf(arrayList.addAll(arrayList2));
                CloseableKt.closeFinally(cursor2, null);
                bool = valueOf;
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r12 = Result.m102exceptionOrNullimpl(obj);
        if (r12 != null) {
            kg8.K("SeniorSelectDBOperation", "queryCountOfPerNode, Exception=", r12);
        }
        return arrayList;
    }
}
