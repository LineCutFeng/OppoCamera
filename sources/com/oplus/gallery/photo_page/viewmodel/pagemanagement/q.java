package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import android.graphics.drawable.Drawable;
import android.util.Size;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.fvm;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class q {

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14639a;

        public a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14639a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14639a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14639a;
        }

        public final int hashCode() {
            return this.f14639a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14639a.invoke(obj);
        }
    }

    public static final fvm a(PhotoItemViewData photoItemViewData, Drawable drawable) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(fvm.e, "<this>");
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(photoItemViewData, "<this>");
        if (ExtraMap.getInt$default(photoItemViewData.k, "mediaRotation", 0, 2, null) % 180 != 0) {
            z = true;
        } else {
            z = false;
        }
        ExtraMap extraMap = photoItemViewData.k;
        int int$default = ExtraMap.getInt$default(extraMap, "width", 0, 2, null);
        int int$default2 = ExtraMap.getInt$default(extraMap, "height", 0, 2, null);
        if (z) {
            i = int$default2;
        } else {
            i = int$default;
        }
        if (!z) {
            int$default = int$default2;
        }
        Size size = new Size(i, int$default);
        if ((size.getWidth() == 0 || size.getHeight() == 0) && drawable != null) {
            size = new Size(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            kg8.K("TransitionPreviewData", "[from] invalid size in viewData(" + photoItemViewData + "), use drawable size(" + size + ')', null);
        }
        String str = photoItemViewData.h;
        if (str == null) {
            str = "";
        }
        return new fvm(size, str, drawable, photoItemViewData.l);
    }

    public static final int b(PhotoPageManagementViewModel photoPageManagementViewModel) {
        Intrinsics.checkNotNullParameter(photoPageManagementViewModel, "<this>");
        Integer value = photoPageManagementViewModel.e0.getValue();
        if (value == null) {
            return 0;
        }
        return value.intValue();
    }

    public static final int c(PhotoPageManagementViewModel photoPageManagementViewModel) {
        Intrinsics.checkNotNullParameter(photoPageManagementViewModel, "<this>");
        Integer value = photoPageManagementViewModel.b0.getValue();
        if (value == null) {
            return 0;
        }
        return value.intValue();
    }
}
