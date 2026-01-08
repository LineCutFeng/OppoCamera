package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.gallery.photoeditor.R$id;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditingMenuPartitioner.kt */
@SourceDebugExtension({"SMAP\nEditingMenuPartitioner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingMenuPartitioner.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/EditingMenuPartitioner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1855#2,2:160\n1774#2,4:162\n*S KotlinDebug\n*F\n+ 1 EditingMenuPartitioner.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/EditingMenuPartitioner\n*L\n63#1:160,2\n96#1:162,4\n*E\n"})
/* loaded from: classes10.dex */
public final class h96 {
    public static final Lazy<Boolean> b = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Context f4976a;

    /* compiled from: EditingMenuPartitioner.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Lazy<Boolean> lazy = h96.b;
            boolean z = false;
            Boolean[] boolArr = {Boolean.valueOf(bq4.e("feature_is_support_ai_deblur", false, 6)), Boolean.valueOf(bq4.e("feature_is_support_ai_dereflection", false, 6)), Boolean.valueOf(bq4.e("feature_is_support_image_quality_enhance", false, 6)), Boolean.valueOf(bq4.e("feature_is_device_support_ai_eliminate", false, 6)), Boolean.valueOf(bq4.e("feature_is_support_rm_image_quality_enhance", false, 6)), Boolean.valueOf(bq4.e("feature_is_support_ai_graffiti", false, 6)), Boolean.valueOf(bq4.e("feature_is_support_ai_best_take", false, 6)), Boolean.valueOf(bq4.e("feature_is_support_ai_lighting", false, 6))};
            ArrayList arrayList = new ArrayList();
            for (Object obj : CollectionsKt.listOf((Object[]) boolArr)) {
                if (((Boolean) obj).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() >= 3) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    public h96(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        this.f4976a = application;
    }

    public static boolean a(sl6 sl6) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        int viewId = sl6.getViewId();
        if (viewId == R$id.strategy_image_quality_enhance || viewId == R$id.strategy_ai_deblur) {
            z = true;
        } else {
            z = false;
        }
        if (!z && viewId != R$id.strategy_ai_dereflection) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && viewId != R$id.strategy_ai_eliminate) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3 && viewId != R$id.strategy_rm_specific_image_quality_enhance) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z4 && viewId != R$id.strategy_rm_ai_scenery) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5 && viewId != R$id.strategy_ai_graffiti) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (!z6 && viewId != R$id.strategy_ai_composition) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (!z7 && viewId != R$id.strategy_group_photo) {
            z8 = false;
        } else {
            z8 = true;
        }
        if (!z8 && viewId != R$id.strategy_ai_best_take) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (!z9 && viewId != R$id.strategy_ai_lighting) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && viewId != R$id.strategy_ai_deglare) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11 && viewId != R$id.strategy_ai_defog) {
            return false;
        }
        return true;
    }
}
