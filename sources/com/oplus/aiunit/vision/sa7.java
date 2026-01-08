package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EntityCombiner.kt */
@SourceDebugExtension({"SMAP\nEntityCombiner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityCombiner.kt\ncom/oplus/andes/photos/kit/search/entity/EntityCombiner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n1#2:182\n1#2:201\n1549#3:183\n1620#3,3:184\n1549#3:187\n1620#3,3:188\n1603#3,9:191\n1855#3:200\n1856#3:202\n1612#3:203\n1045#3:204\n1549#3:205\n1620#3,3:206\n1549#3:209\n1620#3,3:210\n*S KotlinDebug\n*F\n+ 1 EntityCombiner.kt\ncom/oplus/andes/photos/kit/search/entity/EntityCombiner\n*L\n116#1:201\n90#1:183\n90#1:184,3\n93#1:187\n93#1:188,3\n116#1:191,9\n116#1:200\n116#1:202\n116#1:203\n130#1:204\n132#1:205\n132#1:206,3\n174#1:209\n174#1:210,3\n*E\n"})
/* loaded from: classes7.dex */
public final class sa7 {

    /* renamed from: a  reason: collision with root package name */
    public static Map<String, pl4> f9821a;

    /* compiled from: EntityCombiner.kt */
    /* loaded from: classes7.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final List<Integer> f9822a;
        public final pl4 b;

        public a(ArrayList arrayList, pl4 pl4) {
            Intrinsics.checkNotNullParameter(arrayList, "multiLabelWordsIndex");
            Intrinsics.checkNotNullParameter(pl4, "combineEntity");
            this.f9822a = arrayList;
            this.b = pl4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f9822a, aVar.f9822a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f9822a.hashCode() * 31);
        }

        public final String toString() {
            return "SegCombineEntity(multiLabelWordsIndex=" + this.f9822a + ", combineEntity=" + this.b + ")";
        }
    }
}
