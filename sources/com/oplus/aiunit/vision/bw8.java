package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GenericTrie.kt */
@SourceDebugExtension({"SMAP\nGenericTrie.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericTrie.kt\ncom/oplus/gallery/business_lib/model/data/label/structure/GenericTrie\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,226:1\n107#2:227\n79#2,22:228\n107#2:250\n79#2,22:251\n*S KotlinDebug\n*F\n+ 1 GenericTrie.kt\ncom/oplus/gallery/business_lib/model/data/label/structure/GenericTrie\n*L\n91#1:227\n91#1:228,22\n122#1:250\n122#1:251,22\n*E\n"})
/* loaded from: classes8.dex */
public final class bw8<V> {

    /* renamed from: a  reason: collision with root package name */
    public final a<V>[] f2554a = new a[5000];
    public final HashMap<Integer, V> b = new HashMap<>();

    /* compiled from: GenericTrie.kt */
    @SourceDebugExtension({"SMAP\nGenericTrie.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericTrie.kt\ncom/oplus/gallery/business_lib/model/data/label/structure/GenericTrie$TrieNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a<V> implements Comparable<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final char f2555a;
        public V b;
        public boolean c;
        public a<V> d;
        public a<V>[] e = new a[0];

        public a(char c) {
            this.f2555a = c;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Char");
            return this.f2555a - ((Character) obj).charValue();
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            if (!super.equals(obj) || !(obj instanceof a) || compareTo(Character.valueOf(((a) obj).f2555a)) != 0) {
                return false;
            }
            return true;
        }

        @Override // java.lang.Object
        public final int hashCode() {
            return -1;
        }
    }

    @JvmOverloads
    public final V a(String str) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(str, MapController.ITEM_LAYER_TAG);
        int length = str.length();
        Intrinsics.checkNotNullParameter(str, MapController.ITEM_LAYER_TAG);
        if (length < 1 || str.length() < length) {
            return null;
        }
        int length2 = str.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length2) {
            if (!z2) {
                i = i2;
            } else {
                i = length2;
            }
            if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i2++;
                }
            } else if (!z) {
                break;
            } else {
                length2--;
            }
        }
        String lowerCase = str.subSequence(i2, length2 + 1).toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        char charAt = lowerCase.charAt(0);
        a<V> aVar = this.f2554a[charAt % 5000];
        while (aVar != null && charAt != aVar.f2555a) {
            aVar = aVar.d;
        }
        if (aVar == null) {
            return null;
        }
        for (int i3 = 1; i3 < length; i3++) {
            int binarySearch = Arrays.binarySearch(aVar.e, Character.valueOf(lowerCase.charAt(i3 + 0)));
            if (binarySearch >= 0) {
                aVar = aVar.e[binarySearch];
            } else {
                aVar = null;
            }
            if (aVar == null) {
                return null;
            }
        }
        if (aVar.c) {
            return aVar.b;
        }
        return null;
    }
}
