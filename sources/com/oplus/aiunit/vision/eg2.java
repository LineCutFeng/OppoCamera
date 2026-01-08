package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.IOUtils;

/* compiled from: BucketIdsCacheHelper.kt */
@SourceDebugExtension({"SMAP\nBucketIdsCacheHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BucketIdsCacheHelper.kt\ncom/oplus/gallery/business_lib/model/data/base/buckets/BucketIdsCacheHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
/* loaded from: classes8.dex */
public final class eg2 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile ArrayList f3672a;
    public static volatile ArrayList b;
    public static volatile ArrayList c;
    public static volatile ArrayList d;

    public static ArrayList a(int i, Context context) {
        String[] stringArray = context.getResources().getStringArray(i);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List<String> list = ArraysKt.toList(stringArray);
        ArrayList arrayList = new ArrayList();
        String[] a2 = OplusEnvironment.a();
        for (String str : list) {
            Intrinsics.checkNotNull(a2);
            for (String str2 : a2) {
                arrayList.add(Integer.valueOf(a.e(str2 + IOUtils.DIR_SEPARATOR_UNIX + str)));
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final List<Integer> b() {
        if (b == null) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            b = a(R$array.model_camera_folders, context);
        }
        ArrayList arrayList = b;
        if (arrayList == null) {
            return CollectionsKt.emptyList();
        }
        new ArrayList(arrayList);
        return arrayList;
    }

    @JvmStatic
    public static final List<Integer> c() {
        if (d == null) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            d = a(R$array.model_card_folders, context);
        }
        ArrayList arrayList = d;
        if (arrayList == null) {
            return CollectionsKt.emptyList();
        }
        new ArrayList(arrayList);
        return arrayList;
    }

    @JvmStatic
    public static final List<Integer> d() {
        if (c == null) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            c = a(R$array.model_srceenshots_folders, context);
        }
        ArrayList arrayList = c;
        if (arrayList == null) {
            return CollectionsKt.emptyList();
        }
        new ArrayList(arrayList);
        return arrayList;
    }
}
