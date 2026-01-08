package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.Status;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FuncDetectInfo.kt */
@SourceDebugExtension({"SMAP\nFuncDetectInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FuncDetectInfo.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/FuncDetectInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1864#2,3:65\n*S KotlinDebug\n*F\n+ 1 FuncDetectInfo.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/FuncDetectInfo\n*L\n33#1:65,3\n*E\n"})
/* loaded from: classes8.dex */
public final class rc8 {

    /* renamed from: a  reason: collision with root package name */
    public final Status f9368a;
    public final String b;
    public final List<FuncItem> c;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem> */
    /* JADX WARN: Multi-variable type inference failed */
    public rc8(Status status, String str, List<? extends FuncItem> list) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(str, "mediaPath");
        Intrinsics.checkNotNullParameter(list, "funcItems");
        this.f9368a = status;
        this.b = str;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        rc8 rc8;
        if (obj instanceof rc8) {
            rc8 = (rc8) obj;
        } else {
            rc8 = null;
        }
        if (rc8 != null && this.f9368a == rc8.f9368a && Intrinsics.areEqual(this.b, rc8.b)) {
            List<FuncItem> list = this.c;
            int size = list.size();
            List<FuncItem> list2 = rc8.c;
            if (size == list2.size()) {
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (!Intrinsics.areEqual(((FuncItem) obj2).getClass(), list2.get(i).getClass())) {
                        return false;
                    }
                    i = i2;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, this.f9368a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[FuncDetectInfo, status:");
        sb.append(this.f9368a);
        sb.append(", mediaPath:");
        sb.append(this.b);
        sb.append(", funcItems:");
        return irl.a(sb, this.c, ']');
    }
}
