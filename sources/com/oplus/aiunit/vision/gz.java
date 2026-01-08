package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aicomposition.AiCompositionSection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionSection.kt */
/* loaded from: classes10.dex */
public final class gz implements r9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List<kz4> f4857a;
    public final /* synthetic */ AiCompositionSection b;

    /* compiled from: AiCompositionSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ gz $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gz gzVar) {
            super(0);
            this.$it = gzVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onClickReset. index=" + this.$it + ", can not get CropViewData.";
        }
    }

    /* compiled from: AiCompositionSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ gz $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gz gzVar) {
            super(0);
            this.$it = gzVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCropSelectChanged. index=" + this.$it + ", can not get CropViewData.";
        }
    }

    public gz(AiCompositionSection aiCompositionSection, List list) {
        this.f4857a = list;
        this.b = aiCompositionSection;
    }

    @Override // com.oplus.aiunit.vision.r9e
    public final void a(int i) {
        Unit unit;
        kz4 kz4 = (kz4) CollectionsKt.getOrNull(this.f4857a, i);
        if (kz4 != null) {
            doj doj = AiCompositionSection.Q;
            this.b.x0(kz4);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.s("AiCompositionSection", 3, null, new b(this), 4);
        }
    }

    @Override // com.oplus.aiunit.vision.r9e
    public final void b(int i) {
        Unit unit;
        kz4 kz4 = (kz4) CollectionsKt.getOrNull(this.f4857a, i);
        if (kz4 != null) {
            doj doj = AiCompositionSection.Q;
            this.b.x0(kz4);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.s("AiCompositionSection", 3, null, new a(this), 4);
        }
    }
}
