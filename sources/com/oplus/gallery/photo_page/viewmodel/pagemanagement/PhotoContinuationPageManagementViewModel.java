package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.kjd;
import com.oplus.aiunit.vision.lyg;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoContinuationPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class PhotoContinuationPageManagementViewModel extends lyg {
    public final MutableLiveData<a> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();

    /* compiled from: PhotoContinuationPageManagementViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/pagemanagement/PhotoContinuationPageManagementViewModel$ContinuationInfoStyle;", "", "(Ljava/lang/String;I)V", "Default", "Cshot", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ContinuationInfoStyle extends Enum<ContinuationInfoStyle> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ContinuationInfoStyle[] $VALUES;
        public static final ContinuationInfoStyle Default = new ContinuationInfoStyle("Default", 0);
        public static final ContinuationInfoStyle Cshot = new ContinuationInfoStyle("Cshot", 1);

        private static final /* synthetic */ ContinuationInfoStyle[] $values() {
            return new ContinuationInfoStyle[]{Default, Cshot};
        }

        static {
            ContinuationInfoStyle[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ContinuationInfoStyle(String str, int i) {
        }

        public static EnumEntries<ContinuationInfoStyle> getEntries() {
            return $ENTRIES;
        }

        public static ContinuationInfoStyle valueOf(String str) {
            return (ContinuationInfoStyle) Enum.valueOf(ContinuationInfoStyle.class, str);
        }

        public static ContinuationInfoStyle[] values() {
            return (ContinuationInfoStyle[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoContinuationPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ContinuationInfoStyle f14629a;
        public final Bundle b;

        public a(ContinuationInfoStyle continuationInfoStyle, Bundle bundle) {
            Intrinsics.checkNotNullParameter(continuationInfoStyle, "continuationStyle");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.f14629a = continuationInfoStyle;
            this.b = bundle;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f14629a == (aVar = (a) obj).f14629a && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f14629a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ContinuationInfo(continuationStyle=");
            sb.append(this.f14629a);
            sb.append(", bundle=");
            return kjd.a(sb, this.b, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoContinuationPageManagementViewModel(PhotoViewModel photoViewModel) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
    }
}
