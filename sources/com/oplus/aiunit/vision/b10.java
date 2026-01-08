package com.oplus.aiunit.vision;

/* compiled from: AiFilterDialogHelper.kt */
/* loaded from: classes10.dex */
public final class b10 implements z2a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c10 f2174a;

    public b10(c10 c10) {
        this.f2174a = c10;
    }

    @Override // com.oplus.aiunit.vision.z2a
    public final void a(int i) {
        c10 c10 = this.f2174a;
        if (c10.d) {
            kg8.e("AiFilterDialogHelper", "[finish]:isDestoryed", null);
            return;
        }
        sum.a("[finish]:alertType->", i, "AiFilterDialogHelper", null);
        if (i != 0) {
            boolean z = true;
            if (!(i == 1 || i == 3 || i == 4 || i == 5 || i == 6)) {
                if (i == 200) {
                    if (c10.b.b != 7) {
                        z = false;
                    }
                    kg8.e("AiFilterDialogHelper", "[finish]:alertType->" + i + ",isUpgradeModel->" + z, null);
                    if (!z) {
                        f10 f10 = f10.f3918a;
                        if (!f10.e()) {
                            if (c10.c != null) {
                                kg8.d("EditorPreviewState", "checkAiFilterDialog [onRefused]");
                            }
                        }
                    }
                    ea3 ea3 = c10.c;
                    if (ea3 != null) {
                        kg8.d("EditorPreviewState", "checkAiFilterDialog [onEnter]");
                        no6 no6 = ((lo6) ea3).f6852a;
                        no6.l(new pb6(no6.d, no6.f, no6.c));
                    }
                } else if (c10.c != null) {
                    kg8.d("EditorPreviewState", "checkAiFilterDialog [onRefused]");
                }
                c10.a();
            }
        }
        f10 f102 = f10.f3918a;
        if (f10.c() && f10.e()) {
            ea3 ea32 = c10.c;
            if (ea32 != null) {
                kg8.d("EditorPreviewState", "checkAiFilterDialog [onEnter]");
                no6 no62 = ((lo6) ea32).f6852a;
                no62.l(new pb6(no62.d, no62.f, no62.c));
            }
        } else if (c10.c != null) {
            kg8.d("EditorPreviewState", "checkAiFilterDialog [onRefused]");
        }
        c10.a();
    }
}
