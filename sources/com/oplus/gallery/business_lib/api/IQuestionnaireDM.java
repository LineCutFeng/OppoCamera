package com.oplus.gallery.business_lib.api;

import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;

/* compiled from: IQuestionnaireDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/business_lib/api/IQuestionnaireDM;", "", com.baidu.mapauto.auth.net.a.b, "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface IQuestionnaireDM {

    /* compiled from: IQuestionnaireDM.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f13550a;
        public final int b;

        public a(@LayoutRes int i, @IdRes int i2) {
            this.f13550a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f13550a == (aVar = (a) obj).f13550a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f13550a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("QuestionnaireIdsBean(layout=");
            sb.append(this.f13550a);
            sb.append(", tipsView=");
            return kj1.a(sb, this.b, ')');
        }
    }

    boolean a(FragmentActivity fragmentActivity);

    void b(FragmentActivity fragmentActivity, Fragment fragment, @IdRes int i, a aVar);
}
