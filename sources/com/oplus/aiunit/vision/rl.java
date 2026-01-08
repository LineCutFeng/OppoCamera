package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsFuncTask.kt */
@SourceDebugExtension({"SMAP\nAbsFuncTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsFuncTask.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/AbsFuncTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n288#2,2:62\n1855#2:64\n288#2,2:65\n1856#2:67\n1855#2,2:68\n*S KotlinDebug\n*F\n+ 1 AbsFuncTask.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/AbsFuncTask\n*L\n32#1:62,2\n36#1:64\n37#1:65,2\n36#1:67\n43#1:68,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class rl extends s6f<List<? extends FuncItem>> {
    public final int d = 10;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s6f
    public final void c(List<? extends FuncItem> list) {
        List<? extends FuncItem> list2 = list;
        if (list2 != null) {
            h(list2);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.s6f
    public final List<? extends FuncItem> d() {
        if (f()) {
            Iterator<T> it = e().iterator();
            while (it.hasNext()) {
                String a2 = a();
                kg8.b(a2, 3, "onRun use cacheData, funcItems Info: " + ((FuncItem) it.next()));
            }
            return e();
        }
        return (List) qi8.b(a() + ".onDetect", new ql(this));
    }

    public abstract List<FuncItem> e();

    public boolean f() {
        Object obj;
        boolean z;
        Iterator<T> it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((FuncItem) obj).f14600a == FuncItem.State.UNDETECTED) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        if (obj == null) {
            return true;
        }
        return false;
    }

    public abstract List<FuncItem> g();

    @Override // com.oplus.aiunit.vision.aja
    public final int getPriority() {
        return this.d;
    }

    public final void h(List<? extends FuncItem> list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "newItems");
        for (FuncItem funcItem : list) {
            Iterator<T> it = e().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((FuncItem) obj).getClass(), funcItem.getClass())) {
                    break;
                }
            }
            FuncItem funcItem2 = (FuncItem) obj;
            if (funcItem2 != null) {
                Intrinsics.checkNotNullParameter(funcItem, "other");
                if (Intrinsics.areEqual(funcItem.getClass(), funcItem2.getClass())) {
                    funcItem2.a(funcItem);
                }
            }
        }
    }
}
