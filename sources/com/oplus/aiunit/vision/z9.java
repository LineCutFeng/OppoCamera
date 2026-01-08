package com.oplus.aiunit.vision;

import android.graphics.Point;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIEliminateDebug.kt */
@SourceDebugExtension({"SMAP\nAIEliminateDebug.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateDebug.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/AIEliminateDebug\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,286:1\n1864#2,3:287\n1864#2,2:293\n1054#2:295\n1864#2,3:296\n1866#2:299\n13384#3,3:290\n*S KotlinDebug\n*F\n+ 1 AIEliminateDebug.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/AIEliminateDebug\n*L\n65#1:287,3\n159#1:293,2\n172#1:295\n172#1:296,3\n159#1:299\n108#1:290,3\n*E\n"})
/* loaded from: classes10.dex */
public final class z9 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f12892a = OplusEnvironment.g() + "/Gallery";

    /* compiled from: AIEliminateDebug.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f12893a;
        public final int b;
        public final int c;
        public final int d;

        public a(int i, int i2, int i3, int i4) {
            this.f12893a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f12893a == (aVar = (a) obj).f12893a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f12893a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ColorBlock(color=");
            sb.append(this.f12893a);
            sb.append(", size=");
            sb.append(this.b);
            sb.append(", startX=");
            sb.append(this.c);
            sb.append(", startY=");
            return kj1.a(sb, this.d, ')');
        }
    }

    public static LinkedHashMap a(int i, int i2, byte[] bArr) {
        boolean z;
        boolean z2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean[][] zArr = new boolean[i];
        for (int i3 = 0; i3 < i; i3++) {
            zArr[i3] = new boolean[i2];
        }
        for (int i4 = 0; i4 < i; i4++) {
            for (int i5 = 0; i5 < i2; i5++) {
                if (!zArr[i4][i5]) {
                    byte b = bArr[(i5 * i) + i4];
                    Stack stack = new Stack();
                    stack.push(new Point(i4, i5));
                    int i6 = 0;
                    while (!stack.isEmpty()) {
                        Object pop = stack.pop();
                        Intrinsics.checkNotNullExpressionValue(pop, "pop(...)");
                        Point point = (Point) pop;
                        int i7 = point.x;
                        int i8 = point.y;
                        if (i7 < 0 || i7 >= i) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            if (i8 < 0 || i8 >= i2) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                boolean[] zArr2 = zArr[i7];
                                if (!zArr2[i8] && bArr[(i8 * i) + i7] == b) {
                                    zArr2[i8] = true;
                                    i6++;
                                    stack.push(new Point(i7 + 1, i8));
                                    stack.push(new Point(i7 - 1, i8));
                                    stack.push(new Point(i7, i8 + 1));
                                    stack.push(new Point(i7, i8 - 1));
                                }
                            }
                        }
                    }
                    ((List) linkedHashMap.computeIfAbsent(Integer.valueOf(b), new t3h(ea.INSTANCE, 1))).add(new a(b, i6, i4, i5));
                }
            }
        }
        return linkedHashMap;
    }
}
