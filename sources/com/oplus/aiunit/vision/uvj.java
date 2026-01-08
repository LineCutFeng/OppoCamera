package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SendByOShareFragment.kt */
/* loaded from: classes10.dex */
public final class uvj extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ Function1<Intent, Unit> $handleShareAction;
    final /* synthetic */ int $position;
    final /* synthetic */ q6k $shareConvertHelper;
    final /* synthetic */ SendByOShareFragment this$0;

    /* compiled from: SendByOShareFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Function1<Intent, Unit> $handleShareAction;
        final /* synthetic */ Intent $secureIntent;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.content.Intent, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Intent, Unit> function1, Intent intent) {
            super(1);
            this.$handleShareAction = function1;
            this.$secureIntent = intent;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.$handleShareAction.invoke(this.$secureIntent);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.content.Intent, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uvj(SendByOShareFragment sendByOShareFragment, q6k q6k, int i, Function1<? super Intent, Unit> function1) {
        super(1);
        this.this$0 = sendByOShareFragment;
        this.$shareConvertHelper = q6k;
        this.$position = i;
        this.$handleShareAction = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
        invoke((Set<fue>) set);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0039, code lost:
        if (r1.h() == true) goto L_0x003d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.util.Set<com.oplus.aiunit.vision.fue> r6) {
        /*
            r5 = this;
            com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment r0 = r5.this$0
            android.content.Intent r0 = r0.H
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            com.oplus.gallery.business_lib.util.ShareUtils.n(r6)
            java.lang.String r6 = com.oplus.aiunit.vision.y11.f.d()
            com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment r1 = r5.this$0
            com.oplus.aiunit.vision.cpj r1 = r1.D
            if (r1 == 0) goto L_0x002e
            int r2 = r5.$position
            kotlin.jvm.functions.Function1<android.content.Intent, kotlin.Unit> r3 = r5.$handleShareAction
            boolean r4 = r1.i()
            if (r4 == 0) goto L_0x002e
            android.content.Intent r5 = new android.content.Intent
            r5.<init>(r0)
            com.oplus.aiunit.vision.uvj$a r0 = new com.oplus.aiunit.vision.uvj$a
            r0.<init>(r3, r5)
            r1.d = r0
            r1.j(r2, r5, r6)
            return
        L_0x002e:
            com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment r1 = r5.this$0
            com.oplus.aiunit.vision.cpj r1 = r1.D
            if (r1 == 0) goto L_0x003c
            boolean r1 = r1.h()
            r2 = 1
            if (r1 != r2) goto L_0x003c
            goto L_0x003d
        L_0x003c:
            r2 = 0
        L_0x003d:
            if (r2 == 0) goto L_0x006a
            boolean r1 = com.oplus.gallery.business_lib.util.ShareUtils.i(r6)
            if (r1 == 0) goto L_0x006a
            com.oplus.aiunit.vision.q6k r0 = r5.$shareConvertHelper
            if (r0 == 0) goto L_0x006f
            int r1 = r5.$position
            com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment r2 = r5.this$0
            com.oplus.aiunit.vision.cpj r2 = r2.D
            r3 = 0
            if (r2 == 0) goto L_0x0059
            boolean r2 = r2.g
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L_0x005a
        L_0x0059:
            r2 = r3
        L_0x005a:
            com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment r5 = r5.this$0
            com.oplus.aiunit.vision.cpj r5 = r5.D
            if (r5 == 0) goto L_0x0066
            boolean r5 = r5.h
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r5)
        L_0x0066:
            com.oplus.aiunit.vision.q6k.b(r0, r1, r2, r3, r6)
            goto L_0x006f
        L_0x006a:
            kotlin.jvm.functions.Function1<android.content.Intent, kotlin.Unit> r5 = r5.$handleShareAction
            r5.invoke(r0)
        L_0x006f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uvj.invoke(java.util.Set):void");
    }
}
