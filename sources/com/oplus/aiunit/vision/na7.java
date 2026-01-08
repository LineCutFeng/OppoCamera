package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EnterAnimationDetector.kt */
@SourceDebugExtension({"SMAP\nEnterAnimationDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterAnimationDetector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/animation/EnterAnimationDetector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1855#2,2:95\n*S KotlinDebug\n*F\n+ 1 EnterAnimationDetector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/vm/editabilityhelper/animation/EnterAnimationDetector\n*L\n86#1:95,2\n*E\n"})
/* loaded from: classes10.dex */
public final class na7 {

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f7509a;
    public boolean c;
    public final ArrayList b = new ArrayList();
    public final a d = new a(this);
    public final df8 e = new df8(this, 4);

    /* compiled from: EnterAnimationDetector.kt */
    /* loaded from: classes10.dex */
    public static final class a implements Function1<d, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ na7 f7510a;

        public a(na7 na7) {
            this.f7510a = na7;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d dVar) {
            d dVar2 = dVar;
            Intrinsics.checkNotNullParameter(dVar2, "state");
            if (Intrinsics.areEqual(dVar2, d.a.f14998a)) {
                kg8.c("EnterAnimationEndDetector", 3, ma7.INSTANCE);
                na7 na7 = this.f7510a;
                na7.f7509a.K().h("PreviewVM/PreviewAnimationState", this);
                na7.c = true;
                ArrayList arrayList = na7.b;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                arrayList.clear();
            }
            return Unit.INSTANCE;
        }
    }

    public na7(ala<EditingFragment, EditingVM> ala) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        this.f7509a = ala;
    }
}
