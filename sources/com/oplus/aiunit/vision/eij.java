package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.searchpage.SearchActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class eij implements Function4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchActivity f3702a;

    public /* synthetic */ eij(SearchActivity searchActivity) {
        this.f3702a = searchActivity;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        m7a m7a;
        Integer num = (Integer) obj2;
        Long l = (Long) obj3;
        Long l2 = (Long) obj4;
        int[] iArr = SearchActivity.o0;
        SearchActivity searchActivity = this.f3702a;
        searchActivity.getClass();
        kg8.c("SearchActivity", 3, new Function0((String) obj, num, l, l2) { // from class: com.oplus.aiunit.vision.hij

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f5095a;
            public final /* synthetic */ Integer b;
            public final /* synthetic */ Long c;
            public final /* synthetic */ Long d;

            {
                this.f5095a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int[] iArr2 = SearchActivity.o0;
                return "checkAiCaptionCondition, queryCaptionDownloadState, groupName:" + this.f5095a + ", state:" + this.b + ", fullSize: " + this.c + ", offsetSize:" + this.d;
            }
        });
        if (num.intValue() != 0 && num.intValue() != -1 && num.intValue() != 7 && num.intValue() != 8) {
            return null;
        }
        if (l2.longValue() <= 0 || l2.longValue() >= l.longValue()) {
            boolean c = bq4.c("is_first_andes_search", true);
            kg8.c("SearchActivity", 3, new Function0(c) { // from class: com.oplus.aiunit.vision.iij

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f5512a;

                {
                    this.f5512a = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int[] iArr2 = SearchActivity.o0;
                    return "checkAiCaptionCondition, isFirst:" + this.f5512a;
                }
            });
            if (!c || (m7a = (m7a) ((GalleryApplication) searchActivity.getApplicationContext()).a(m7a.class)) == null) {
                return null;
            }
            m7a.w2("is_first_andes_search", false);
            m7a.close();
            searchActivity.s0();
            return null;
        }
        searchActivity.s0();
        return null;
    }
}
