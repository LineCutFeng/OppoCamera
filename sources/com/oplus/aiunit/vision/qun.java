package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class qun implements kui {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f9179a;

    public /* synthetic */ qun(g gVar) {
        this.f9179a = gVar;
    }

    @Override // com.oplus.aiunit.vision.kui
    public final Object a(Object[] objArr) {
        Integer num;
        int i;
        List<pzn> list;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        g gVar = this.f9179a;
        Intrinsics.checkNotNullParameter(gVar, "this$0");
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        Object orNull = ArraysKt.getOrNull(objArr, 0);
        if (orNull instanceof Integer) {
            num = (Integer) orNull;
        } else {
            num = null;
        }
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        if (i == R$string.picture_editor_text_watermark_master_hasselblad) {
            if (gVar.i0()) {
                return new ArrayList();
            }
            if (Intrinsics.areEqual(ArraysKt.getOrNull(objArr, 1), Boolean.TRUE)) {
                list = gVar.Y();
            } else {
                Object orNull2 = ArraysKt.getOrNull(objArr, 2);
                if (orNull2 == null) {
                    orNull2 = Boolean.FALSE;
                }
                list = gVar.F(((Boolean) orNull2).booleanValue());
            }
        } else if (i == R$string.picture_editor_text_watermark_master_frame) {
            list = gVar.E();
        } else if (i == R$string.picture_editor_text_watermark_master_realme_brand) {
            list = gVar.K();
        } else if (i == R$string.picture_editor_text_watermark_master_restrict) {
            list = gVar.q;
        } else if (i == R$string.picture_editor_text_watermark_master_text) {
            if (Intrinsics.areEqual(ArraysKt.getOrNull(objArr, 1), Boolean.TRUE)) {
                list = gVar.Z();
            } else {
                list = gVar.X();
            }
        } else if (i == R$string.pitcure_edtior_text_watermark_master_seal) {
            gVar.getClass();
            List<Pair<String, String>> builtInMasterSignStyles = WatermarkMasterStyle.Companion.getBuiltInMasterSignStyles(gVar.i0());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInMasterSignStyles, 10));
            Iterator<T> it = builtInMasterSignStyles.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getFirst());
            }
            list = gVar.a0(arrayList, gVar.I());
        } else if (i == R$string.picture_editor_text_watermark_master_submission_series) {
            gVar.getClass();
            List<Pair<String, String>> builtInFilmStyles = WatermarkMasterStyle.Companion.getBuiltInFilmStyles(gVar.i0());
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInFilmStyles, 10));
            Iterator<T> it2 = builtInFilmStyles.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Pair) it2.next()).getFirst());
            }
            list = gVar.a0(arrayList2, gVar.D());
        } else if (i == R$string.pitcure_edtior_text_watermark_classic_camera) {
            gVar.getClass();
            List<Pair<String, String>> builtInRetroCameraStyles = WatermarkMasterStyle.Companion.getBuiltInRetroCameraStyles(gVar.i0());
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInRetroCameraStyles, 10));
            Iterator<T> it3 = builtInRetroCameraStyles.iterator();
            while (it3.hasNext()) {
                arrayList3.add((String) ((Pair) it3.next()).getFirst());
            }
            list = gVar.a0(arrayList3, gVar.M());
        } else if (i == R$string.pitcure_edtior_text_watermark_brand_power) {
            gVar.getClass();
            List<Pair<String, String>> builtInBrandStyles = WatermarkMasterStyle.Companion.getBuiltInBrandStyles(bq4.e("is_oppo_brand", false, 6), bq4.e("is_oneplus_brand", false, 6), !bq4.e("is_region_cn", false, 6), gVar.m0());
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInBrandStyles, 10));
            Iterator<T> it4 = builtInBrandStyles.iterator();
            while (it4.hasNext()) {
                arrayList4.add((String) ((Pair) it4.next()).getFirst());
            }
            list = gVar.a0(arrayList4, gVar.C());
        } else if (i == R$string.pitcure_edtior_text_watermark_realme_brand_power) {
            gVar.getClass();
            List<Pair<String, String>> builtInRealmeMomentStyles = WatermarkMasterStyle.Companion.getBuiltInRealmeMomentStyles();
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInRealmeMomentStyles, 10));
            Iterator<T> it5 = builtInRealmeMomentStyles.iterator();
            while (it5.hasNext()) {
                arrayList5.add((String) ((Pair) it5.next()).getFirst());
            }
            boolean e0 = gVar.e0();
            Application application = gVar.d;
            if (e0) {
                iArr3 = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_realme_moment_array, application);
            } else {
                iArr3 = ResourceUtils.b(R$array.picture3d_editor_array_watermark_realme_moment_array, application);
            }
            Intrinsics.checkNotNull(iArr3);
            list = gVar.a0(arrayList5, iArr3);
        } else if (i == R$string.pitcure_edtior_text_watermark_inspiration_photo) {
            if (!bq4.d("feature_is_support_watermark_master", false, false)) {
                return new ArrayList();
            }
            gVar.getClass();
            List<Pair<String, String>> builtInInspationStyles = WatermarkMasterStyle.Companion.getBuiltInInspationStyles();
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInInspationStyles, 10));
            Iterator<T> it6 = builtInInspationStyles.iterator();
            while (it6.hasNext()) {
                arrayList6.add((String) ((Pair) it6.next()).getFirst());
            }
            boolean e02 = gVar.e0();
            Application application2 = gVar.d;
            if (e02) {
                iArr2 = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_realme_inspration_array, application2);
            } else {
                iArr2 = ResourceUtils.b(R$array.picture3d_editor_array_watermark_realme_inspration_array, application2);
            }
            Intrinsics.checkNotNull(iArr2);
            list = gVar.a0(arrayList6, iArr2);
        } else if (i == R$string.pitcure_edtior_text_watermark_exclusive_memory) {
            gVar.getClass();
            List<Pair<String, String>> builtInMemoryStyles = WatermarkMasterStyle.Companion.getBuiltInMemoryStyles();
            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(builtInMemoryStyles, 10));
            Iterator<T> it7 = builtInMemoryStyles.iterator();
            while (it7.hasNext()) {
                arrayList7.add((String) ((Pair) it7.next()).getFirst());
            }
            boolean e = bq4.e("is_region_cn", false, 6);
            Application application3 = gVar.d;
            if (e) {
                if (gVar.e0()) {
                    iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_camera_realme_memory_array, application3);
                } else {
                    iArr = ResourceUtils.b(R$array.picture3d_editor_array_watermark_realme_memory_array, application3);
                }
            } else if (gVar.e0()) {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_export_watermark_camera_realme_memory_array, application3);
            } else {
                iArr = ResourceUtils.b(R$array.picture3d_editor_array_export_watermark_realme_memory_array, application3);
            }
            Intrinsics.checkNotNull(iArr);
            list = gVar.a0(arrayList7, iArr);
        } else if (i == R$id.picture3d_editor_id_watermark_master_hassel_xpan) {
            list = gVar.H(false);
        } else {
            list = null;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(gVar, null, null, new g.k0(list, gVar, null), 3, null);
        return list;
    }
}
