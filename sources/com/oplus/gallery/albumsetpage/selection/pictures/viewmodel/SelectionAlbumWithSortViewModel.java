package com.oplus.gallery.albumsetpage.selection.pictures.viewmodel;

import android.app.Application;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.vbb;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionAlbumWithSortViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionAlbumWithSortViewModel;", "Lcom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionAlbumViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionAlbumWithSortViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAlbumWithSortViewModel.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionAlbumWithSortViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionAlbumWithSortViewModel extends SelectionAlbumViewModel {
    public final LinkedHashMap v = new LinkedHashMap();
    public final LinkedHashSet w = new LinkedHashSet();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionAlbumWithSortViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0020, code lost:
        if (r2 != false) goto L_0x0024;
     */
    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.vbb D(int r5, com.oplus.aiunit.vision.qlc r6) {
        /*
            r4 = this;
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.aiunit.vision.vbb r5 = super.D(r5, r6)
            java.util.LinkedHashMap r0 = r4.v
            com.oplus.aiunit.vision.fue r1 = r6.b
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 1
            if (r0 == 0) goto L_0x0023
            int r2 = r0.intValue()
            r3 = -1
            if (r2 == r3) goto L_0x001f
            r2 = r1
            goto L_0x0020
        L_0x001f:
            r2 = 0
        L_0x0020:
            if (r2 == 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r0 = 0
        L_0x0024:
            com.oplus.gallery.foundation.util.collections.ExtraMap r2 = r5.e
            if (r0 == 0) goto L_0x0033
            int r0 = r0.intValue()
            java.lang.String r3 = "sortNumber"
            int r0 = r0 + r1
            r2.putInt(r3, r0)
        L_0x0033:
            java.util.LinkedHashSet r4 = r4.w
            com.oplus.aiunit.vision.fue r6 = r6.b
            boolean r4 = r4.contains(r6)
            java.lang.String r6 = "isImported"
            r2.putBoolean(r6, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionAlbumWithSortViewModel.D(int, com.oplus.aiunit.vision.qlc):com.oplus.aiunit.vision.vbb");
    }

    public final void V(int i, fue fue) {
        Object obj;
        ExtraMap extraMap;
        Intrinsics.checkNotNullParameter(fue, "path");
        Object[] objArr = this.j.b;
        int length = objArr.length;
        int i2 = 0;
        while (true) {
            obj = null;
            if (i2 >= length) {
                break;
            }
            Object obj2 = objArr[i2];
            vbb vbb = (vbb) obj2;
            if (vbb != null) {
                obj = vbb.getId();
            }
            if (Intrinsics.areEqual(obj, fue.toString())) {
                obj = obj2;
                break;
            }
            i2++;
        }
        vbb vbb2 = (vbb) obj;
        if (vbb2 != null && (extraMap = vbb2.e) != null) {
            extraMap.putInt("sortNumber", i);
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionAlbumViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "SelectionAlbumWithSortViewModel";
    }
}
