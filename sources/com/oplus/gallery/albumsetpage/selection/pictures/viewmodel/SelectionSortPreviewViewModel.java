package com.oplus.gallery.albumsetpage.selection.pictures.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.oplus.aiunit.vision.fue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionSortPreviewViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionSortPreviewViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionSortPreviewViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionSortPreviewViewModel.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionSortPreviewViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n766#2:116\n857#2,2:117\n766#2:120\n857#2,2:121\n1#3:119\n*S KotlinDebug\n*F\n+ 1 SelectionSortPreviewViewModel.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionSortPreviewViewModel\n*L\n50#1:116\n50#1:117,2\n59#1:120\n59#1:121,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionSortPreviewViewModel extends ViewModel {

    /* renamed from: a  reason: collision with root package name */
    public List<fue> f13430a;
    public final MutableLiveData<List<fue>> b = new MutableLiveData<>(CollectionsKt.emptyList());
    public final ArrayList c = new ArrayList();

    public final void clear() {
        this.f13430a = null;
        this.b.setValue(CollectionsKt.emptyList());
    }

    public final void y(ArrayList arrayList) {
        MutableLiveData<List<fue>> mutableLiveData;
        boolean z;
        Intrinsics.checkNotNullParameter(arrayList, "paths");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            mutableLiveData = this.b;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            fue fue = (fue) next;
            List<fue> value = mutableLiveData.getValue();
            if (value == null || !value.contains(fue)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                arrayList2.add(next);
            }
        }
        if (!(!arrayList2.isEmpty())) {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            List<fue> value2 = mutableLiveData.getValue();
            if (value2 == null) {
                value2 = CollectionsKt.emptyList();
            } else {
                Intrinsics.checkNotNull(value2);
            }
            mutableLiveData.setValue(CollectionsKt.plus((Collection) value2, (Iterable) arrayList));
        }
    }

    public final void z(List<fue> list) {
        MutableLiveData<List<fue>> mutableLiveData;
        Intrinsics.checkNotNullParameter(list, "paths");
        List<fue> list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            mutableLiveData = this.b;
            boolean z = true;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            fue fue = (fue) next;
            List<fue> value = mutableLiveData.getValue();
            if (value == null || !value.contains(fue)) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList != null) {
            List<fue> value2 = mutableLiveData.getValue();
            if (value2 == null) {
                value2 = CollectionsKt.emptyList();
            } else {
                Intrinsics.checkNotNull(value2);
            }
            mutableLiveData.setValue(CollectionsKt.minus((Iterable) value2, (Iterable) list2));
        }
    }
}
