package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AllMaskFactory.kt */
@SourceDebugExtension({"SMAP\nAllMaskFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllMaskFactory.kt\ncom/oplus/gallery/foundation/util/mask/factory/AllMaskFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n1855#2,2:52\n*S KotlinDebug\n*F\n+ 1 AllMaskFactory.kt\ncom/oplus/gallery/foundation/util/mask/factory/AllMaskFactory\n*L\n44#1:52,2\n*E\n"})
/* loaded from: classes9.dex */
public final class pp0 implements jac {
    public static final Map<String, e8a> b = MapsKt.mapOf(TuplesKt.to("PathMask", que.b), TuplesKt.to("EmailMask", c67.b), TuplesKt.to("IdNumberMask", uqa.b), TuplesKt.to("LatlngMask", kkb.b), TuplesKt.to("PhoneNumberMask", b6f.b), TuplesKt.to("DisplayNameMask", gm5.f4648a), TuplesKt.to("MaskAllMask", u9c.f10706a));

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, List<String>> f8593a;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> */
    /* JADX WARN: Multi-variable type inference failed */
    public pp0(Map<String, ? extends List<String>> map) {
        this.f8593a = map;
    }

    @Override // com.oplus.aiunit.vision.jac
    public final String b(String str, String str2) {
        List<String> list;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "key");
        Map<String, List<String>> map = this.f8593a;
        if (!(map == null || (list = map.get(str)) == null)) {
            for (String str3 : list) {
                if (str2 == null || str2.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    zjd zjd = zjd.f13025a;
                    Intrinsics.checkNotNull(str2);
                    str2 = b.getOrDefault(str3, zjd).a(str2);
                }
            }
        }
        return str2;
    }
}
