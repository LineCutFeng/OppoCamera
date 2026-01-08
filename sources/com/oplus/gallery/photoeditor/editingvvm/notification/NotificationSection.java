package com.oplus.gallery.photoeditor.editingvvm.notification;

import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.dn6;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.han;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NotificationSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/notification/NotificationSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class NotificationSection extends BaseEditingSection {
    public static final doj s = new doj(NotificationSection.class);
    public final a q = new a(this);
    public final Lazy r;

    /* compiled from: NotificationSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<NotificationAction, Unit> {
        final /* synthetic */ NotificationSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(NotificationSection notificationSection) {
            super(1);
            this.this$0 = notificationSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
            invoke(notificationAction);
            return Unit.INSTANCE;
        }

        public final void invoke(NotificationAction notificationAction) {
            Intrinsics.checkNotNullParameter(notificationAction, "it");
            dn6 dn6 = (dn6) this.this$0.r.getValue();
            if (dn6 != null) {
                dn6.e(notificationAction);
            }
        }
    }

    /* compiled from: NotificationSection.kt */
    @SourceDebugExtension({"SMAP\nNotificationSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/notification/NotificationSection$notificationDisplayManager$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<dn6> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dn6 invoke() {
            FragmentActivity activity = this.$sectionBus.Y().getActivity();
            if (activity != null) {
                return new dn6(activity);
            }
            return null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        this.r = LazyKt.lazy(new b(ala));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        han.l(this.j, "NotificationVM/NotificationAction", this.q);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        this.j.h("NotificationVM/NotificationAction", this.q);
    }
}
