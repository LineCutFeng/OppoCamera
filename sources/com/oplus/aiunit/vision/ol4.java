package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BeautyRecord.kt */
@SourceDebugExtension({"SMAP\nBeautyRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeautyRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/data/CombinableBeautyRecord\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,269:1\n1#2:270\n533#3,6:271\n*S KotlinDebug\n*F\n+ 1 BeautyRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/beauty/data/CombinableBeautyRecord\n*L\n138#1:271,6\n*E\n"})
/* loaded from: classes10.dex */
public class ol4 extends ald {
    public boolean i;
    public final ArrayList j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ol4(ArrayMap arrayMap, String str) {
        super(arrayMap, str);
        Intrinsics.checkNotNullParameter(str, "cmd");
        Intrinsics.checkNotNullParameter(arrayMap, "arguments");
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        this.j = arrayList;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        return d();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean k(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "record");
        if (this.i) {
            return false;
        }
        return Intrinsics.areEqual(e(), yde.e());
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        n4a n4a;
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        this.i = true;
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        if (n4a.b() != BeautyFeatureType.IPU) {
            if (yde instanceof ol4) {
                super.l(yde);
            } else {
                this.j.addAll(0, yde.m());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yde
    public final List<yde> m() {
        n4a n4a;
        Object obj;
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        if (n4a.b() == BeautyFeatureType.IPU) {
            return CollectionsKt.listOf(this);
        }
        ArrayList arrayList = this.j;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((yde) obj) instanceof ol4) {
                break;
            }
        }
        yde yde = (yde) obj;
        if (yde != null) {
            yde.d().put("should_cached_for_user", Boolean.TRUE);
        }
        return arrayList;
    }
}
