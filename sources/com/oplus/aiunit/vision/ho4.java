package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: ComposeResultQuery.kt */
@SourceDebugExtension({"SMAP\nComposeResultQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeResultQuery.kt\ncom/oplus/gallery/framework/abilities/search/query/ComposeResultQuery\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n13309#2:154\n13310#2:157\n1855#3,2:155\n*S KotlinDebug\n*F\n+ 1 ComposeResultQuery.kt\ncom/oplus/gallery/framework/abilities/search/query/ComposeResultQuery\n*L\n68#1:154\n68#1:157\n73#1:155,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ho4 implements o9i {

    /* renamed from: a  reason: collision with root package name */
    public final djj f5153a;
    public final qfb b;
    public final hw8 c;
    public final nt7 d;

    public ho4(djj djj, qfb qfb, hw8 hw8, nt7 nt7) {
        Intrinsics.checkNotNullParameter(djj, "searchEntry");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        Intrinsics.checkNotNullParameter(hw8, "geoCacheService");
        Intrinsics.checkNotNullParameter(nt7, "festivalSelector");
        this.f5153a = djj;
        this.b = qfb;
        this.c = hw8;
        this.d = nt7;
    }

    @Override // com.oplus.aiunit.vision.o9i
    public final MatrixCursor a() {
        boolean z;
        boolean z2;
        long currentTimeMillis = System.currentTimeMillis();
        ucd ucd = new ucd();
        djj djj = this.f5153a;
        String[] strArr = djj.e;
        ArrayList arrayList = ucd.b;
        String str = null;
        if (strArr != null) {
            kg8.e("Search.ComposeResultQuery", "[queryMultiResult] searchEntry:" + djj, null);
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str2 = strArr[i];
                if (str2.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    gsk gsk = new gsk(str2);
                    ArrayList arrayList2 = new ArrayList();
                    if ((djj.b & 16) != 0) {
                        arrayList2.add(16);
                    }
                    if ((djj.b & 32) != 0) {
                        arrayList2.add(32);
                    }
                    if ((djj.b & 2) != 0) {
                        arrayList2.add(2);
                    }
                    if ((djj.b & 4) != 0) {
                        arrayList2.add(4);
                    }
                    if ((djj.b & 16384) != 0) {
                        arrayList2.add(16384);
                    }
                    if ((djj.b & 1024) != 0) {
                        arrayList2.add(1024);
                    }
                    if ((djj.b & 512) != 0) {
                        arrayList2.add(512);
                    }
                    int i2 = djj.b;
                    if (!((i2 & 8) == 0 && (i2 & 64) == 0)) {
                        arrayList2.add(8);
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ukj b = b(((Number) it.next()).intValue());
                        if (b != null) {
                            b.a(gsk, djj);
                        }
                    }
                    if (gsk.f()) {
                        arrayList.clear();
                        break;
                    }
                    ucd.a(gsk);
                }
                i++;
            }
        }
        if (djj.c && (djj.b & 1) != 0) {
            gsk gsk2 = new gsk(djj.f);
            ukj b2 = b(1);
            if (b2 != null) {
                b2.a(gsk2, djj);
            }
            ucd.c = gsk2;
        }
        if (!arrayList.isEmpty() || !ucd.f()) {
            z = false;
        } else {
            z = true;
        }
        if (z && (djj.b & 128) != 0) {
            String str3 = djj.f;
            if (str3 != null) {
                str = StringsKt__StringsJVMKt.replace$default(str3, "\\s+", "", false, 4, (Object) null);
            }
            gsk gsk3 = new gsk(str);
            ukj b3 = b(128);
            if (b3 != null) {
                b3.a(gsk3, djj);
            }
            ucd.a(gsk3);
        }
        StringBuilder sb = new StringBuilder("[queryMultiResult] costTime:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.F("Search.ComposeResultQuery", sb.toString());
        return ucd.d();
    }

    public final ukj b(int i) {
        ukj ukj;
        if (i == 1) {
            return new zud();
        }
        qfb qfb = this.b;
        if (i == 2) {
            return new y2f(qfb);
        }
        if (i == 4) {
            return new xh0(qfb);
        }
        if (i == 8) {
            return new ujb(qfb);
        }
        if (i == 16) {
            ukj = new h65(qfb, this.d);
        } else if (i == 32) {
            ukj = new yyb(qfb, this.c);
        } else if (i == 128) {
            return new wg9(qfb);
        } else {
            if (i == 512) {
                return new ozb();
            }
            if (i == 1024) {
                return new pvc(qfb);
            }
            if (i != 16384) {
                return null;
            }
            return new dv7();
        }
        return ukj;
    }
}
