package com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.j3g;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nf2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuActionRule.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuActionRule$getUnlockReceiver$1", "Landroid/content/BroadcastReceiver;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoMenuActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuActionRule$getUnlockReceiver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,538:1\n1#2:539\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoMenuActionRule$getUnlockReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j3g f14626a;

    /* compiled from: PhotoMenuActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $action;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$action = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onReceive] action = " + this.$action;
        }
    }

    /* compiled from: PhotoMenuActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ j3g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(j3g j3g) {
            super(0);
            this.this$0 = j3g;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onReceive] Unlock successfully and execute " + this.this$0.f5737a;
        }
    }

    public PhotoMenuActionRule$getUnlockReceiver$1(j3g j3g) {
        this.f14626a = j3g;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        kg8.i("PhotoMenuActionRule", new a(str), 2);
        if (Intrinsics.areEqual("android.intent.action.USER_PRESENT", str)) {
            j3g j3g = this.f14626a;
            Integer value = j3g.c.L().v.getValue();
            if (value != null && value.intValue() == j3g.b) {
                kg8.i("PhotoMenuActionRule", new b(j3g), 2);
                PhotoMenuActionRule$getUnlockReceiver$1 photoMenuActionRule$getUnlockReceiver$1 = j3g.h;
                if (photoMenuActionRule$getUnlockReceiver$1 != null) {
                    nf2 nf2 = nf2.f7573a;
                    Context context2 = j3g.c.getContext();
                    nf2.getClass();
                    nf2.i(context2, photoMenuActionRule$getUnlockReceiver$1);
                }
                Function0<Unit> function0 = j3g.g;
                if (function0 != null) {
                    j3g.c(function0, false);
                }
            }
        }
    }
}
